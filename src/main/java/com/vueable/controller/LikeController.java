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

import com.vueable.domain.Like;
import com.vueable.dto.LikeDTO;
import com.vueable.dto.LikeSearchDTO;
import com.vueable.dto.LikePageDTO;
import com.vueable.service.LikeService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/like")
@RestController
public class LikeController {

	private final static Logger logger = LoggerFactory.getLogger(LikeController.class);

	@Autowired
	LikeService likeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Like> getAll() {

		List<Like> likes = likeService.findAll();
		
		return likes;	
	}

	@GetMapping(value = "/{likeId}")
	@ResponseBody
	public LikeDTO getLike(@PathVariable Integer likeId) {
		
		return (likeService.getLikeDTOById(likeId));
	}

 	@RequestMapping(value = "/addLike", method = RequestMethod.POST)
	public ResponseEntity<?> addLike(@RequestBody LikeDTO likeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = likeService.addLike(likeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/likes")
	public ResponseEntity<LikePageDTO> getLikes(LikeSearchDTO likeSearchDTO) {
 
		return likeService.getLikes(likeSearchDTO);
	}	

	@RequestMapping(value = "/updateLike", method = RequestMethod.POST)
	public ResponseEntity<?> updateLike(@RequestBody LikeDTO likeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = likeService.updateLike(likeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
