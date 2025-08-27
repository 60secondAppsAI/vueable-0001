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
import com.vueable.dao.VideoDAO;
import com.vueable.domain.Video;
import com.vueable.dto.VideoDTO;
import com.vueable.dto.VideoSearchDTO;
import com.vueable.dto.VideoPageDTO;
import com.vueable.dto.VideoConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.VideoService;
import com.vueable.util.ControllerUtils;





@Service
public class VideoServiceImpl extends GenericServiceImpl<Video, Integer> implements VideoService {

    private final static Logger logger = LoggerFactory.getLogger(VideoServiceImpl.class);

	@Autowired
	VideoDAO videoDao;

	


	@Override
	public GenericDAO<Video, Integer> getDAO() {
		return (GenericDAO<Video, Integer>) videoDao;
	}
	
	public List<Video> findAll () {
		List<Video> videos = videoDao.findAll();
		
		return videos;	
		
	}

	public ResultDTO addVideo(VideoDTO videoDTO, RequestDTO requestDTO) {

		Video video = new Video();

		video.setVideoId(videoDTO.getVideoId());


		video.setUrl(videoDTO.getUrl());


		video.setDescription(videoDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		video = videoDao.save(video);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Video> getAllVideos(Pageable pageable) {
		return videoDao.findAll(pageable);
	}

	public Page<Video> getAllVideos(Specification<Video> spec, Pageable pageable) {
		return videoDao.findAll(spec, pageable);
	}

	public ResponseEntity<VideoPageDTO> getVideos(VideoSearchDTO videoSearchDTO) {
	
			Integer videoId = videoSearchDTO.getVideoId(); 
 			String url = videoSearchDTO.getUrl(); 
 			String description = videoSearchDTO.getDescription(); 
 			String sortBy = videoSearchDTO.getSortBy();
			String sortOrder = videoSearchDTO.getSortOrder();
			String searchQuery = videoSearchDTO.getSearchQuery();
			Integer page = videoSearchDTO.getPage();
			Integer size = videoSearchDTO.getSize();

	        Specification<Video> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, videoId, "videoId"); 
			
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

		Page<Video> videos = this.getAllVideos(spec, pageable);
		
		//System.out.println(String.valueOf(videos.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(videos.getTotalPages()));
		
		List<Video> videosList = videos.getContent();
		
		VideoConvertCriteriaDTO convertCriteria = new VideoConvertCriteriaDTO();
		List<VideoDTO> videoDTOs = this.convertVideosToVideoDTOs(videosList,convertCriteria);
		
		VideoPageDTO videoPageDTO = new VideoPageDTO();
		videoPageDTO.setVideos(videoDTOs);
		videoPageDTO.setTotalElements(videos.getTotalElements());
		return ResponseEntity.ok(videoPageDTO);
	}

	public List<VideoDTO> convertVideosToVideoDTOs(List<Video> videos, VideoConvertCriteriaDTO convertCriteria) {
		
		List<VideoDTO> videoDTOs = new ArrayList<VideoDTO>();
		
		for (Video video : videos) {
			videoDTOs.add(convertVideoToVideoDTO(video,convertCriteria));
		}
		
		return videoDTOs;

	}
	
	public VideoDTO convertVideoToVideoDTO(Video video, VideoConvertCriteriaDTO convertCriteria) {
		
		VideoDTO videoDTO = new VideoDTO();
		
		videoDTO.setVideoId(video.getVideoId());

	
		videoDTO.setUrl(video.getUrl());

	
		videoDTO.setDescription(video.getDescription());

	

		
		return videoDTO;
	}

	public ResultDTO updateVideo(VideoDTO videoDTO, RequestDTO requestDTO) {
		
		Video video = videoDao.getById(videoDTO.getVideoId());

		video.setVideoId(ControllerUtils.setValue(video.getVideoId(), videoDTO.getVideoId()));

		video.setUrl(ControllerUtils.setValue(video.getUrl(), videoDTO.getUrl()));

		video.setDescription(ControllerUtils.setValue(video.getDescription(), videoDTO.getDescription()));



        video = videoDao.save(video);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public VideoDTO getVideoDTOById(Integer videoId) {
	
		Video video = videoDao.getById(videoId);
			
		
		VideoConvertCriteriaDTO convertCriteria = new VideoConvertCriteriaDTO();
		return(this.convertVideoToVideoDTO(video,convertCriteria));
	}







}
