package com.example.LogiTrack3;

import com.example.LogiTrack3.entity.Customer;
import com.example.LogiTrack3.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})

@SpringBootApplication
public class LogiTrack3Application {

	public static void main(String[] args) {
		SpringApplication.run(LogiTrack3Application.class, args);
	}


}