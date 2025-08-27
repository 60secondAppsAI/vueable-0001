package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Like;
import com.vueable.dto.LikeDTO;
import com.vueable.dto.LikeSearchDTO;
import com.vueable.dto.LikePageDTO;
import com.vueable.dto.LikeConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface LikeService extends GenericService<Like, Integer> {

	List<Like> findAll();

	ResultDTO addLike(LikeDTO likeDTO, RequestDTO requestDTO);

	ResultDTO updateLike(LikeDTO likeDTO, RequestDTO requestDTO);

    Page<Like> getAllLikes(Pageable pageable);

    Page<Like> getAllLikes(Specification<Like> spec, Pageable pageable);

	ResponseEntity<LikePageDTO> getLikes(LikeSearchDTO likeSearchDTO);
	
	List<LikeDTO> convertLikesToLikeDTOs(List<Like> likes, LikeConvertCriteriaDTO convertCriteria);

	LikeDTO getLikeDTOById(Integer likeId);







}





