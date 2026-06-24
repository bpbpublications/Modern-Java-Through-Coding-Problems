package com.learning.java.chapter8.AdvanceAutomation;

import java.io.File;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

public class SystemHealthReport {

    public static void main(String[] args) {
        String pdfPath = "System_Health_Report.pdf"; // current dir

        try {
            File file = new File(pdfPath);

            // Initialize PDF writer & document
            PdfWriter writer = new PdfWriter(pdfPath);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            // Title
            document.add(new Paragraph("System Health Report")
                    .setFontSize(20)
                    .setBold()
                    .setFontColor(ColorConstants.BLUE)
                    .setTextAlignment(TextAlignment.CENTER));

            document.add(new Paragraph("\n"));

            // Collect metrics using the collector class
            SystemMetricsCollector collector = new SystemMetricsCollector();

            String memoryUsage = collector.getMemoryUsage();
            String uptime = collector.getUptime();
            int errorCount = collector.getErrorRate();
            String cpuLoad = collector.getCpuLoad();
            int processors = collector.getAvailableProcessors();
            int threadCount = collector.getThreadCount();
            String gcStats = collector.getGCStats();
            String diskUsage = collector.getDiskUsage();
            String hostInfo = collector.getHostInfo();

            // Create table
            Table table = new Table(UnitValue.createPercentArray(new float[]{3, 7}))
                    .useAllAvailableWidth();

            table.addHeaderCell("Metric").setBold();
            table.addHeaderCell("Value").setBold();

            table.addCell("Memory Usage");
            table.addCell(memoryUsage);

            table.addCell("System Uptime");
            table.addCell(uptime);

            table.addCell("Error Rate");
            table.addCell(errorCount + " errors");

            table.addCell("CPU Load");
            table.addCell(cpuLoad);

            table.addCell("Available Cores");
            table.addCell(String.valueOf(processors));

            table.addCell("Active Threads");
            table.addCell(String.valueOf(threadCount));

            table.addCell("Garbage Collection");
            table.addCell(gcStats);

            table.addCell("Disk Usage");
            table.addCell(diskUsage);

            table.addCell("Hostname / IP");
            table.addCell(hostInfo);

            document.add(table);

            // Footer
            document.add(new Paragraph("\nReport generated automatically by SystemHealthReport (Java 17 + iText 7)")
                    .setFontSize(10)
                    .setItalic()
                    .setTextAlignment(TextAlignment.CENTER));

            document.close();
            System.out.println("PDF Report generated: " + pdfPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

