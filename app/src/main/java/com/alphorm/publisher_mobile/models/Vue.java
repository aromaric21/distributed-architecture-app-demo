package com.alphorm.publisher_mobile.models;

import java.util.Date;
public class Vue {
	private long idVue;
	private Date vueLe = new Date();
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
