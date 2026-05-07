package com.alphorm.websocket;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class EventWebSocketHandler extends TextWebSocketHandler{
	
	private static final Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("✅ Connexion établie : " + session.getId());
        sessions.add(session);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        System.out.println("📩 Message reçu : " + message.getPayload());
        session.sendMessage(new TextMessage("Echo : " + message.getPayload()));
    }
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        System.out.println("🔌 Connexion fermée : " + session.getId());
        sessions.removeIf(s->s.getId().equalsIgnoreCase(session.getId()));
    
    }
    
    public void sendMessage(String channel, Object payload) {
    	WebSocketTemplateMessage wstm=new WebSocketTemplateMessage(channel, payload);
    	TextMessage message=null;
		try {
			message = new TextMessage(new ObjectMapper().writeValueAsString(wstm));
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        for (WebSocketSession session : sessions) {
            if (session.isOpen()) {
                try {
                	System.out.println("Envoi d'un message "+message);
                    session.sendMessage(message);
                } catch (IOException e) {
                    System.err.println("❌ Erreur d'envoi : " + e.getMessage());
                }
            }
        }
    }

}
