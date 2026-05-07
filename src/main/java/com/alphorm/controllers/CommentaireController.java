package com.alphorm.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alphorm.dto.CommentDTO;
import com.alphorm.models.Commentaire;
import com.alphorm.websocket.ChannelMessageConfig;


@RestController
@RequestMapping("/apis/comments")
public class CommentaireController extends BaseController {
	
	/*
	 * @PostMapping private ResponseEntity<Commentaire> createComment(@RequestBody
	 * Commentaire commentaire){ Commentaire comment =
	 * commentaireService.enregistrerCommentaite(commentaire); return
	 * ResponseEntity.status(HttpStatus.CREATED).body(comment); }
	 */
	
	@GetMapping("/{idEvent}")
	private ResponseEntity<List<Commentaire>> listComments(@PathVariable(value = "idEvent") long idEvent){
		return ResponseEntity.ok(commentaireService.listeCommentaires(idEvent));
	}
	
	@PostMapping
	private ResponseEntity<Commentaire> enregistrer(@RequestBody Commentaire commentaire){
		long idEvent=commentaire.getEvent().getIdEvent();
		Commentaire resultat=commentaireService.enregistrerCommentaite(commentaire);
		eventWebSocketHandler.sendMessage(ChannelMessageConfig.NEW_COMMENTAIRE,
				new CommentDTO(commentaireService.listeCommentaires(idEvent).size(), idEvent, commentaire));
		return ResponseEntity.ok(resultat);
	}

}
