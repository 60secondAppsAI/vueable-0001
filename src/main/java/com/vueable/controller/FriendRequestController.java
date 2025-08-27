package com.vueable.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.vueable.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.vueable.domain.FriendRequest;
import com.vueable.dto.FriendRequestDTO;
import com.vueable.dto.FriendRequestSearchDTO;
import com.vueable.dto.FriendRequestPageDTO;
import com.vueable.service.FriendRequestService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/friendRequest")
@RestController
public class FriendRequestController {

	private final static Logger logger = LoggerFactory.getLogger(FriendRequestController.class);

	@Autowired
	FriendRequestService friendRequestService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<FriendRequest> getAll() {

		List<FriendRequest> friendRequests = friendRequestService.findAll();
		
		return friendRequests;	
	}

	@GetMapping(value = "/{friendRequestId}")
	@ResponseBody
	public FriendRequestDTO getFriendRequest(@PathVariable Integer friendRequestId) {
		
		return (friendRequestService.getFriendRequestDTOById(friendRequestId));
	}

 	@RequestMapping(value = "/addFriendRequest", method = RequestMethod.POST)
	public ResponseEntity<?> addFriendRequest(@RequestBody FriendRequestDTO friendRequestDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = friendRequestService.addFriendRequest(friendRequestDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/friendRequests")
	public ResponseEntity<FriendRequestPageDTO> getFriendRequests(FriendRequestSearchDTO friendRequestSearchDTO) {
 
		return friendRequestService.getFriendRequests(friendRequestSearchDTO);
	}	

	@RequestMapping(value = "/updateFriendRequest", method = RequestMethod.POST)
	public ResponseEntity<?> updateFriendRequest(@RequestBody FriendRequestDTO friendRequestDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = friendRequestService.updateFriendRequest(friendRequestDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
