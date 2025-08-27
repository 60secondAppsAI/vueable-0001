package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Video;
import com.vueable.dto.VideoDTO;
import com.vueable.dto.VideoSearchDTO;
import com.vueable.dto.VideoPageDTO;
import com.vueable.dto.VideoConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface VideoService extends GenericService<Video, Integer> {

	List<Video> findAll();

	ResultDTO addVideo(VideoDTO videoDTO, RequestDTO requestDTO);

	ResultDTO updateVideo(VideoDTO videoDTO, RequestDTO requestDTO);

    Page<Video> getAllVideos(Pageable pageable);

    Page<Video> getAllVideos(Specification<Video> spec, Pageable pageable);

	ResponseEntity<VideoPageDTO> getVideos(VideoSearchDTO videoSearchDTO);
	
	List<VideoDTO> convertVideosToVideoDTOs(List<Video> videos, VideoConvertCriteriaDTO convertCriteria);

	VideoDTO getVideoDTOById(Integer videoId);







}





