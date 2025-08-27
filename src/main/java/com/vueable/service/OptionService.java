package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Option;
import com.vueable.dto.OptionDTO;
import com.vueable.dto.OptionSearchDTO;
import com.vueable.dto.OptionPageDTO;
import com.vueable.dto.OptionConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OptionService extends GenericService<Option, Integer> {

	List<Option> findAll();

	ResultDTO addOption(OptionDTO optionDTO, RequestDTO requestDTO);

	ResultDTO updateOption(OptionDTO optionDTO, RequestDTO requestDTO);

    Page<Option> getAllOptions(Pageable pageable);

    Page<Option> getAllOptions(Specification<Option> spec, Pageable pageable);

	ResponseEntity<OptionPageDTO> getOptions(OptionSearchDTO optionSearchDTO);
	
	List<OptionDTO> convertOptionsToOptionDTOs(List<Option> options, OptionConvertCriteriaDTO convertCriteria);

	OptionDTO getOptionDTOById(Integer optionId);







}





