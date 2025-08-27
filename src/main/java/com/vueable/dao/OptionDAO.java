package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Option;





public interface OptionDAO extends GenericDAO<Option, Integer> {
  
	List<Option> findAll();
	






}


