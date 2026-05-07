package com.alphorm.services;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.alphorm.models.Event;

@FeignClient(name="eventService", url="http://localhost:8081/apis/events")
public interface IEventService {
	
	@GetMapping
	List<Event> listEvents();
	@GetMapping("/{idEvent}")
	ResponseEntity<Event> afficher(@PathVariable(value = "idEvent") long idEvent);
	@DeleteMapping("/{idEvent}")
	ResponseEntity<String> supprimer(@PathVariable(value = "idEvent") long idEvent);
	@PostMapping
	ResponseEntity<Event> enregistrer(@RequestBody Event event);
	@PatchMapping("/titre/{idEvent}")
	ResponseEntity<Event> modifierTitre(@PathVariable(value = "idEvent") long idEvent, @RequestBody String titre);
	@PatchMapping("/contenu/{idEvent}")
    ResponseEntity<Event> modifierEvent(@PathVariable(value = "idEvent") long idEvent, @RequestBody String contenu);
	@PutMapping
	ResponseEntity<Event> modifierEvent( @RequestBody Event event);
}
