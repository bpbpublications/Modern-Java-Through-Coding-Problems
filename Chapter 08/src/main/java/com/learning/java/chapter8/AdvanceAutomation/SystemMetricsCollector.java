package com.learning.java.chapter8.AdvanceAutomation;

import java.io.File;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.lang.management.RuntimeMXBean;
import java.lang.management.ThreadMXBean;
import java.net.InetAddress;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class SystemMetricsCollector {

    public String getMemoryUsage() {
        long total = Runtime.getRuntime().totalMemory();
        long free = Runtime.getRuntime().freeMemory();
        long used = total - free;

        DecimalFormat df = new DecimalFormat("#.##");
        return df.format((used / (1024.0 * 1024))) + " MB / " +
               df.format((total / (1024.0 * 1024))) + " MB";
    }

    public String getUptime() {
        RuntimeMXBean rb = ManagementFactory.getRuntimeMXBean();
        long uptimeMs = rb.getUptime();
        Duration d = Duration.ofMillis(uptimeMs);

        return d.toHoursPart() + "h " + d.toMinutesPart() + "m " + d.toSecondsPart() + "s";
    }

    public int getErrorRate() {
        Random rand = new Random();
        return rand.nextInt(10);
    }

    public String getCpuLoad() {
        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
        if (osBean instanceof com.sun.management.OperatingSystemMXBean) {
            double load = ((com.sun.management.OperatingSystemMXBean) osBean).getSystemCpuLoad();
            if (load >= 0) {
                return new DecimalFormat("#.##").format(load * 100) + " %";
            }
        }
        return "N/A";
    }

    public int getAvailableProcessors() {
        return Runtime.getRuntime().availableProcessors();
    }

    public int getThreadCount() {
        ThreadMXBean tm = ManagementFactory.getThreadMXBean();
        return tm.getThreadCount();
    }

    public String getGCStats() {
        List<GarbageCollectorMXBean> gcs = ManagementFactory.getGarbageCollectorMXBeans();
        StringBuilder sb = new StringBuilder();
        for (GarbageCollectorMXBean gc : gcs) {
            sb.append(gc.getName())
              .append(": ")
              .append(gc.getCollectionCount())
              .append(" collections, ")
              .append(gc.getCollectionTime())
              .append(" ms; ");
        }
        return sb.toString();
    }

    public String getDiskUsage() {
        File root = new File("/");
        long free = root.getFreeSpace();
        long total = root.getTotalSpace();

        DecimalFormat df = new DecimalFormat("#.##");
        return df.format((total - free) / (1024.0 * 1024 * 1024)) + " GB / " +
               df.format(total / (1024.0 * 1024 * 1024)) + " GB";
    }

    public String getHostInfo() {
        try {
            InetAddress local = InetAddress.getLocalHost();
            return local.getHostName() + " / " + local.getHostAddress();
        } catch (Exception e) {
            return "Unknown";
        }
    }
}
