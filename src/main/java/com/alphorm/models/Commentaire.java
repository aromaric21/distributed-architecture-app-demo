package com.alphorm.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Commentaire {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idCommentaire;
	private String commentaire;
	@ManyToOne
	@JsonBackReference
	private Event event;
	private Date commenteLe = new Date();
	
	public Commentaire() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Commentaire(String commentaire, Event event) {
		super();
		this.commentaire = commentaire;
		this.event = event;
	}

	public long getIdCommentaire() {
		return idCommentaire;
	}
	public void setIdCommentaire(long idCommentaire) {
		this.idCommentaire = idCommentaire;
	}
	public String getCommentaire() {
		return commentaire;
	}
	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}
	public Event getEvent() {
		return event;
	}
	public void setEvent(Event event) {
		this.event = event;
	}
	public Date getCommenteLe() {
		return commenteLe;
	}
	public void setCommenteLe(Date commenteLe) {
		this.commenteLe = commenteLe;
	}

}
