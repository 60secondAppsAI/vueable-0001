package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Like;





public interface LikeDAO extends GenericDAO<Like, Integer> {
  
	List<Like> findAll();
	






}


