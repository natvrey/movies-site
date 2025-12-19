package dev.nats_gateway.moviesdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class MoviesdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoviesdemoApplication.class, args);
	}

}
