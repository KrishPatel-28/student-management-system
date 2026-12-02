package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Student Management System Spring Boot application.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@SpringBootApplication
public class StudentManagementSystem {

	/**
	 * Bootstraps and launches the Spring Boot application context.
	 *
	 * @param args command-line arguments passed at startup
	 */
	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystem.class, args);
	}
}