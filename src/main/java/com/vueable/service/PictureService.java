package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Picture;
import com.vueable.dto.PictureDTO;
import com.vueable.dto.PictureSearchDTO;
import com.vueable.dto.PicturePageDTO;
import com.vueable.dto.PictureConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PictureService extends GenericService<Picture, Integer> {

	List<Picture> findAll();

	ResultDTO addPicture(PictureDTO pictureDTO, RequestDTO requestDTO);

	ResultDTO updatePicture(PictureDTO pictureDTO, RequestDTO requestDTO);

    Page<Picture> getAllPictures(Pageable pageable);

    Page<Picture> getAllPictures(Specification<Picture> spec, Pageable pageable);

	ResponseEntity<PicturePageDTO> getPictures(PictureSearchDTO pictureSearchDTO);
	
	List<PictureDTO> convertPicturesToPictureDTOs(List<Picture> pictures, PictureConvertCriteriaDTO convertCriteria);

	PictureDTO getPictureDTOById(Integer pictureId);







}





