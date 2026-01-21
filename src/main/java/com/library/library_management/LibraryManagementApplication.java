package com.library.library_management; // Defines the base package for this application

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.builder.SpringApplicationBuilder;
//import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * Entry point of the Spring Boot application.
 * 
 * @SpringBootApplication is a convenience annotation that includes:
 * - @Configuration: Marks this class as a source of bean definitions.
 * - @EnableAutoConfiguration: Enables Spring Boot’s auto-configuration mechanism.
 * - @ComponentScan: Tells Spring to scan the package for components, configurations, and services.
 */
@SpringBootApplication
@EntityScan(basePackages = {"com.library.library_management.model"})
//public class LibraryManagementApplication extends SpringBootServletInitializer{
public class LibraryManagementApplication{	
//	@Override
//    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
//        return builder.sources(LibraryManagementApplication.class);
//    }

	/**
	 * The main() method which serves as the starting point of the Java application.
	 * SpringApplication.run() launches the Spring Boot application.
	 *
	 * @param args Command-line arguments passed during application startup.
	 */
	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args); // Starts the Spring Boot application
	}

}
