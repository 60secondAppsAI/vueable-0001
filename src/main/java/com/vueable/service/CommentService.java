package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Comment;
import com.vueable.dto.CommentDTO;
import com.vueable.dto.CommentSearchDTO;
import com.vueable.dto.CommentPageDTO;
import com.vueable.dto.CommentConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CommentService extends GenericService<Comment, Integer> {

	List<Comment> findAll();

	ResultDTO addComment(CommentDTO commentDTO, RequestDTO requestDTO);

	ResultDTO updateComment(CommentDTO commentDTO, RequestDTO requestDTO);

    Page<Comment> getAllComments(Pageable pageable);

    Page<Comment> getAllComments(Specification<Comment> spec, Pageable pageable);

	ResponseEntity<CommentPageDTO> getComments(CommentSearchDTO commentSearchDTO);
	
	List<CommentDTO> convertCommentsToCommentDTOs(List<Comment> comments, CommentConvertCriteriaDTO convertCriteria);

	CommentDTO getCommentDTOById(Integer commentId);







}





