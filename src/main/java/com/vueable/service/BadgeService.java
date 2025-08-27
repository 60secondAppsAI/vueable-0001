package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Badge;
import com.vueable.dto.BadgeDTO;
import com.vueable.dto.BadgeSearchDTO;
import com.vueable.dto.BadgePageDTO;
import com.vueable.dto.BadgeConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BadgeService extends GenericService<Badge, Integer> {

	List<Badge> findAll();

	ResultDTO addBadge(BadgeDTO badgeDTO, RequestDTO requestDTO);

	ResultDTO updateBadge(BadgeDTO badgeDTO, RequestDTO requestDTO);

    Page<Badge> getAllBadges(Pageable pageable);

    Page<Badge> getAllBadges(Specification<Badge> spec, Pageable pageable);

	ResponseEntity<BadgePageDTO> getBadges(BadgeSearchDTO badgeSearchDTO);
	
	List<BadgeDTO> convertBadgesToBadgeDTOs(List<Badge> badges, BadgeConvertCriteriaDTO convertCriteria);

	BadgeDTO getBadgeDTOById(Integer badgeId);







}





