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
import com.vueable.dao.OptionDAO;
import com.vueable.domain.Option;
import com.vueable.dto.OptionDTO;
import com.vueable.dto.OptionSearchDTO;
import com.vueable.dto.OptionPageDTO;
import com.vueable.dto.OptionConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.OptionService;
import com.vueable.util.ControllerUtils;





@Service
public class OptionServiceImpl extends GenericServiceImpl<Option, Integer> implements OptionService {

    private final static Logger logger = LoggerFactory.getLogger(OptionServiceImpl.class);

	@Autowired
	OptionDAO optionDao;

	


	@Override
	public GenericDAO<Option, Integer> getDAO() {
		return (GenericDAO<Option, Integer>) optionDao;
	}
	
	public List<Option> findAll () {
		List<Option> options = optionDao.findAll();
		
		return options;	
		
	}

	public ResultDTO addOption(OptionDTO optionDTO, RequestDTO requestDTO) {

		Option option = new Option();

		option.setOptionId(optionDTO.getOptionId());


		option.setDescription(optionDTO.getDescription());


		option.setVotes(optionDTO.getVotes());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		option = optionDao.save(option);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Option> getAllOptions(Pageable pageable) {
		return optionDao.findAll(pageable);
	}

	public Page<Option> getAllOptions(Specification<Option> spec, Pageable pageable) {
		return optionDao.findAll(spec, pageable);
	}

	public ResponseEntity<OptionPageDTO> getOptions(OptionSearchDTO optionSearchDTO) {
	
			Integer optionId = optionSearchDTO.getOptionId(); 
 			String description = optionSearchDTO.getDescription(); 
  			String sortBy = optionSearchDTO.getSortBy();
			String sortOrder = optionSearchDTO.getSortOrder();
			String searchQuery = optionSearchDTO.getSearchQuery();
			Integer page = optionSearchDTO.getPage();
			Integer size = optionSearchDTO.getSize();

	        Specification<Option> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, optionId, "optionId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Option> options = this.getAllOptions(spec, pageable);
		
		//System.out.println(String.valueOf(options.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(options.getTotalPages()));
		
		List<Option> optionsList = options.getContent();
		
		OptionConvertCriteriaDTO convertCriteria = new OptionConvertCriteriaDTO();
		List<OptionDTO> optionDTOs = this.convertOptionsToOptionDTOs(optionsList,convertCriteria);
		
		OptionPageDTO optionPageDTO = new OptionPageDTO();
		optionPageDTO.setOptions(optionDTOs);
		optionPageDTO.setTotalElements(options.getTotalElements());
		return ResponseEntity.ok(optionPageDTO);
	}

	public List<OptionDTO> convertOptionsToOptionDTOs(List<Option> options, OptionConvertCriteriaDTO convertCriteria) {
		
		List<OptionDTO> optionDTOs = new ArrayList<OptionDTO>();
		
		for (Option option : options) {
			optionDTOs.add(convertOptionToOptionDTO(option,convertCriteria));
		}
		
		return optionDTOs;

	}
	
	public OptionDTO convertOptionToOptionDTO(Option option, OptionConvertCriteriaDTO convertCriteria) {
		
		OptionDTO optionDTO = new OptionDTO();
		
		optionDTO.setOptionId(option.getOptionId());

	
		optionDTO.setDescription(option.getDescription());

	
		optionDTO.setVotes(option.getVotes());

	

		
		return optionDTO;
	}

	public ResultDTO updateOption(OptionDTO optionDTO, RequestDTO requestDTO) {
		
		Option option = optionDao.getById(optionDTO.getOptionId());

		option.setOptionId(ControllerUtils.setValue(option.getOptionId(), optionDTO.getOptionId()));

		option.setDescription(ControllerUtils.setValue(option.getDescription(), optionDTO.getDescription()));

		option.setVotes(ControllerUtils.setValue(option.getVotes(), optionDTO.getVotes()));



        option = optionDao.save(option);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public OptionDTO getOptionDTOById(Integer optionId) {
	
		Option option = optionDao.getById(optionId);
			
		
		OptionConvertCriteriaDTO convertCriteria = new OptionConvertCriteriaDTO();
		return(this.convertOptionToOptionDTO(option,convertCriteria));
	}







}
