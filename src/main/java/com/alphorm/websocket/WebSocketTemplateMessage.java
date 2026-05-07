package com.alphorm.websocket;

public class WebSocketTemplateMessage {
	
	private String type;    // /event/supprimer, /event/enregistrer, /vue/enregistrer, /commentaire/enregistrer
	private Object payload;
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Object getPayload() {
		return payload;
	}
	public void setPayload(Object payload) {
		this.payload = payload;
	}
	public WebSocketTemplateMessage(String type, Object payload) {
		super();
		this.type = type;
		this.payload = payload;
	}

}
