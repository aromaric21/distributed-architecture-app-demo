package com.alphorm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alphorm.models.Commentaire;

public interface ICommentaireDAO extends JpaRepository<Commentaire, Long>{
	List<Commentaire> findByEvent_idEvent(long idEvent);
}
