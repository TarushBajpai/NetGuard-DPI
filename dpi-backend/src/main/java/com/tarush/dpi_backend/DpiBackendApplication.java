package com.tarush.dpi_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DpiBackendApplication {

	public static void main(String[] args) {

		SpringApplication.run(DpiBackendApplication.class, args);
		System.out.println("DB URL: " + System.getenv("DB_URL"));
	}

}
