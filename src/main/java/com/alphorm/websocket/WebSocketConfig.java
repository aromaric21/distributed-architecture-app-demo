package com.alphorm.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

	@Override
	public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
		// Indique à Spring quand quelqu'un se connecte à /ws/event, utilise le handler en paramètre
        registry.addHandler(new EventWebSocketHandler(), "/ws/event")
                .setAllowedOrigins("*"); // à adapter selon ton domaine
		
	}

}
