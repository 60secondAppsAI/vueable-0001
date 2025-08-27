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

import com.vueable.domain.GroupMember;
import com.vueable.dto.GroupMemberDTO;
import com.vueable.dto.GroupMemberSearchDTO;
import com.vueable.dto.GroupMemberPageDTO;
import com.vueable.service.GroupMemberService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/groupMember")
@RestController
public class GroupMemberController {

	private final static Logger logger = LoggerFactory.getLogger(GroupMemberController.class);

	@Autowired
	GroupMemberService groupMemberService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<GroupMember> getAll() {

		List<GroupMember> groupMembers = groupMemberService.findAll();
		
		return groupMembers;	
	}

	@GetMapping(value = "/{groupMemberId}")
	@ResponseBody
	public GroupMemberDTO getGroupMember(@PathVariable Integer groupMemberId) {
		
		return (groupMemberService.getGroupMemberDTOById(groupMemberId));
	}

 	@RequestMapping(value = "/addGroupMember", method = RequestMethod.POST)
	public ResponseEntity<?> addGroupMember(@RequestBody GroupMemberDTO groupMemberDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = groupMemberService.addGroupMember(groupMemberDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/groupMembers")
	public ResponseEntity<GroupMemberPageDTO> getGroupMembers(GroupMemberSearchDTO groupMemberSearchDTO) {
 
		return groupMemberService.getGroupMembers(groupMemberSearchDTO);
	}	

	@RequestMapping(value = "/updateGroupMember", method = RequestMethod.POST)
	public ResponseEntity<?> updateGroupMember(@RequestBody GroupMemberDTO groupMemberDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = groupMemberService.updateGroupMember(groupMemberDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
