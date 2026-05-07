package com.alphorm.services.servicesImpl;

import org.springframework.stereotype.Service;

import com.alphorm.models.Event;
import com.alphorm.models.Vue;
import com.alphorm.services.IVueService;

@Service
public class VueServiceImpl extends BaseService implements IVueService {

	@Override
	public Vue enregistrerVue(Vue vue) {
		Event event=eventdao.findById(vue.getEvent().getIdEvent()).get();
		vue.setEvent(event);
		return vuedao.save(vue);
	}

	@Override
	public long nombreDeVuesParEvent(long idEvent) {
		return vuedao.countByEvent_idEvent(idEvent);
	}

}
