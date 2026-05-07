package com.alphorm.dto;

public class VueDTO {
	private long count;
	private long idEvent;
	
	public VueDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public VueDTO(long count, long idEvent) {
		super();
		this.count = count;
		this.idEvent = idEvent;
	}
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
}
