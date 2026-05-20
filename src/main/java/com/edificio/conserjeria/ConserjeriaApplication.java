package com.edificio.conserjeria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ConserjeriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConserjeriaApplication.class, args);
	}

}
