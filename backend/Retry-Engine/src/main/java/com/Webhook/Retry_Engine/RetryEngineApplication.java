package com.Webhook.Retry_Engine;

import org.hibernate.annotations.processing.Exclude;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class RetryEngineApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetryEngineApplication.class, args);
	}

}
