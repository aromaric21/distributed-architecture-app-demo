package com.alphorm.models;

import java.util.Collection;
import java.util.Date;

public class Event {
	
	private long idEvent;
	private String titre;
	private String contenu;
	private String categorie;
	private Date publieLe = new Date();
	private byte [] image;
	private Collection<Vue> vues;
	private Collection<Commentaire> commentaires;
	
	
	public Event() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public long getIdEvent() {
		return idEvent;
	}
	public void setIdEvent(long idEvent) {
		this.idEvent = idEvent;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getContenu() {
		return contenu;
	}
	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
	public String getCategorie() {
		return categorie;
	}

	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}

	public Date getPublieLe() {
		return publieLe;
	}
	public void setPublieLe(Date publieLe) {
		this.publieLe = publieLe;
	}
	public byte[] getImage() {
		return image;
	}
	public void setImage(byte[] image) {
		this.image = image;
	}
	public Collection<Vue> getVues() {
		return vues;
	}
	public void setVues(Collection<Vue> vues) {
		this.vues = vues;
	}
	public Collection<Commentaire> getCommentaires() {
		return commentaires;
	}
	public void setCommentaires(Collection<Commentaire> commentaires) {
		this.commentaires = commentaires;
	}

}
