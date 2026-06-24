package com.learning.java.chapter11.App;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatchModeDistribution implements CommandLineRunner{

	private final EntityDistributorService distributorService;
	
    @Autowired
    public BatchModeDistribution(EntityDistributorService distributorService) {
        this.distributorService = distributorService;
    }
    
	public static void main(String[] args) {	
        SpringApplication app = new SpringApplication(BatchModeDistribution.class);
        app.setWebApplicationType(WebApplicationType.NONE); // disable web server
        app.run(args);

	}
	
    @Override
    public void run(String... args) throws Exception {
        distributorService.distribute();
    }
}
