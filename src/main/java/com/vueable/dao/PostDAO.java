package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Post;





public interface PostDAO extends GenericDAO<Post, Integer> {
  
	List<Post> findAll();
	






}


