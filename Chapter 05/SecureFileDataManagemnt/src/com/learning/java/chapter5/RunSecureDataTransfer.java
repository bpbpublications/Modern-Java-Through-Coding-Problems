package com.learning.java.chapter5;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class RunSecureDataTransfer 
{
    public static void main(String[] args) throws Exception 
    {
        Path originalFile = Paths.get("citizen_data.txt");
        Path encryptedFile = Paths.get("citizen_data_encrypted.dat");
        Path decryptedFile = Paths.get("citizen_data_decrypted.txt");

    	if (!Files.exists(originalFile)) {
    	    Files.writeString(originalFile, 
    	    		"************************************************",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);     		
    	    Files.writeString(originalFile, 
    	    		"\nName: Rajesh Kumar\nAadhaar: 1234-5678-9101\nBooth: 43-ND",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);
    	    Files.writeString(originalFile, 
    	    		"\n***********************************************",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);    	    
    	    Files.writeString(originalFile, 
    	    		"\nName: Ashvika Agarwal\nAadhaar: 2234-5678-9101\nBooth: 44-ND",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);
    	    Files.writeString(originalFile, 
    	    		"\n************************************************",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);      	    
    	    Files.writeString(originalFile, 
    	    		"\nName: Ritika Gul\nAadhaar: 9834-1678-1101\nBooth: 45-ND",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);
    	    Files.writeString(originalFile, 
    	    		"\n************************************************",
    	    		StandardOpenOption.CREATE,StandardOpenOption.APPEND);    	    
    	    System.out.println("File created: " + originalFile);
    	}
        
        // Encrypt contents of file
        SecureDataTransfer.encryptFileData(originalFile, encryptedFile);

        // Hash for Integrity
        String hashBefore = SecureDataTransfer.calculateSHA256(encryptedFile);
        System.out.println("Encrypted file SHA-256: " + hashBefore);

        // Decrypt back content of file
        SecureDataTransfer.decryptFileData(encryptedFile, decryptedFile);

        // Secure delete original
        SecureDataTransfer.secureDelete(originalFile);
    }
}
