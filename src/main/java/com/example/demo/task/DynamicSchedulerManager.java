package com.example.demo.task;

import com.example.demo.ServiceLocator;
import com.example.demo.task.entity.ScheduleEntity;
import com.example.demo.task.repository.ScheduleRepository;
import jakarta.annotation.PostConstruct;
import org.apache.catalina.core.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

@Component
public class DynamicSchedulerManager {

    @Autowired
    private ScheduleRepository taskRepository;

//    @Autowired
//    private ApplicationContext applicationContext;

    @Autowired
    private ThreadPoolTaskScheduler taskScheduler;

    private final Map<String, ScheduledFuture<?>> scheduledTasks = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        loadTasksFromDatabase();
    }

    public void loadTasksFromDatabase() {
        List<ScheduleEntity> tasks = taskRepository.findAllByActiveTrue();
        for (ScheduleEntity task : tasks) {
            scheduleTask(task);
        }
    }

    public void scheduleTask(ScheduleEntity task) {
        // Cancel existing task if present
        cancelTask(task.getTaskName());

        try {
            CronTrigger cronTrigger = new CronTrigger(task.getCronExpression());

            // Get the service bean by name
            ITaskService taskService = null;
            try {
                taskService = ServiceLocator.getBean(task.getServiceBeanName(), ITaskService.class);
            } catch (Exception e) {
                System.err.println("Bean not found: " + task.getServiceBeanName() + " - " + e.getMessage());
                return;
            }

            final ITaskService finalTaskService = taskService;

            ScheduledFuture<?> future = taskScheduler.schedule(
                    () -> {
                        try {
                            finalTaskService.execute();
                        } catch (Exception e) {
                            System.err.println("Error executing task: " + task.getTaskName() + " - " + e.getMessage());
                        }
                    },
                    cronTrigger
            );

            scheduledTasks.put(task.getTaskName(), future);
            System.out.println("Scheduled task: " + task.getTaskName() +
                    " with cron: " + task.getCronExpression());
        } catch (Exception e) {
            System.err.println("Failed to schedule task: " + task.getTaskName() +
                    " - " + e.getMessage());
        }
    }

    public void cancelTask(String taskName) {
        ScheduledFuture<?> future = scheduledTasks.get(taskName);
        if (future != null && !future.isCancelled()) {
            future.cancel(false);
            scheduledTasks.remove(taskName);
            System.out.println("Cancelled task: " + taskName);
        }
    }

    public void refreshTask(Long taskId) {
        ScheduleEntity task = taskRepository.findById(taskId).orElse(null);
        if (task != null && task.isActive()) {
            scheduleTask(task);
        } else if (task != null) {
            cancelTask(task.getTaskName());
        }
    }

    public void refreshAllTasks() {
        scheduledTasks.keySet().forEach(this::cancelTask);
        loadTasksFromDatabase();
    }
}