package com.alphorm.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alphorm.dto.VueDTO;
import com.alphorm.models.Vue;
import com.alphorm.websocket.ChannelMessageConfig;

import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/apis/vues")
public class VueController extends BaseController {
	
	@GetMapping("/{idEvent}")
	private ResponseEntity<Long> getNombreDeVue(@PathVariable(value = "idEvent") long idEvent) {
		return ResponseEntity.ok(vueService.nombreDeVuesParEvent(idEvent));
	}
	@Operation(
		summary = "Enregistrer une vue pour un évènement",
		description = "Ajouter une nouvelle vue associé a un évènement."
		)
	@ApiResponse(responseCode = "200", description = "Vue enrégistrer avec succès")
	@PostMapping
	private ResponseEntity<Long> saveVue(
			@io.swagger.v3.oas.annotations.parameters.RequestBody(description="Objet vue à enregistrer")
	                    @RequestBody Vue vue){
		Vue resultat = vueService.enregistrerVue(vue);
		eventWebSocketHandler.sendMessage(ChannelMessageConfig.NEW_VUE,
        		new VueDTO(vueService.nombreDeVuesParEvent(resultat.getEvent().getIdEvent()),
        		vue.getEvent().getIdEvent()));
		return ResponseEntity.ok(vueService.nombreDeVuesParEvent(resultat.getEvent().getIdEvent()));
	}

}
