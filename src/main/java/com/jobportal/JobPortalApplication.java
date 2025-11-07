package com.jobportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class for Job Portal
 * Web Portal for Student Internships and Jobs
 * Supports: Russian, Kazakh, English
 */
@SpringBootApplication
public class JobPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobPortalApplication.class, args);
        System.out.println("====================================");
        System.out.println("Job Portal Application Started!");
        System.out.println("URL: http://localhost:8080");
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println("====================================");
    }
}
