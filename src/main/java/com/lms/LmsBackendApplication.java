package com.lms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LmsBackendApplication {

	public static void main(String[] args) {
		System.out.println("Mongo DB connected...");
		SpringApplication.run(LmsBackendApplication.class, args);
	}

}
