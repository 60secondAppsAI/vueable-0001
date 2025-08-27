package com.vueable.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.vueable.dao.GenericDAO;
import com.vueable.service.GenericService;
import com.vueable.service.impl.GenericServiceImpl;
import com.vueable.dao.GroupMemberDAO;
import com.vueable.domain.GroupMember;
import com.vueable.dto.GroupMemberDTO;
import com.vueable.dto.GroupMemberSearchDTO;
import com.vueable.dto.GroupMemberPageDTO;
import com.vueable.dto.GroupMemberConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.GroupMemberService;
import com.vueable.util.ControllerUtils;





@Service
public class GroupMemberServiceImpl extends GenericServiceImpl<GroupMember, Integer> implements GroupMemberService {

    private final static Logger logger = LoggerFactory.getLogger(GroupMemberServiceImpl.class);

	@Autowired
	GroupMemberDAO groupMemberDao;

	


	@Override
	public GenericDAO<GroupMember, Integer> getDAO() {
		return (GenericDAO<GroupMember, Integer>) groupMemberDao;
	}
	
	public List<GroupMember> findAll () {
		List<GroupMember> groupMembers = groupMemberDao.findAll();
		
		return groupMembers;	
		
	}

	public ResultDTO addGroupMember(GroupMemberDTO groupMemberDTO, RequestDTO requestDTO) {

		GroupMember groupMember = new GroupMember();

		groupMember.setGroupMemberId(groupMemberDTO.getGroupMemberId());


		groupMember.setJoinedDate(groupMemberDTO.getJoinedDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		groupMember = groupMemberDao.save(groupMember);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<GroupMember> getAllGroupMembers(Pageable pageable) {
		return groupMemberDao.findAll(pageable);
	}

	public Page<GroupMember> getAllGroupMembers(Specification<GroupMember> spec, Pageable pageable) {
		return groupMemberDao.findAll(spec, pageable);
	}

	public ResponseEntity<GroupMemberPageDTO> getGroupMembers(GroupMemberSearchDTO groupMemberSearchDTO) {
	
			Integer groupMemberId = groupMemberSearchDTO.getGroupMemberId(); 
   			String sortBy = groupMemberSearchDTO.getSortBy();
			String sortOrder = groupMemberSearchDTO.getSortOrder();
			String searchQuery = groupMemberSearchDTO.getSearchQuery();
			Integer page = groupMemberSearchDTO.getPage();
			Integer size = groupMemberSearchDTO.getSize();

	        Specification<GroupMember> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, groupMemberId, "groupMemberId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<GroupMember> groupMembers = this.getAllGroupMembers(spec, pageable);
		
		//System.out.println(String.valueOf(groupMembers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(groupMembers.getTotalPages()));
		
		List<GroupMember> groupMembersList = groupMembers.getContent();
		
		GroupMemberConvertCriteriaDTO convertCriteria = new GroupMemberConvertCriteriaDTO();
		List<GroupMemberDTO> groupMemberDTOs = this.convertGroupMembersToGroupMemberDTOs(groupMembersList,convertCriteria);
		
		GroupMemberPageDTO groupMemberPageDTO = new GroupMemberPageDTO();
		groupMemberPageDTO.setGroupMembers(groupMemberDTOs);
		groupMemberPageDTO.setTotalElements(groupMembers.getTotalElements());
		return ResponseEntity.ok(groupMemberPageDTO);
	}

	public List<GroupMemberDTO> convertGroupMembersToGroupMemberDTOs(List<GroupMember> groupMembers, GroupMemberConvertCriteriaDTO convertCriteria) {
		
		List<GroupMemberDTO> groupMemberDTOs = new ArrayList<GroupMemberDTO>();
		
		for (GroupMember groupMember : groupMembers) {
			groupMemberDTOs.add(convertGroupMemberToGroupMemberDTO(groupMember,convertCriteria));
		}
		
		return groupMemberDTOs;

	}
	
	public GroupMemberDTO convertGroupMemberToGroupMemberDTO(GroupMember groupMember, GroupMemberConvertCriteriaDTO convertCriteria) {
		
		GroupMemberDTO groupMemberDTO = new GroupMemberDTO();
		
		groupMemberDTO.setGroupMemberId(groupMember.getGroupMemberId());

	
		groupMemberDTO.setJoinedDate(groupMember.getJoinedDate());

	

		
		return groupMemberDTO;
	}

	public ResultDTO updateGroupMember(GroupMemberDTO groupMemberDTO, RequestDTO requestDTO) {
		
		GroupMember groupMember = groupMemberDao.getById(groupMemberDTO.getGroupMemberId());

		groupMember.setGroupMemberId(ControllerUtils.setValue(groupMember.getGroupMemberId(), groupMemberDTO.getGroupMemberId()));

		groupMember.setJoinedDate(ControllerUtils.setValue(groupMember.getJoinedDate(), groupMemberDTO.getJoinedDate()));



        groupMember = groupMemberDao.save(groupMember);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public GroupMemberDTO getGroupMemberDTOById(Integer groupMemberId) {
	
		GroupMember groupMember = groupMemberDao.getById(groupMemberId);
			
		
		GroupMemberConvertCriteriaDTO convertCriteria = new GroupMemberConvertCriteriaDTO();
		return(this.convertGroupMemberToGroupMemberDTO(groupMember,convertCriteria));
	}







}
