package com.alphorm.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.alphorm.models.Event;
import com.alphorm.websocket.ChannelMessageConfig;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/apis/events")
@Tag(name="Evenement", description="Opération liées à la gestion des évènements: Lister, Création, Modification et Suppression.")
public class EventController extends BaseController {
	@Operation(summary = "Lister tous les évènements.", description = "Liter tous les evènement contenu dans la base de données.")
	@ApiResponse(responseCode = "200", description = "Evènement trouvé et rétourné.")
	@ApiResponse(responseCode = "400", description = "Evènement non trouvé")
	@GetMapping
	private ResponseEntity<List<Event>> listEvents(){
		return ResponseEntity.ok( eventService.listeEvents());
	}
	
	@Operation(summary = "Afficher un événement par son ID", description = "Retourne les détails d’un événement spécifique.")
    @ApiResponse(responseCode = "200", description = "Événement trouvé et retourné")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
	@GetMapping("/{idEvent}")
	private ResponseEntity<Event> getEvent(@Parameter(description = "ID de l’événement à afficher") @PathVariable(value = "idEvent") long idEvent){
		return ResponseEntity.ok(eventService.findEventById(idEvent));
	}
	
	@Operation(summary = "Supprimer un événement", description = "Supprime un événement à partir de son ID.")
    @ApiResponse(responseCode = "200", description = "Suppression réussie")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
	@DeleteMapping("/{idEvent}")
	private ResponseEntity<String> deleteEvent(@Parameter(description = "ID de l’événement à supprimer")
	                                           @PathVariable(value = "idEvent") long idEvent){
		eventService.supprimerEvent(idEvent);
		eventWebSocketHandler.sendMessage(ChannelMessageConfig.DELETE_EVENT	, idEvent);
		return ResponseEntity.ok("Suppression faite avec succès");		
	}
	
	@Operation(summary = "Créer un nouvel événement", description = "Enregistre un nouvel événement dans la base de données.")
    @ApiResponse(responseCode = "200", description = "Événement enregistré avec succès")
	@PostMapping
	private ResponseEntity<Event> saveEvent(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Objet Event à enregistrer")
	                                         @Valid @RequestBody Event event){
		Event resultat=eventService.enregistrerEvent(event);
		eventWebSocketHandler.sendMessage(ChannelMessageConfig.NEW_EVENT, resultat);
		return ResponseEntity.ok(resultat);
	}
	
	@Operation(summary = "Modifier le titre d’un événement", description = "Met à jour uniquement le titre d’un événement existant.")
    @ApiResponse(responseCode = "200", description = "Titre modifié avec succès")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
	@PatchMapping("/titre/{idEvent}")
	private ResponseEntity<Event> modifierTitre(@Parameter(description = "ID de l’événement à modifier") @PathVariable(value = "idEvent") long idEvent,
			@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nouveau titre à appliquer") @RequestBody String titre){
		return ResponseEntity.ok(eventService.modifierTitreEvent(idEvent, titre));
	}
	@Operation(summary = "Modifier le contenu d’un événement", description = "Met à jour uniquement le contenu d’un événement existant.")
    @ApiResponse(responseCode = "200", description = "Contenu modifié avec succès")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
	@PatchMapping("/contenu/{idEvent}")
	private ResponseEntity<Event> modifierContenu(@Parameter(description = "ID de l’événement à modifier") @PathVariable(value = "idEvent") long idEvent,
			@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nouveau contenu à appliquer") @RequestBody String contenu){
		return ResponseEntity.ok(eventService.modifierContenuEvent(idEvent, contenu));
	}
	
	
	// Couche web de modification d'un evènement
    @Operation(summary = "Modifier un événement tout entier", description = "Met à jour uniquement le contenu d’un événement existant.")
    @ApiResponse(responseCode = "200", description = "Contenu modifié avec succès")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
    @PutMapping
    private ResponseEntity<Event> modifierEvent(
    		 @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nouvel évènement à appliquer") @RequestBody Event event){
        Event resultat=eventService.modifierEvenement(event);
        eventWebSocketHandler.sendMessage(ChannelMessageConfig.MODIFY_EVENT, resultat);
    	return ResponseEntity.ok(eventService.modifierEvenement(event));
    }   

}
