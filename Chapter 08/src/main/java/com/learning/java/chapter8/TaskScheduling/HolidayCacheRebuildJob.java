package com.learning.java.chapter8.TaskScheduling;

import org.quartz.Job;
import org.quartz.JobExecutionContext;

public class HolidayCacheRebuildJob implements Job {
    @Override
    public void execute(JobExecutionContext context) {
        HolidayCache.rebuild();
    }
}
