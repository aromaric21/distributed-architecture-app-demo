package com.alphorm;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.alphorm.websocket.EventWebSocketHandler;

@SpringBootApplication
@Configuration
public class PublisherDaemonApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(PublisherDaemonApplication.class, args);
	}
	
	@Bean
	public EventWebSocketHandler eventWebSocketHandler() {
		return new EventWebSocketHandler();
	}

	@Override
	public void run(String... args) throws Exception {
	}

}
