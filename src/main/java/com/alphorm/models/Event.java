package com.alphorm.models;

import java.util.Collection;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;

@Entity
public class Event {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idEvent;
	private String titre;
	private String contenu;
	private String categorie;
	private Date publieLe = new Date();
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] image;
	@OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
	@JsonManagedReference
	private Collection<Vue> vues;
	@OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
	@JsonManagedReference
	private Collection<Commentaire> commentaires;
	
	public Event() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Event(String titre, String contenu) {
		super();
		this.titre = titre;
		this.contenu = contenu;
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
