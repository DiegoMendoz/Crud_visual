package com.example.Diego;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class DiegoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiegoApplication.class, args);
	}

}
