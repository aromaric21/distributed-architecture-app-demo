package com.alphorm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.http.ResponseEntity;

import com.alphorm.models.Event;
import com.alphorm.services.IEventService;

@SpringBootApplication
@EnableFeignClients
public class PublisherAdminFxApplication implements CommandLineRunner {

	public static void main(String[] args) {
		App.launch(App.class, args);
	}
	
	@Autowired IEventService eventService;

	@Override
	public void run(String... args) throws Exception {
		/*
		 * Event e = new Event(); e.setTitre("FOMATION FEIGNCLIENT");
		 * e.setContenu("Nous allons apprendre Feign Client");
		 * eventService.enregistrer(e);
		 */
		
		eventService.listEvents().forEach(s ->{
			System.out.println("ID" + s.getIdEvent());
			System.out.println("TITRE" + s.getTitre());
		});
		
		/*
		 * ResponseEntity<String> message=eventService.supprimer(2);
		 * System.out.println(message.getBody());
		 */
	}

}
