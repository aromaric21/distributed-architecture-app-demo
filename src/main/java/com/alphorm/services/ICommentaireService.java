package com.alphorm.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alphorm.models.Commentaire;


@Service
public interface ICommentaireService {
	
	Commentaire enregistrerCommentaite(Commentaire commentaire);
	List<Commentaire> listeCommentaires(long idEvent);

}
