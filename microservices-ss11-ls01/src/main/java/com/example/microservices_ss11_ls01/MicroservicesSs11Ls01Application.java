package com.example.microservices_ss11_ls01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MicroservicesSs11Ls01Application {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicesSs11Ls01Application.class, args);
	}

}