package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.FriendRequest;





public interface FriendRequestDAO extends GenericDAO<FriendRequest, Integer> {
  
	List<FriendRequest> findAll();
	






}


