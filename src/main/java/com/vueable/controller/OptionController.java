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

import com.vueable.domain.Option;
import com.vueable.dto.OptionDTO;
import com.vueable.dto.OptionSearchDTO;
import com.vueable.dto.OptionPageDTO;
import com.vueable.service.OptionService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/option")
@RestController
public class OptionController {

	private final static Logger logger = LoggerFactory.getLogger(OptionController.class);

	@Autowired
	OptionService optionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Option> getAll() {

		List<Option> options = optionService.findAll();
		
		return options;	
	}

	@GetMapping(value = "/{optionId}")
	@ResponseBody
	public OptionDTO getOption(@PathVariable Integer optionId) {
		
		return (optionService.getOptionDTOById(optionId));
	}

 	@RequestMapping(value = "/addOption", method = RequestMethod.POST)
	public ResponseEntity<?> addOption(@RequestBody OptionDTO optionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = optionService.addOption(optionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/options")
	public ResponseEntity<OptionPageDTO> getOptions(OptionSearchDTO optionSearchDTO) {
 
		return optionService.getOptions(optionSearchDTO);
	}	

	@RequestMapping(value = "/updateOption", method = RequestMethod.POST)
	public ResponseEntity<?> updateOption(@RequestBody OptionDTO optionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = optionService.updateOption(optionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
