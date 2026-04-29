package com.lms.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DbChecker {

	@Autowired
	private MongoTemplate mongoTemplate;

	@PostConstruct
	public void checkDB() {
		System.out.println("🔥 Connected DB: " + mongoTemplate.getDb().getName());
	}
}