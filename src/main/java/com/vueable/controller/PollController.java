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

import com.vueable.domain.Poll;
import com.vueable.dto.PollDTO;
import com.vueable.dto.PollSearchDTO;
import com.vueable.dto.PollPageDTO;
import com.vueable.service.PollService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/poll")
@RestController
public class PollController {

	private final static Logger logger = LoggerFactory.getLogger(PollController.class);

	@Autowired
	PollService pollService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Poll> getAll() {

		List<Poll> polls = pollService.findAll();
		
		return polls;	
	}

	@GetMapping(value = "/{pollId}")
	@ResponseBody
	public PollDTO getPoll(@PathVariable Integer pollId) {
		
		return (pollService.getPollDTOById(pollId));
	}

 	@RequestMapping(value = "/addPoll", method = RequestMethod.POST)
	public ResponseEntity<?> addPoll(@RequestBody PollDTO pollDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = pollService.addPoll(pollDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/polls")
	public ResponseEntity<PollPageDTO> getPolls(PollSearchDTO pollSearchDTO) {
 
		return pollService.getPolls(pollSearchDTO);
	}	

	@RequestMapping(value = "/updatePoll", method = RequestMethod.POST)
	public ResponseEntity<?> updatePoll(@RequestBody PollDTO pollDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = pollService.updatePoll(pollDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
