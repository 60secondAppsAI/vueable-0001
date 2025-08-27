package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.FriendRequest;
import com.vueable.dto.FriendRequestDTO;
import com.vueable.dto.FriendRequestSearchDTO;
import com.vueable.dto.FriendRequestPageDTO;
import com.vueable.dto.FriendRequestConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FriendRequestService extends GenericService<FriendRequest, Integer> {

	List<FriendRequest> findAll();

	ResultDTO addFriendRequest(FriendRequestDTO friendRequestDTO, RequestDTO requestDTO);

	ResultDTO updateFriendRequest(FriendRequestDTO friendRequestDTO, RequestDTO requestDTO);

    Page<FriendRequest> getAllFriendRequests(Pageable pageable);

    Page<FriendRequest> getAllFriendRequests(Specification<FriendRequest> spec, Pageable pageable);

	ResponseEntity<FriendRequestPageDTO> getFriendRequests(FriendRequestSearchDTO friendRequestSearchDTO);
	
	List<FriendRequestDTO> convertFriendRequestsToFriendRequestDTOs(List<FriendRequest> friendRequests, FriendRequestConvertCriteriaDTO convertCriteria);

	FriendRequestDTO getFriendRequestDTOById(Integer friendRequestId);







}





