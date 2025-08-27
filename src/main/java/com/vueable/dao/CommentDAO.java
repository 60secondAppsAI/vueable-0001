package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Comment;





public interface CommentDAO extends GenericDAO<Comment, Integer> {
  
	List<Comment> findAll();
	






}


