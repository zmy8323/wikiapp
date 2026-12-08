/*
 * Student Name : Zhuang Mingyu
 * Student ID   : S1580570
 * Unit         : BIT235 - Object Oriented Programming (Java OOP)
 * Assessment   : Assessment 2 - Part A (Wiki Administrator Login and User Authentication)
 * File         : WikiappApplication.java (main class / application entry point)
 */

package com.bit235.wikiapp;

// Imports the helper class that boots an embedded Tomcat server and the Spring context
import org.springframework.boot.SpringApplication;
// Imports the convenience annotation that enables auto-configuration and component scanning
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Start-up class of the Wiki application.
 *
 * @SpringBootApplication combines three annotations:
 *   @SpringBootConfiguration - this class is the primary bean definition source;
 *   @EnableAutoConfiguration  - Spring Boot configures Tomcat, Spring MVC and Thymeleaf
 *                               automatically because those libraries are on the classpath;
 *   @ComponentScan            - everything under com.bit235.wikiapp and its sub-packages
 *                               (controller, service, model) is scanned for beans.
 */
@SpringBootApplication
public class WikiappApplication {

    /**
     * The JVM starts the application here.
     *
     * @param args optional command line arguments (unused in this assessment)
     */
    public static void main(String[] args) {
        // Boots the application, starts the web server and keeps the process alive.
        SpringApplication.run(WikiappApplication.class, args);
    }
}