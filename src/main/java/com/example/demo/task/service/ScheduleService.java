//package com.example.demo.task.service;
//
//import com.example.demo.task.repository.ScheduleRepository;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.config.ScheduledTaskRegistrar;
//import org.springframework.scheduling.support.CronTrigger;
//import org.springframework.stereotype.Service;
//
//import java.util.concurrent.Executor;
//import java.util.concurrent.Executors;
//
//@Service
//public class ScheduleService {
//    private final ScheduleRepository scheduleRepository;
//    public ScheduleService(ScheduleRepository scheduleRepository) {
//        this.scheduleRepository = scheduleRepository;
//    }
//
//    private final Executor taskExecutor = Executors.newSingleThreadExecutor();
//
//    @Override
//    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
//        taskRegistrar.setScheduler(taskExecutor);
//
//        taskRegistrar.addTriggerTask(
//                // --- Task ---
//                () -> {
//                    System.out.println("Running dynamic scheduled task at " + java.time.LocalDateTime.now());
//                },
//
//                // --- Trigger ---
//                triggerContext -> {
//
////                    String cron = scheduleRepository.findById(1L).get().getCronExpression();
//                    String cron = null;
//
//                    if (cron == null || cron.trim().isEmpty()) {
//                        cron = "0 * * * * *"; // مقدار پیش‌فرض: هر دقیقه
//                    }
//                    return new CronTrigger(cron).nextExecutionTime(triggerContext);
//                }
//        );
//    }
//
//}
