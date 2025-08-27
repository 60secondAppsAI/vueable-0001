package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Badge;





public interface BadgeDAO extends GenericDAO<Badge, Integer> {
  
	List<Badge> findAll();
	






}


