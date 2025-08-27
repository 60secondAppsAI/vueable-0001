package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.GroupMember;
import com.vueable.dto.GroupMemberDTO;
import com.vueable.dto.GroupMemberSearchDTO;
import com.vueable.dto.GroupMemberPageDTO;
import com.vueable.dto.GroupMemberConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GroupMemberService extends GenericService<GroupMember, Integer> {

	List<GroupMember> findAll();

	ResultDTO addGroupMember(GroupMemberDTO groupMemberDTO, RequestDTO requestDTO);

	ResultDTO updateGroupMember(GroupMemberDTO groupMemberDTO, RequestDTO requestDTO);

    Page<GroupMember> getAllGroupMembers(Pageable pageable);

    Page<GroupMember> getAllGroupMembers(Specification<GroupMember> spec, Pageable pageable);

	ResponseEntity<GroupMemberPageDTO> getGroupMembers(GroupMemberSearchDTO groupMemberSearchDTO);
	
	List<GroupMemberDTO> convertGroupMembersToGroupMemberDTOs(List<GroupMember> groupMembers, GroupMemberConvertCriteriaDTO convertCriteria);

	GroupMemberDTO getGroupMemberDTOById(Integer groupMemberId);







}





