package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Poll;
import com.vueable.dto.PollDTO;
import com.vueable.dto.PollSearchDTO;
import com.vueable.dto.PollPageDTO;
import com.vueable.dto.PollConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PollService extends GenericService<Poll, Integer> {

	List<Poll> findAll();

	ResultDTO addPoll(PollDTO pollDTO, RequestDTO requestDTO);

	ResultDTO updatePoll(PollDTO pollDTO, RequestDTO requestDTO);

    Page<Poll> getAllPolls(Pageable pageable);

    Page<Poll> getAllPolls(Specification<Poll> spec, Pageable pageable);

	ResponseEntity<PollPageDTO> getPolls(PollSearchDTO pollSearchDTO);
	
	List<PollDTO> convertPollsToPollDTOs(List<Poll> polls, PollConvertCriteriaDTO convertCriteria);

	PollDTO getPollDTOById(Integer pollId);







}





