package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Profile;





public interface ProfileDAO extends GenericDAO<Profile, Integer> {
  
	List<Profile> findAll();
	






}


