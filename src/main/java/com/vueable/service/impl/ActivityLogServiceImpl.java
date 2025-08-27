package com.vueable.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.vueable.dao.GenericDAO;
import com.vueable.service.GenericService;
import com.vueable.service.impl.GenericServiceImpl;
import com.vueable.dao.ActivityLogDAO;
import com.vueable.domain.ActivityLog;
import com.vueable.dto.ActivityLogDTO;
import com.vueable.dto.ActivityLogSearchDTO;
import com.vueable.dto.ActivityLogPageDTO;
import com.vueable.dto.ActivityLogConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.ActivityLogService;
import com.vueable.util.ControllerUtils;





@Service
public class ActivityLogServiceImpl extends GenericServiceImpl<ActivityLog, Integer> implements ActivityLogService {

    private final static Logger logger = LoggerFactory.getLogger(ActivityLogServiceImpl.class);

	@Autowired
	ActivityLogDAO activityLogDao;

	


	@Override
	public GenericDAO<ActivityLog, Integer> getDAO() {
		return (GenericDAO<ActivityLog, Integer>) activityLogDao;
	}
	
	public List<ActivityLog> findAll () {
		List<ActivityLog> activityLogs = activityLogDao.findAll();
		
		return activityLogs;	
		
	}

	public ResultDTO addActivityLog(ActivityLogDTO activityLogDTO, RequestDTO requestDTO) {

		ActivityLog activityLog = new ActivityLog();

		activityLog.setActivityLogId(activityLogDTO.getActivityLogId());


		activityLog.setActivityDescription(activityLogDTO.getActivityDescription());


		activityLog.setActivityDate(activityLogDTO.getActivityDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		activityLog = activityLogDao.save(activityLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ActivityLog> getAllActivityLogs(Pageable pageable) {
		return activityLogDao.findAll(pageable);
	}

	public Page<ActivityLog> getAllActivityLogs(Specification<ActivityLog> spec, Pageable pageable) {
		return activityLogDao.findAll(spec, pageable);
	}

	public ResponseEntity<ActivityLogPageDTO> getActivityLogs(ActivityLogSearchDTO activityLogSearchDTO) {
	
			Integer activityLogId = activityLogSearchDTO.getActivityLogId(); 
 			String activityDescription = activityLogSearchDTO.getActivityDescription(); 
   			String sortBy = activityLogSearchDTO.getSortBy();
			String sortOrder = activityLogSearchDTO.getSortOrder();
			String searchQuery = activityLogSearchDTO.getSearchQuery();
			Integer page = activityLogSearchDTO.getPage();
			Integer size = activityLogSearchDTO.getSize();

	        Specification<ActivityLog> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, activityLogId, "activityLogId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, activityDescription, "activityDescription"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("activityDescription")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ActivityLog> activityLogs = this.getAllActivityLogs(spec, pageable);
		
		//System.out.println(String.valueOf(activityLogs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(activityLogs.getTotalPages()));
		
		List<ActivityLog> activityLogsList = activityLogs.getContent();
		
		ActivityLogConvertCriteriaDTO convertCriteria = new ActivityLogConvertCriteriaDTO();
		List<ActivityLogDTO> activityLogDTOs = this.convertActivityLogsToActivityLogDTOs(activityLogsList,convertCriteria);
		
		ActivityLogPageDTO activityLogPageDTO = new ActivityLogPageDTO();
		activityLogPageDTO.setActivityLogs(activityLogDTOs);
		activityLogPageDTO.setTotalElements(activityLogs.getTotalElements());
		return ResponseEntity.ok(activityLogPageDTO);
	}

	public List<ActivityLogDTO> convertActivityLogsToActivityLogDTOs(List<ActivityLog> activityLogs, ActivityLogConvertCriteriaDTO convertCriteria) {
		
		List<ActivityLogDTO> activityLogDTOs = new ArrayList<ActivityLogDTO>();
		
		for (ActivityLog activityLog : activityLogs) {
			activityLogDTOs.add(convertActivityLogToActivityLogDTO(activityLog,convertCriteria));
		}
		
		return activityLogDTOs;

	}
	
	public ActivityLogDTO convertActivityLogToActivityLogDTO(ActivityLog activityLog, ActivityLogConvertCriteriaDTO convertCriteria) {
		
		ActivityLogDTO activityLogDTO = new ActivityLogDTO();
		
		activityLogDTO.setActivityLogId(activityLog.getActivityLogId());

	
		activityLogDTO.setActivityDescription(activityLog.getActivityDescription());

	
		activityLogDTO.setActivityDate(activityLog.getActivityDate());

	

		
		return activityLogDTO;
	}

	public ResultDTO updateActivityLog(ActivityLogDTO activityLogDTO, RequestDTO requestDTO) {
		
		ActivityLog activityLog = activityLogDao.getById(activityLogDTO.getActivityLogId());

		activityLog.setActivityLogId(ControllerUtils.setValue(activityLog.getActivityLogId(), activityLogDTO.getActivityLogId()));

		activityLog.setActivityDescription(ControllerUtils.setValue(activityLog.getActivityDescription(), activityLogDTO.getActivityDescription()));

		activityLog.setActivityDate(ControllerUtils.setValue(activityLog.getActivityDate(), activityLogDTO.getActivityDate()));



        activityLog = activityLogDao.save(activityLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ActivityLogDTO getActivityLogDTOById(Integer activityLogId) {
	
		ActivityLog activityLog = activityLogDao.getById(activityLogId);
			
		
		ActivityLogConvertCriteriaDTO convertCriteria = new ActivityLogConvertCriteriaDTO();
		return(this.convertActivityLogToActivityLogDTO(activityLog,convertCriteria));
	}







}
