package com.example.reactive_jpa_demo_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
public class ReactiveJpaDemo2Application {

	public static void main(String[] args) {
		System.setProperty("org.hibernate.reactive.common.InternalStateAssertions.ENFORCE", "false");
		SpringApplication.run(ReactiveJpaDemo2Application.class, args);
	}

}
