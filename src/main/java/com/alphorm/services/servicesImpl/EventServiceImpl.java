package com.alphorm.services.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alphorm.models.Event;
import com.alphorm.services.IEventService;

@Service
public class EventServiceImpl extends BaseService implements IEventService {

	@Override
	public Event enregistrerEvent(Event event) {
		// TODO Auto-generated method stub
		return eventdao.save(event);
	}

	@Override
	public List<Event> listeEvents() {
		// TODO Auto-generated method stub
		return eventdao.findAll();
	}

	@Override
	public Event findEventById(long idEvent) {
		// TODO Auto-generated method stub
		return eventdao.findById(idEvent).get();
	}

	@Override
	public Event modifierTitreEvent(long idEvent, String titre) {
		Event event=eventdao.findById(idEvent).get();
		event.setTitre(titre);
		return eventdao.save(event);
	}

	@Override
	public Event modifierContenuEvent(long idEvent, String contenu) {
		Event event=eventdao.findById(idEvent).get();
		event.setContenu(contenu);
		return eventdao.save(event);
	}

	@Override
	public void supprimerEvent(long idEvent) {
		// TODO Auto-generated method stub
		eventdao.deleteById(idEvent);
	}

	@Override
	public Event modifierImageEvent(long idEvent, byte[] image) {
		Event event=eventdao.findById(idEvent).get();
		event.setImage(image);
		return eventdao.save(event);
	}

	@Override
	public Event modifierEvenement(Event event) {
		Event ancien=eventdao.findById(event.getIdEvent()).get();
		ancien.setCategorie(event.getCategorie());
		ancien.setImage(event.getImage());
		ancien.setContenu(event.getContenu());
		ancien.setTitre(event.getTitre());
		
		return eventdao.save(ancien);
	}

}
