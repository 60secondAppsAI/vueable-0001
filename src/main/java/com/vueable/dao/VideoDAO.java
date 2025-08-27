package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Video;





public interface VideoDAO extends GenericDAO<Video, Integer> {
  
	List<Video> findAll();
	






}


