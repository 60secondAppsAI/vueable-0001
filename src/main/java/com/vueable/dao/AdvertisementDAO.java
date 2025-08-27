package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.Advertisement;





public interface AdvertisementDAO extends GenericDAO<Advertisement, Integer> {
  
	List<Advertisement> findAll();
	






}


