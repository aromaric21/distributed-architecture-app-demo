package com.alphorm.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alphorm.models.Event;

@Service
public interface IEventService {
	
	Event enregistrerEvent(Event event);
	List<Event> listeEvents();
	Event findEventById(long idEvent);
	Event modifierTitreEvent(long idEvent, String titre);
	Event modifierContenuEvent(long idEvent, String contenu);
	void supprimerEvent(long idEvent);
	Event modifierImageEvent(long idEvent, byte[] image);
	Event modifierEvenement(Event event);

}
