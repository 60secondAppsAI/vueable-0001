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
import com.vueable.dao.PollDAO;
import com.vueable.domain.Poll;
import com.vueable.dto.PollDTO;
import com.vueable.dto.PollSearchDTO;
import com.vueable.dto.PollPageDTO;
import com.vueable.dto.PollConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.PollService;
import com.vueable.util.ControllerUtils;





@Service
public class PollServiceImpl extends GenericServiceImpl<Poll, Integer> implements PollService {

    private final static Logger logger = LoggerFactory.getLogger(PollServiceImpl.class);

	@Autowired
	PollDAO pollDao;

	


	@Override
	public GenericDAO<Poll, Integer> getDAO() {
		return (GenericDAO<Poll, Integer>) pollDao;
	}
	
	public List<Poll> findAll () {
		List<Poll> polls = pollDao.findAll();
		
		return polls;	
		
	}

	public ResultDTO addPoll(PollDTO pollDTO, RequestDTO requestDTO) {

		Poll poll = new Poll();

		poll.setPollId(pollDTO.getPollId());


		poll.setQuestion(pollDTO.getQuestion());


		poll.setCreatedDate(pollDTO.getCreatedDate());


		poll.setExpiresDate(pollDTO.getExpiresDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		poll = pollDao.save(poll);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Poll> getAllPolls(Pageable pageable) {
		return pollDao.findAll(pageable);
	}

	public Page<Poll> getAllPolls(Specification<Poll> spec, Pageable pageable) {
		return pollDao.findAll(spec, pageable);
	}

	public ResponseEntity<PollPageDTO> getPolls(PollSearchDTO pollSearchDTO) {
	
			Integer pollId = pollSearchDTO.getPollId(); 
 			String question = pollSearchDTO.getQuestion(); 
     			String sortBy = pollSearchDTO.getSortBy();
			String sortOrder = pollSearchDTO.getSortOrder();
			String searchQuery = pollSearchDTO.getSearchQuery();
			Integer page = pollSearchDTO.getPage();
			Integer size = pollSearchDTO.getSize();

	        Specification<Poll> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, pollId, "pollId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, question, "question"); 
			
 			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("question")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Poll> polls = this.getAllPolls(spec, pageable);
		
		//System.out.println(String.valueOf(polls.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(polls.getTotalPages()));
		
		List<Poll> pollsList = polls.getContent();
		
		PollConvertCriteriaDTO convertCriteria = new PollConvertCriteriaDTO();
		List<PollDTO> pollDTOs = this.convertPollsToPollDTOs(pollsList,convertCriteria);
		
		PollPageDTO pollPageDTO = new PollPageDTO();
		pollPageDTO.setPolls(pollDTOs);
		pollPageDTO.setTotalElements(polls.getTotalElements());
		return ResponseEntity.ok(pollPageDTO);
	}

	public List<PollDTO> convertPollsToPollDTOs(List<Poll> polls, PollConvertCriteriaDTO convertCriteria) {
		
		List<PollDTO> pollDTOs = new ArrayList<PollDTO>();
		
		for (Poll poll : polls) {
			pollDTOs.add(convertPollToPollDTO(poll,convertCriteria));
		}
		
		return pollDTOs;

	}
	
	public PollDTO convertPollToPollDTO(Poll poll, PollConvertCriteriaDTO convertCriteria) {
		
		PollDTO pollDTO = new PollDTO();
		
		pollDTO.setPollId(poll.getPollId());

	
		pollDTO.setQuestion(poll.getQuestion());

	
		pollDTO.setCreatedDate(poll.getCreatedDate());

	
		pollDTO.setExpiresDate(poll.getExpiresDate());

	

		
		return pollDTO;
	}

	public ResultDTO updatePoll(PollDTO pollDTO, RequestDTO requestDTO) {
		
		Poll poll = pollDao.getById(pollDTO.getPollId());

		poll.setPollId(ControllerUtils.setValue(poll.getPollId(), pollDTO.getPollId()));

		poll.setQuestion(ControllerUtils.setValue(poll.getQuestion(), pollDTO.getQuestion()));

		poll.setCreatedDate(ControllerUtils.setValue(poll.getCreatedDate(), pollDTO.getCreatedDate()));

		poll.setExpiresDate(ControllerUtils.setValue(poll.getExpiresDate(), pollDTO.getExpiresDate()));



        poll = pollDao.save(poll);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PollDTO getPollDTOById(Integer pollId) {
	
		Poll poll = pollDao.getById(pollId);
			
		
		PollConvertCriteriaDTO convertCriteria = new PollConvertCriteriaDTO();
		return(this.convertPollToPollDTO(poll,convertCriteria));
	}







}
