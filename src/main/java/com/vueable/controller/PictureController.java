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

import com.vueable.domain.Picture;
import com.vueable.dto.PictureDTO;
import com.vueable.dto.PictureSearchDTO;
import com.vueable.dto.PicturePageDTO;
import com.vueable.service.PictureService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/picture")
@RestController
public class PictureController {

	private final static Logger logger = LoggerFactory.getLogger(PictureController.class);

	@Autowired
	PictureService pictureService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Picture> getAll() {

		List<Picture> pictures = pictureService.findAll();
		
		return pictures;	
	}

	@GetMapping(value = "/{pictureId}")
	@ResponseBody
	public PictureDTO getPicture(@PathVariable Integer pictureId) {
		
		return (pictureService.getPictureDTOById(pictureId));
	}

 	@RequestMapping(value = "/addPicture", method = RequestMethod.POST)
	public ResponseEntity<?> addPicture(@RequestBody PictureDTO pictureDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = pictureService.addPicture(pictureDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/pictures")
	public ResponseEntity<PicturePageDTO> getPictures(PictureSearchDTO pictureSearchDTO) {
 
		return pictureService.getPictures(pictureSearchDTO);
	}	

	@RequestMapping(value = "/updatePicture", method = RequestMethod.POST)
	public ResponseEntity<?> updatePicture(@RequestBody PictureDTO pictureDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = pictureService.updatePicture(pictureDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
