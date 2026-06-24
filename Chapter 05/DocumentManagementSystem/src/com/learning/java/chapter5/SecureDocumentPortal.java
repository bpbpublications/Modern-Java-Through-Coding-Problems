/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Secure Document Portal
 */
package com.learning.java.chapter5;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SecureDocumentPortal {

    private final Path baseDir;

    public SecureDocumentPortal(String directoryName) throws IOException 
    {
        this.baseDir = Paths.get(directoryName).toAbsolutePath().normalize();
        try 
        {
			if (Files.notExists(baseDir)) 
			{
			    Files.createDirectories(baseDir);
			    System.out.println("Repository created at: " + baseDir);
			}
		} 
        catch (IOException e) 
        {
			 System.err.println("Failed to create repository directory: " + e.getMessage());
		}
    }
    

    public void saveTextDocument(String fileName, String content) throws IOException 
    {
        Path filePath = baseDir.resolve(fileName);
        Files.writeString(filePath, content, StandardCharsets.UTF_8);
        System.out.println("Text document saved at: " + filePath);
    }

    public void saveBinaryDocument(String fileName, byte[] content) throws IOException 
    {
        Path filePath = baseDir.resolve(fileName);
        Files.write(filePath, content);
        System.out.println("Binary document saved at: " + filePath);
    }

    public String readTextDocument(String fileName) throws IOException {
        Path filePath = baseDir.resolve(fileName);
        return Files.readString(filePath, StandardCharsets.UTF_8);
    }

    public byte[] readBinaryDocument(String fileName) throws IOException {
        Path filePath = baseDir.resolve(fileName);
        return Files.readAllBytes(filePath);
    }

    public void deleteDocument(String fileName) throws IOException {
        Path filePath = baseDir.resolve(fileName);
        Files.deleteIfExists(filePath);
        System.out.println("Document deleted: " + filePath);
    }
    
    public boolean documentExists(String fileName)
    {
        Path filePath = baseDir.resolve(fileName);
        return Files.exists(filePath);
    }    

    public List<String> listAllDocuments() throws IOException {
        try (Stream<Path> stream = Files.list(baseDir)) {
            return stream
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());
        }
    }

    public void printMetadata(String fileName) throws IOException {
        Path filePath = baseDir.resolve(fileName);
        if (Files.exists(filePath)) {
            BasicFileAttributes attrs = Files.readAttributes(filePath, BasicFileAttributes.class);
            System.out.println("Metadata for " + fileName + ":");
            System.out.println(" - Size: " + attrs.size() + " bytes");
            System.out.println(" - Created: " + attrs.creationTime());
            System.out.println(" - Last Modified: " + attrs.lastModifiedTime());
            System.out.println(" - Is Directory: " + attrs.isDirectory());
            System.out.println(" - Is Regular File: " + attrs.isRegularFile());
        } else {
            System.out.println("File does not exist: " + fileName);
        }
    }

    public Path getNormalizedPath(String relativePath) {
        return baseDir.resolve(relativePath).normalize();
    }
}
