//package com.example.demo.task;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.SchedulingConfigurer;
//import org.springframework.scheduling.config.ScheduledTaskRegistrar;
//import org.springframework.scheduling.support.CronTrigger;
//import org.springframework.beans.factory.annotation.Autowired;
//import java.util.concurrent.Executor;
//import java.util.concurrent.Executors;
//
//@Configuration
//@EnableScheduling
//public class DynamicScheduler implements SchedulingConfigurer {
//
//    @Autowired
//    private ScheduleConfigRepository scheduleConfigRepository; // مخزنی که کرون رو از DB می‌خونه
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
//                    String cron = scheduleConfigRepository.findCronExpression(); // مقدار کرون از DB
//                    if (cron == null || cron.trim().isEmpty()) {
//                        cron = "0 * * * * *"; // مقدار پیش‌فرض: هر دقیقه
//                    }
//                    return new CronTrigger(cron).nextExecutionTime(triggerContext);
//                }
//        );
//    }
//}
//
