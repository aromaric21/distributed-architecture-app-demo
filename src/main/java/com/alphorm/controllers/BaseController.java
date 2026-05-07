package com.alphorm.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import com.alphorm.services.ICommentaireService;
import com.alphorm.services.IEventService;
import com.alphorm.services.IVueService;
import com.alphorm.websocket.EventWebSocketHandler;

public class BaseController {
	
	@Autowired
	protected ICommentaireService commentaireService;
	@Autowired
	protected IEventService eventService;
	@Autowired
	protected IVueService vueService;
	@Autowired
	protected EventWebSocketHandler eventWebSocketHandler;

}
