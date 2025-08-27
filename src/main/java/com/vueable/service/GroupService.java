package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Group;
import com.vueable.dto.GroupDTO;
import com.vueable.dto.GroupSearchDTO;
import com.vueable.dto.GroupPageDTO;
import com.vueable.dto.GroupConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GroupService extends GenericService<Group, Integer> {

	List<Group> findAll();

	ResultDTO addGroup(GroupDTO groupDTO, RequestDTO requestDTO);

	ResultDTO updateGroup(GroupDTO groupDTO, RequestDTO requestDTO);

    Page<Group> getAllGroups(Pageable pageable);

    Page<Group> getAllGroups(Specification<Group> spec, Pageable pageable);

	ResponseEntity<GroupPageDTO> getGroups(GroupSearchDTO groupSearchDTO);
	
	List<GroupDTO> convertGroupsToGroupDTOs(List<Group> groups, GroupConvertCriteriaDTO convertCriteria);

	GroupDTO getGroupDTOById(Integer groupId);







}





