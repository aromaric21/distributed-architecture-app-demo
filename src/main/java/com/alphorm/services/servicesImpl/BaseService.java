package com.alphorm.services.servicesImpl;

import org.springframework.beans.factory.annotation.Autowired;

import com.alphorm.dao.ICommentaireDAO;
import com.alphorm.dao.IEventDAO;
import com.alphorm.dao.IVueDAO;

public class BaseService {
	
	@Autowired
	protected IVueDAO vuedao;
	@Autowired
	protected IEventDAO eventdao;
	@Autowired
	protected ICommentaireDAO commentairedao;

}
