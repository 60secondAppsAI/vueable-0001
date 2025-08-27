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
import com.vueable.dao.FriendRequestDAO;
import com.vueable.domain.FriendRequest;
import com.vueable.dto.FriendRequestDTO;
import com.vueable.dto.FriendRequestSearchDTO;
import com.vueable.dto.FriendRequestPageDTO;
import com.vueable.dto.FriendRequestConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.FriendRequestService;
import com.vueable.util.ControllerUtils;





@Service
public class FriendRequestServiceImpl extends GenericServiceImpl<FriendRequest, Integer> implements FriendRequestService {

    private final static Logger logger = LoggerFactory.getLogger(FriendRequestServiceImpl.class);

	@Autowired
	FriendRequestDAO friendRequestDao;

	


	@Override
	public GenericDAO<FriendRequest, Integer> getDAO() {
		return (GenericDAO<FriendRequest, Integer>) friendRequestDao;
	}
	
	public List<FriendRequest> findAll () {
		List<FriendRequest> friendRequests = friendRequestDao.findAll();
		
		return friendRequests;	
		
	}

	public ResultDTO addFriendRequest(FriendRequestDTO friendRequestDTO, RequestDTO requestDTO) {

		FriendRequest friendRequest = new FriendRequest();

		friendRequest.setFriendRequestId(friendRequestDTO.getFriendRequestId());


		friendRequest.setRequestDate(friendRequestDTO.getRequestDate());


		friendRequest.setStatus(friendRequestDTO.getStatus());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		friendRequest = friendRequestDao.save(friendRequest);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<FriendRequest> getAllFriendRequests(Pageable pageable) {
		return friendRequestDao.findAll(pageable);
	}

	public Page<FriendRequest> getAllFriendRequests(Specification<FriendRequest> spec, Pageable pageable) {
		return friendRequestDao.findAll(spec, pageable);
	}

	public ResponseEntity<FriendRequestPageDTO> getFriendRequests(FriendRequestSearchDTO friendRequestSearchDTO) {
	
			Integer friendRequestId = friendRequestSearchDTO.getFriendRequestId(); 
   			String status = friendRequestSearchDTO.getStatus(); 
 			String sortBy = friendRequestSearchDTO.getSortBy();
			String sortOrder = friendRequestSearchDTO.getSortOrder();
			String searchQuery = friendRequestSearchDTO.getSearchQuery();
			Integer page = friendRequestSearchDTO.getPage();
			Integer size = friendRequestSearchDTO.getSize();

	        Specification<FriendRequest> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, friendRequestId, "friendRequestId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<FriendRequest> friendRequests = this.getAllFriendRequests(spec, pageable);
		
		//System.out.println(String.valueOf(friendRequests.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(friendRequests.getTotalPages()));
		
		List<FriendRequest> friendRequestsList = friendRequests.getContent();
		
		FriendRequestConvertCriteriaDTO convertCriteria = new FriendRequestConvertCriteriaDTO();
		List<FriendRequestDTO> friendRequestDTOs = this.convertFriendRequestsToFriendRequestDTOs(friendRequestsList,convertCriteria);
		
		FriendRequestPageDTO friendRequestPageDTO = new FriendRequestPageDTO();
		friendRequestPageDTO.setFriendRequests(friendRequestDTOs);
		friendRequestPageDTO.setTotalElements(friendRequests.getTotalElements());
		return ResponseEntity.ok(friendRequestPageDTO);
	}

	public List<FriendRequestDTO> convertFriendRequestsToFriendRequestDTOs(List<FriendRequest> friendRequests, FriendRequestConvertCriteriaDTO convertCriteria) {
		
		List<FriendRequestDTO> friendRequestDTOs = new ArrayList<FriendRequestDTO>();
		
		for (FriendRequest friendRequest : friendRequests) {
			friendRequestDTOs.add(convertFriendRequestToFriendRequestDTO(friendRequest,convertCriteria));
		}
		
		return friendRequestDTOs;

	}
	
	public FriendRequestDTO convertFriendRequestToFriendRequestDTO(FriendRequest friendRequest, FriendRequestConvertCriteriaDTO convertCriteria) {
		
		FriendRequestDTO friendRequestDTO = new FriendRequestDTO();
		
		friendRequestDTO.setFriendRequestId(friendRequest.getFriendRequestId());

	
		friendRequestDTO.setRequestDate(friendRequest.getRequestDate());

	
		friendRequestDTO.setStatus(friendRequest.getStatus());

	

		
		return friendRequestDTO;
	}

	public ResultDTO updateFriendRequest(FriendRequestDTO friendRequestDTO, RequestDTO requestDTO) {
		
		FriendRequest friendRequest = friendRequestDao.getById(friendRequestDTO.getFriendRequestId());

		friendRequest.setFriendRequestId(ControllerUtils.setValue(friendRequest.getFriendRequestId(), friendRequestDTO.getFriendRequestId()));

		friendRequest.setRequestDate(ControllerUtils.setValue(friendRequest.getRequestDate(), friendRequestDTO.getRequestDate()));

		friendRequest.setStatus(ControllerUtils.setValue(friendRequest.getStatus(), friendRequestDTO.getStatus()));



        friendRequest = friendRequestDao.save(friendRequest);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FriendRequestDTO getFriendRequestDTOById(Integer friendRequestId) {
	
		FriendRequest friendRequest = friendRequestDao.getById(friendRequestId);
			
		
		FriendRequestConvertCriteriaDTO convertCriteria = new FriendRequestConvertCriteriaDTO();
		return(this.convertFriendRequestToFriendRequestDTO(friendRequest,convertCriteria));
	}







}
