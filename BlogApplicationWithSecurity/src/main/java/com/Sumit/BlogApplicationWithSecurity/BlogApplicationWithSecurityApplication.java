package com.Sumit.BlogApplicationWithSecurity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BlogApplicationWithSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplicationWithSecurityApplication.class, args);
		System.out.println("Welcome to Blog Application");
	}

}
