package com.example.customer_management;

import org.springframework.boot
        .SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CustomerManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerManagementApplication.class, args);
		System.out.println("Customer Management Application is running...");
	}

}
