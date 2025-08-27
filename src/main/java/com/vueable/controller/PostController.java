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

import com.vueable.domain.Post;
import com.vueable.dto.PostDTO;
import com.vueable.dto.PostSearchDTO;
import com.vueable.dto.PostPageDTO;
import com.vueable.service.PostService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/post")
@RestController
public class PostController {

	private final static Logger logger = LoggerFactory.getLogger(PostController.class);

	@Autowired
	PostService postService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Post> getAll() {

		List<Post> posts = postService.findAll();
		
		return posts;	
	}

	@GetMapping(value = "/{postId}")
	@ResponseBody
	public PostDTO getPost(@PathVariable Integer postId) {
		
		return (postService.getPostDTOById(postId));
	}

 	@RequestMapping(value = "/addPost", method = RequestMethod.POST)
	public ResponseEntity<?> addPost(@RequestBody PostDTO postDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = postService.addPost(postDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/posts")
	public ResponseEntity<PostPageDTO> getPosts(PostSearchDTO postSearchDTO) {
 
		return postService.getPosts(postSearchDTO);
	}	

	@RequestMapping(value = "/updatePost", method = RequestMethod.POST)
	public ResponseEntity<?> updatePost(@RequestBody PostDTO postDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = postService.updatePost(postDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
