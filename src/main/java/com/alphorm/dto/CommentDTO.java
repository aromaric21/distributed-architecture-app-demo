package com.alphorm.dto;

import com.alphorm.models.*;

public class CommentDTO {
	private long count;
	private long idEvent;
	private Commentaire commentaire;
	public long getCount() {
		return count;
	}
	public void setCount(long count) {
		this.count = count;
	}
	public long getIdEvent() {
		return idEvent;
	}
	public void setIdEvent(long idEvent) {
		this.idEvent = idEvent;
	}
	public Commentaire getCommentaire() {
		return commentaire;
	}
	public void setCommentaire(Commentaire commentaire) {
		this.commentaire = commentaire;
	}
	public CommentDTO(long count, long idEvent, Commentaire commentaire) {
		super();
		this.count = count;
		this.idEvent = idEvent;
		this.commentaire = commentaire;
	}
	public CommentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
