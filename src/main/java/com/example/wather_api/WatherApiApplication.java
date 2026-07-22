package com.example.wather_api;

import java.io.IOException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WatherApiApplication {

	public static void main(String[] args) throws IOException, InterruptedException {
		SpringApplication.run(WatherApiApplication.class, args);
	}

}
