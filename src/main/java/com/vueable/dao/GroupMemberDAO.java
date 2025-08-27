package com.vueable.dao;

import java.util.List;

import com.vueable.dao.GenericDAO;
import com.vueable.domain.GroupMember;





public interface GroupMemberDAO extends GenericDAO<GroupMember, Integer> {
  
	List<GroupMember> findAll();
	






}


