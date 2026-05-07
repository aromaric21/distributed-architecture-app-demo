package com.alphorm.services;

import org.springframework.stereotype.Service;

import com.alphorm.models.Vue;

@Service
public interface IVueService {
	
	Vue enregistrerVue(Vue vue);
	long nombreDeVuesParEvent(long idEvent);

}
