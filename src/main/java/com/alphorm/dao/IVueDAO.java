package com.alphorm.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alphorm.models.Vue;

public interface IVueDAO extends JpaRepository<Vue, Long>{
	
	long countByEvent_idEvent(long idEvent);

}
