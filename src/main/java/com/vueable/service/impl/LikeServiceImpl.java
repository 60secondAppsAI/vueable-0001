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
import com.vueable.dao.LikeDAO;
import com.vueable.domain.Like;
import com.vueable.dto.LikeDTO;
import com.vueable.dto.LikeSearchDTO;
import com.vueable.dto.LikePageDTO;
import com.vueable.dto.LikeConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.LikeService;
import com.vueable.util.ControllerUtils;





@Service
public class LikeServiceImpl extends GenericServiceImpl<Like, Integer> implements LikeService {

    private final static Logger logger = LoggerFactory.getLogger(LikeServiceImpl.class);

	@Autowired
	LikeDAO likeDao;

	


	@Override
	public GenericDAO<Like, Integer> getDAO() {
		return (GenericDAO<Like, Integer>) likeDao;
	}
	
	public List<Like> findAll () {
		List<Like> likes = likeDao.findAll();
		
		return likes;	
		
	}

	public ResultDTO addLike(LikeDTO likeDTO, RequestDTO requestDTO) {

		Like like = new Like();

		like.setLikeId(likeDTO.getLikeId());


		like.setLikedDate(likeDTO.getLikedDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		like = likeDao.save(like);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Like> getAllLikes(Pageable pageable) {
		return likeDao.findAll(pageable);
	}

	public Page<Like> getAllLikes(Specification<Like> spec, Pageable pageable) {
		return likeDao.findAll(spec, pageable);
	}

	public ResponseEntity<LikePageDTO> getLikes(LikeSearchDTO likeSearchDTO) {
	
			Integer likeId = likeSearchDTO.getLikeId(); 
   			String sortBy = likeSearchDTO.getSortBy();
			String sortOrder = likeSearchDTO.getSortOrder();
			String searchQuery = likeSearchDTO.getSearchQuery();
			Integer page = likeSearchDTO.getPage();
			Integer size = likeSearchDTO.getSize();

	        Specification<Like> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, likeId, "likeId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Like> likes = this.getAllLikes(spec, pageable);
		
		//System.out.println(String.valueOf(likes.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(likes.getTotalPages()));
		
		List<Like> likesList = likes.getContent();
		
		LikeConvertCriteriaDTO convertCriteria = new LikeConvertCriteriaDTO();
		List<LikeDTO> likeDTOs = this.convertLikesToLikeDTOs(likesList,convertCriteria);
		
		LikePageDTO likePageDTO = new LikePageDTO();
		likePageDTO.setLikes(likeDTOs);
		likePageDTO.setTotalElements(likes.getTotalElements());
		return ResponseEntity.ok(likePageDTO);
	}

	public List<LikeDTO> convertLikesToLikeDTOs(List<Like> likes, LikeConvertCriteriaDTO convertCriteria) {
		
		List<LikeDTO> likeDTOs = new ArrayList<LikeDTO>();
		
		for (Like like : likes) {
			likeDTOs.add(convertLikeToLikeDTO(like,convertCriteria));
		}
		
		return likeDTOs;

	}
	
	public LikeDTO convertLikeToLikeDTO(Like like, LikeConvertCriteriaDTO convertCriteria) {
		
		LikeDTO likeDTO = new LikeDTO();
		
		likeDTO.setLikeId(like.getLikeId());

	
		likeDTO.setLikedDate(like.getLikedDate());

	

		
		return likeDTO;
	}

	public ResultDTO updateLike(LikeDTO likeDTO, RequestDTO requestDTO) {
		
		Like like = likeDao.getById(likeDTO.getLikeId());

		like.setLikeId(ControllerUtils.setValue(like.getLikeId(), likeDTO.getLikeId()));

		like.setLikedDate(ControllerUtils.setValue(like.getLikedDate(), likeDTO.getLikedDate()));



        like = likeDao.save(like);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public LikeDTO getLikeDTOById(Integer likeId) {
	
		Like like = likeDao.getById(likeId);
			
		
		LikeConvertCriteriaDTO convertCriteria = new LikeConvertCriteriaDTO();
		return(this.convertLikeToLikeDTO(like,convertCriteria));
	}







}
