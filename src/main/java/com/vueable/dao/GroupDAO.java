package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Group;





public interface GroupDAO extends GenericDAO<Group, Integer> {
  
	List<Group> findAll();
	






}


