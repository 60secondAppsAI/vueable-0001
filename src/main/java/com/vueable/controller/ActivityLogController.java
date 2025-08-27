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

import com.vueable.domain.ActivityLog;
import com.vueable.dto.ActivityLogDTO;
import com.vueable.dto.ActivityLogSearchDTO;
import com.vueable.dto.ActivityLogPageDTO;
import com.vueable.service.ActivityLogService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/activityLog")
@RestController
public class ActivityLogController {

	private final static Logger logger = LoggerFactory.getLogger(ActivityLogController.class);

	@Autowired
	ActivityLogService activityLogService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ActivityLog> getAll() {

		List<ActivityLog> activityLogs = activityLogService.findAll();
		
		return activityLogs;	
	}

	@GetMapping(value = "/{activityLogId}")
	@ResponseBody
	public ActivityLogDTO getActivityLog(@PathVariable Integer activityLogId) {
		
		return (activityLogService.getActivityLogDTOById(activityLogId));
	}

 	@RequestMapping(value = "/addActivityLog", method = RequestMethod.POST)
	public ResponseEntity<?> addActivityLog(@RequestBody ActivityLogDTO activityLogDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = activityLogService.addActivityLog(activityLogDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/activityLogs")
	public ResponseEntity<ActivityLogPageDTO> getActivityLogs(ActivityLogSearchDTO activityLogSearchDTO) {
 
		return activityLogService.getActivityLogs(activityLogSearchDTO);
	}	

	@RequestMapping(value = "/updateActivityLog", method = RequestMethod.POST)
	public ResponseEntity<?> updateActivityLog(@RequestBody ActivityLogDTO activityLogDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = activityLogService.updateActivityLog(activityLogDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
