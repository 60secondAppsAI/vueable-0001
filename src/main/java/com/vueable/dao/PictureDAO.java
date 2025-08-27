package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Picture;





public interface PictureDAO extends GenericDAO<Picture, Integer> {
  
	List<Picture> findAll();
	






}


