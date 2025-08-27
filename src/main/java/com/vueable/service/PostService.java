package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Post;
import com.vueable.dto.PostDTO;
import com.vueable.dto.PostSearchDTO;
import com.vueable.dto.PostPageDTO;
import com.vueable.dto.PostConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PostService extends GenericService<Post, Integer> {

	List<Post> findAll();

	ResultDTO addPost(PostDTO postDTO, RequestDTO requestDTO);

	ResultDTO updatePost(PostDTO postDTO, RequestDTO requestDTO);

    Page<Post> getAllPosts(Pageable pageable);

    Page<Post> getAllPosts(Specification<Post> spec, Pageable pageable);

	ResponseEntity<PostPageDTO> getPosts(PostSearchDTO postSearchDTO);
	
	List<PostDTO> convertPostsToPostDTOs(List<Post> posts, PostConvertCriteriaDTO convertCriteria);

	PostDTO getPostDTOById(Integer postId);







}





