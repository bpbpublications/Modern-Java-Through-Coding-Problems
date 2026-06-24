package com.learning.java.chapter8.AdvanceAutomation;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class CompressionUtils {

    // ====== Utility: Create sample file ======
    public static void writeSampleFile(String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("This is a sample text file for compression demo.\n");
            writer.write("Line 2 of the file.\n");
        }
    }

    // ====== ZIP ======
    public static void zipFile(String inputFile, String zipFile) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(zipFile);
             ZipOutputStream zos = new ZipOutputStream(fos);
             FileInputStream fis = new FileInputStream(inputFile)) {

            ZipEntry entry = new ZipEntry(new File(inputFile).getName());
            zos.putNextEntry(entry);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) >= 0) {
                zos.write(buffer, 0, length);
            }
            zos.closeEntry();
        }
    }

    public static void unzipFile(String zipFile, String outputFile) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile));
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            ZipEntry entry = zis.getNextEntry();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = zis.read(buffer)) >= 0) {
                fos.write(buffer, 0, length);
            }
            zis.closeEntry();
        }
    }

    // ====== GZIP ======
    public static void gzipFile(String inputFile, String gzipFile) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(gzipFile);
             GZIPOutputStream gos = new GZIPOutputStream(fos)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) >= 0) {
                gos.write(buffer, 0, length);
            }
        }
    }

    public static void gunzipFile(String gzipFile, String outputFile) throws IOException {
        try (GZIPInputStream gis = new GZIPInputStream(new FileInputStream(gzipFile));
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = gis.read(buffer)) >= 0) {
                fos.write(buffer, 0, length);
            }
        }
    }

    // ====== Deflater / Inflater (in-memory) ======
    public static byte[] deflate(byte[] data) throws IOException {
        Deflater deflater = new Deflater();
        deflater.setInput(data);
        deflater.finish();

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (!deflater.finished()) {
            int count = deflater.deflate(buffer);
            bos.write(buffer, 0, count);
        }
        return bos.toByteArray();
    }

    public static byte[] inflate(byte[] compressedData) throws IOException, DataFormatException {
        Inflater inflater = new Inflater();
        inflater.setInput(compressedData);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (!inflater.finished()) {
            int count = inflater.inflate(buffer);
            bos.write(buffer, 0, count);
        }
        return bos.toByteArray();
    }

    // ====== Deflater / Inflater (file-based) ======
    public static void deflateToFile(String inputFile, String deflatedFile) throws IOException {
        byte[] inputData = java.nio.file.Files.readAllBytes(new File(inputFile).toPath());

        Deflater deflater = new Deflater();
        deflater.setInput(inputData);
        deflater.finish();

        try (FileOutputStream fos = new FileOutputStream(deflatedFile)) {
            byte[] buffer = new byte[1024];
            while (!deflater.finished()) {
                int count = deflater.deflate(buffer);
                fos.write(buffer, 0, count);
            }
        }
    }

    public static void inflateFromFile(String deflatedFile, String outputFile) throws IOException, DataFormatException {
        byte[] compressedData = java.nio.file.Files.readAllBytes(new File(deflatedFile).toPath());

        Inflater inflater = new Inflater();
        inflater.setInput(compressedData);

        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            byte[] buffer = new byte[1024];
            while (!inflater.finished()) {
                int count = inflater.inflate(buffer);
                fos.write(buffer, 0, count);
            }
        }
    }
 
    // Utility to create/update log file
    public static void simulateLogEntries(String filename) throws IOException {
        try (FileWriter fw = new FileWriter(filename, true)) {
            fw.write(LocalDateTime.now() + " - INFO - System running smoothly.\n");
            fw.write(LocalDateTime.now() + " - WARN - Memory usage at 75%.\n");
            fw.write(LocalDateTime.now() + " - ERROR - Minor service timeout detected.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check1 passed.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check2 passed.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check3 passed.\n");
            fw.write(LocalDateTime.now() + " - ERROR - Minor service timeout detected.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check1 passed.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check2 passed.\n");
            fw.write(LocalDateTime.now() + " - INFO - Health Check3 passed.\n");
        }
        System.out.println("Logs written to: " + new File(filename).getAbsolutePath());
    }
    
}

