package com.alphorm.publisher_mobile.models;

import java.util.Date;


public class Commentaire {
	private long idCommentaire;
	private String commentaire;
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
