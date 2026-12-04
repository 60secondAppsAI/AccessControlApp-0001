package com.AccessControlApp.dao;

import java.util.List;
import java.util.Date;

import com.AccessControlApp.dao.GenericDAO;
import com.AccessControlApp.domain.AccessEvent;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface AccessEventDAO extends GenericDAO<AccessEvent, Integer> {
  
	List<AccessEvent> findAll();
	


}

