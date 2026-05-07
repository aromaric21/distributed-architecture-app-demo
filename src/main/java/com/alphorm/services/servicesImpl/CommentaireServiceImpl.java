package com.alphorm.services.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alphorm.models.Commentaire;
import com.alphorm.models.Event;
import com.alphorm.services.ICommentaireService;

@Service
public class CommentaireServiceImpl extends BaseService implements ICommentaireService {

	@Override
	public Commentaire enregistrerCommentaite(Commentaire commentaire) {
		Event event = eventdao.findById(commentaire.getEvent().getIdEvent()).get();
		commentaire.setEvent(event);
		return commentairedao.save(commentaire);
	}

	@Override
	public List<Commentaire> listeCommentaires(long idEvent) {
		// TODO Auto-generated method stub
		return commentairedao.findByEvent_idEvent(idEvent);
	}

}
