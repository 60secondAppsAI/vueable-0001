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

import com.vueable.domain.Video;
import com.vueable.dto.VideoDTO;
import com.vueable.dto.VideoSearchDTO;
import com.vueable.dto.VideoPageDTO;
import com.vueable.service.VideoService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/video")
@RestController
public class VideoController {

	private final static Logger logger = LoggerFactory.getLogger(VideoController.class);

	@Autowired
	VideoService videoService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Video> getAll() {

		List<Video> videos = videoService.findAll();
		
		return videos;	
	}

	@GetMapping(value = "/{videoId}")
	@ResponseBody
	public VideoDTO getVideo(@PathVariable Integer videoId) {
		
		return (videoService.getVideoDTOById(videoId));
	}

 	@RequestMapping(value = "/addVideo", method = RequestMethod.POST)
	public ResponseEntity<?> addVideo(@RequestBody VideoDTO videoDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = videoService.addVideo(videoDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/videos")
	public ResponseEntity<VideoPageDTO> getVideos(VideoSearchDTO videoSearchDTO) {
 
		return videoService.getVideos(videoSearchDTO);
	}	

	@RequestMapping(value = "/updateVideo", method = RequestMethod.POST)
	public ResponseEntity<?> updateVideo(@RequestBody VideoDTO videoDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = videoService.updateVideo(videoDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
