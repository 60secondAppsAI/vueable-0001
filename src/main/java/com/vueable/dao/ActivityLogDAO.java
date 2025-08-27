package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.ActivityLog;





public interface ActivityLogDAO extends GenericDAO<ActivityLog, Integer> {
  
	List<ActivityLog> findAll();
	






}


