package com.learning.java.chapter5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class SecureDataTransfer {

    private static final String ALGORITHM 		= "AES";
    private static final String TRANSFORMATION	= "AES";

    // Load secret key from env variable (e.g., export GOV_ENCRYPT_KEY="securekey12345678")
    private static SecretKeySpec getSecretKey() {
        String key = System.getenv("GOV_ENCRYPT_KEY");
        if (key == null) {
            throw new IllegalArgumentException("GOV_ENCRYPT_KEY is missing from environment");
        }
        if (key.length() != 16) { // or 24 / 32 for AES-192 / AES-256
            throw new IllegalArgumentException("Key must be 16 characters long (AES-128)");
        }
        return new SecretKeySpec(key.getBytes(), ALGORITHM);
    }
    
    public static void encryptFileData(Path inputPath, Path encryptedPath) throws Exception 
    {
        SecretKeySpec keySpec = getSecretKey();
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);

        byte[] inputBytes = Files.readAllBytes(inputPath);
        byte[] encryptedBytes = cipher.doFinal(inputBytes);
        Files.write(encryptedPath, encryptedBytes);

        System.out.println("File encrypted successfully using " + ALGORITHM);
    }

    public static void decryptFileData(Path encryptedPath, Path decryptedPath) throws Exception 
    {
        SecretKeySpec keySpec = getSecretKey();
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, keySpec);

        byte[] encryptedBytes = Files.readAllBytes(encryptedPath);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        Files.write(decryptedPath, decryptedBytes);

        System.out.println("File decrypted successfully using "+ ALGORITHM);
    }

    public static String calculateSHA256(Path filePath) throws Exception
    {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] fileBytes = Files.readAllBytes(filePath);
        byte[] hash = digest.digest(fileBytes);
        return Base64.getEncoder().encodeToString(hash);
    }

    public static void secureDelete(Path filePath) throws IOException 
    {
        if (Files.exists(filePath)) {
            byte[] zeros = new byte[(int) Files.size(filePath)];
            Arrays.fill(zeros, (byte) 0);
            Files.write(filePath, zeros, StandardOpenOption.WRITE);
            Files.delete(filePath);
            System.out.println("Original file securely deleted");
        }
    }
}
