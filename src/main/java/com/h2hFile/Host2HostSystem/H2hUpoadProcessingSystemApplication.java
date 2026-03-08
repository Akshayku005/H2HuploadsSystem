package com.h2hFile.Host2HostSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class H2hUpoadProcessingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(H2hUpoadProcessingSystemApplication.class, args);
		System.out.println("H2hUploadProcessing Systems Starts ... ");
	}

}
