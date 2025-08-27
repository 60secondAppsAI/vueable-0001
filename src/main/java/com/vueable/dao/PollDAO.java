package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Poll;





public interface PollDAO extends GenericDAO<Poll, Integer> {
  
	List<Poll> findAll();
	






}


