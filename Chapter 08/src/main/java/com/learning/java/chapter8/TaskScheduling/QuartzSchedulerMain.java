package com.learning.java.chapter8.TaskScheduling;

import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;

public class QuartzSchedulerMain {
    public static void main(String[] args) throws Exception {
        
        HolidayCache.loadInitialData(); // Load initial data

        // This gets a Quartz Scheduler instance
        Scheduler scheduler = StdSchedulerFactory.getDefaultScheduler();

        // Define eviction job (runs daily at 03:00)
        JobDetail evictJob = JobBuilder.newJob(HolidayCacheEvictJob.class)
                .withIdentity("evictJob", "holidayGroup")
                .build();

        Trigger evictTrigger = TriggerBuilder.newTrigger()
                .withIdentity("evictTrigger", "holidayGroup")
                .withSchedule(CronScheduleBuilder.dailyAtHourAndMinute(3, 00)) // 3AM
                .build();

        // Define rebuild job (runs daily at 03:02) after cleanup
        JobDetail rebuildJob = JobBuilder.newJob(HolidayCacheRebuildJob.class)
                .withIdentity("rebuildJob", "holidayGroup")
                .build();

        Trigger rebuildTrigger = TriggerBuilder.newTrigger()
                .withIdentity("rebuildTrigger", "holidayGroup")
                .withSchedule(CronScheduleBuilder.dailyAtHourAndMinute(3, 02)) // 2 mins after eviction
                .build();

        // Register Jobs with Scheduler
        scheduler.scheduleJob(evictJob, evictTrigger);
        scheduler.scheduleJob(rebuildJob, rebuildTrigger);

        scheduler.start();
        System.out.println("[QuartzSchedulerMain] Scheduler started. Jobs scheduled for eviction and rebuild.");

        // Keep running for demo (10 minutes), then shutdown
        Thread.sleep(600_000);
        scheduler.shutdown();
        System.out.println("[QuartzSchedulerMain] Scheduler shutdown.");
    }
}