package com.aurionpro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
	    info = @Info(
	        title = "Customer orders API",
	        version = "1.0",
	        description = "API documentation for Customer orders management"
	    )
	)

@SpringBootApplication(scanBasePackages = "com.aurionpro")
public class CustomersManagementApplication {
	public static void main(String[] args) {
		SpringApplication.run(CustomersManagementApplication.class, args);
	}

}
