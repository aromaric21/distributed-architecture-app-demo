package com.alphorm.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Vue {

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idVue;
	private Date vueLe = new Date();
	@ManyToOne
	@JsonBackReference
	private Event event;
	
	public Vue() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Vue(Event event) {
		super();
		this.event = event;
	}

	public long getIdVue() {
		return idVue;
	}
	public void setIdVue(long idVue) {
		this.idVue = idVue;
	}
	public Date getVueLe() {
		return vueLe;
	}
	public void setVueLe(Date vueLe) {
		this.vueLe = vueLe;
	}
	public Event getEvent() {
		return event;
	}
	public void setEvent(Event event) {
		this.event = event;
	}
}
