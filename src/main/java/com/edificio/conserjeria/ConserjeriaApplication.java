package com.edificio.conserjeria;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ConserjeriaApplication {

	private static final Logger logger =
			LoggerFactory.getLogger(ConserjeriaApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ConserjeriaApplication.class, args);
		logger.info("Microservicio Conserjeria iniciado correctamente");
	}

}
