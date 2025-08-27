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
import com.vueable.dao.PictureDAO;
import com.vueable.domain.Picture;
import com.vueable.dto.PictureDTO;
import com.vueable.dto.PictureSearchDTO;
import com.vueable.dto.PicturePageDTO;
import com.vueable.dto.PictureConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.PictureService;
import com.vueable.util.ControllerUtils;





@Service
public class PictureServiceImpl extends GenericServiceImpl<Picture, Integer> implements PictureService {

    private final static Logger logger = LoggerFactory.getLogger(PictureServiceImpl.class);

	@Autowired
	PictureDAO pictureDao;

	


	@Override
	public GenericDAO<Picture, Integer> getDAO() {
		return (GenericDAO<Picture, Integer>) pictureDao;
	}
	
	public List<Picture> findAll () {
		List<Picture> pictures = pictureDao.findAll();
		
		return pictures;	
		
	}

	public ResultDTO addPicture(PictureDTO pictureDTO, RequestDTO requestDTO) {

		Picture picture = new Picture();

		picture.setPictureId(pictureDTO.getPictureId());


		picture.setUrl(pictureDTO.getUrl());


		picture.setDescription(pictureDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		picture = pictureDao.save(picture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Picture> getAllPictures(Pageable pageable) {
		return pictureDao.findAll(pageable);
	}

	public Page<Picture> getAllPictures(Specification<Picture> spec, Pageable pageable) {
		return pictureDao.findAll(spec, pageable);
	}

	public ResponseEntity<PicturePageDTO> getPictures(PictureSearchDTO pictureSearchDTO) {
	
			Integer pictureId = pictureSearchDTO.getPictureId(); 
 			String url = pictureSearchDTO.getUrl(); 
 			String description = pictureSearchDTO.getDescription(); 
 			String sortBy = pictureSearchDTO.getSortBy();
			String sortOrder = pictureSearchDTO.getSortOrder();
			String searchQuery = pictureSearchDTO.getSearchQuery();
			Integer page = pictureSearchDTO.getPage();
			Integer size = pictureSearchDTO.getSize();

	        Specification<Picture> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, pictureId, "pictureId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, url, "url"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("url")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Picture> pictures = this.getAllPictures(spec, pageable);
		
		//System.out.println(String.valueOf(pictures.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(pictures.getTotalPages()));
		
		List<Picture> picturesList = pictures.getContent();
		
		PictureConvertCriteriaDTO convertCriteria = new PictureConvertCriteriaDTO();
		List<PictureDTO> pictureDTOs = this.convertPicturesToPictureDTOs(picturesList,convertCriteria);
		
		PicturePageDTO picturePageDTO = new PicturePageDTO();
		picturePageDTO.setPictures(pictureDTOs);
		picturePageDTO.setTotalElements(pictures.getTotalElements());
		return ResponseEntity.ok(picturePageDTO);
	}

	public List<PictureDTO> convertPicturesToPictureDTOs(List<Picture> pictures, PictureConvertCriteriaDTO convertCriteria) {
		
		List<PictureDTO> pictureDTOs = new ArrayList<PictureDTO>();
		
		for (Picture picture : pictures) {
			pictureDTOs.add(convertPictureToPictureDTO(picture,convertCriteria));
		}
		
		return pictureDTOs;

	}
	
	public PictureDTO convertPictureToPictureDTO(Picture picture, PictureConvertCriteriaDTO convertCriteria) {
		
		PictureDTO pictureDTO = new PictureDTO();
		
		pictureDTO.setPictureId(picture.getPictureId());

	
		pictureDTO.setUrl(picture.getUrl());

	
		pictureDTO.setDescription(picture.getDescription());

	

		
		return pictureDTO;
	}

	public ResultDTO updatePicture(PictureDTO pictureDTO, RequestDTO requestDTO) {
		
		Picture picture = pictureDao.getById(pictureDTO.getPictureId());

		picture.setPictureId(ControllerUtils.setValue(picture.getPictureId(), pictureDTO.getPictureId()));

		picture.setUrl(ControllerUtils.setValue(picture.getUrl(), pictureDTO.getUrl()));

		picture.setDescription(ControllerUtils.setValue(picture.getDescription(), pictureDTO.getDescription()));



        picture = pictureDao.save(picture);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PictureDTO getPictureDTOById(Integer pictureId) {
	
		Picture picture = pictureDao.getById(pictureId);
			
		
		PictureConvertCriteriaDTO convertCriteria = new PictureConvertCriteriaDTO();
		return(this.convertPictureToPictureDTO(picture,convertCriteria));
	}







}
