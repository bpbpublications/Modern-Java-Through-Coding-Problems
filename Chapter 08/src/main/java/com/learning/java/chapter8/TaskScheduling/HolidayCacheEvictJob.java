package com.learning.java.chapter8.TaskScheduling;

import org.quartz.Job;
import org.quartz.JobExecutionContext;

public class HolidayCacheEvictJob implements Job {
    @Override
    public void execute(JobExecutionContext context) {
        HolidayCache.evict();
    }
}