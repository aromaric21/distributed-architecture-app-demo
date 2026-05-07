package com.alphorm.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alphorm.models.Event;

public interface IEventDAO extends JpaRepository<Event, Long>{
	
	

}
