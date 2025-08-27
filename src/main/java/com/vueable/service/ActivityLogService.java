package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.ActivityLog;
import com.vueable.dto.ActivityLogDTO;
import com.vueable.dto.ActivityLogSearchDTO;
import com.vueable.dto.ActivityLogPageDTO;
import com.vueable.dto.ActivityLogConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ActivityLogService extends GenericService<ActivityLog, Integer> {

	List<ActivityLog> findAll();

	ResultDTO addActivityLog(ActivityLogDTO activityLogDTO, RequestDTO requestDTO);

	ResultDTO updateActivityLog(ActivityLogDTO activityLogDTO, RequestDTO requestDTO);

    Page<ActivityLog> getAllActivityLogs(Pageable pageable);

    Page<ActivityLog> getAllActivityLogs(Specification<ActivityLog> spec, Pageable pageable);

	ResponseEntity<ActivityLogPageDTO> getActivityLogs(ActivityLogSearchDTO activityLogSearchDTO);
	
	List<ActivityLogDTO> convertActivityLogsToActivityLogDTOs(List<ActivityLog> activityLogs, ActivityLogConvertCriteriaDTO convertCriteria);

	ActivityLogDTO getActivityLogDTOById(Integer activityLogId);







}





