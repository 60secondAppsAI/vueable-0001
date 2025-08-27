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
import com.vueable.dao.PostDAO;
import com.vueable.domain.Post;
import com.vueable.dto.PostDTO;
import com.vueable.dto.PostSearchDTO;
import com.vueable.dto.PostPageDTO;
import com.vueable.dto.PostConvertCriteriaDTO;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import com.vueable.service.PostService;
import com.vueable.util.ControllerUtils;





@Service
public class PostServiceImpl extends GenericServiceImpl<Post, Integer> implements PostService {

    private final static Logger logger = LoggerFactory.getLogger(PostServiceImpl.class);

	@Autowired
	PostDAO postDao;

	


	@Override
	public GenericDAO<Post, Integer> getDAO() {
		return (GenericDAO<Post, Integer>) postDao;
	}
	
	public List<Post> findAll () {
		List<Post> posts = postDao.findAll();
		
		return posts;	
		
	}

	public ResultDTO addPost(PostDTO postDTO, RequestDTO requestDTO) {

		Post post = new Post();

		post.setPostId(postDTO.getPostId());


		post.setContent(postDTO.getContent());


		post.setCreatedDate(postDTO.getCreatedDate());


		post.setLikes(postDTO.getLikes());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		post = postDao.save(post);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Post> getAllPosts(Pageable pageable) {
		return postDao.findAll(pageable);
	}

	public Page<Post> getAllPosts(Specification<Post> spec, Pageable pageable) {
		return postDao.findAll(spec, pageable);
	}

	public ResponseEntity<PostPageDTO> getPosts(PostSearchDTO postSearchDTO) {
	
			Integer postId = postSearchDTO.getPostId(); 
 			String content = postSearchDTO.getContent(); 
    			String sortBy = postSearchDTO.getSortBy();
			String sortOrder = postSearchDTO.getSortOrder();
			String searchQuery = postSearchDTO.getSearchQuery();
			Integer page = postSearchDTO.getPage();
			Integer size = postSearchDTO.getSize();

	        Specification<Post> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, postId, "postId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Post> posts = this.getAllPosts(spec, pageable);
		
		//System.out.println(String.valueOf(posts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(posts.getTotalPages()));
		
		List<Post> postsList = posts.getContent();
		
		PostConvertCriteriaDTO convertCriteria = new PostConvertCriteriaDTO();
		List<PostDTO> postDTOs = this.convertPostsToPostDTOs(postsList,convertCriteria);
		
		PostPageDTO postPageDTO = new PostPageDTO();
		postPageDTO.setPosts(postDTOs);
		postPageDTO.setTotalElements(posts.getTotalElements());
		return ResponseEntity.ok(postPageDTO);
	}

	public List<PostDTO> convertPostsToPostDTOs(List<Post> posts, PostConvertCriteriaDTO convertCriteria) {
		
		List<PostDTO> postDTOs = new ArrayList<PostDTO>();
		
		for (Post post : posts) {
			postDTOs.add(convertPostToPostDTO(post,convertCriteria));
		}
		
		return postDTOs;

	}
	
	public PostDTO convertPostToPostDTO(Post post, PostConvertCriteriaDTO convertCriteria) {
		
		PostDTO postDTO = new PostDTO();
		
		postDTO.setPostId(post.getPostId());

	
		postDTO.setContent(post.getContent());

	
		postDTO.setCreatedDate(post.getCreatedDate());

	
		postDTO.setLikes(post.getLikes());

	

		
		return postDTO;
	}

	public ResultDTO updatePost(PostDTO postDTO, RequestDTO requestDTO) {
		
		Post post = postDao.getById(postDTO.getPostId());

		post.setPostId(ControllerUtils.setValue(post.getPostId(), postDTO.getPostId()));

		post.setContent(ControllerUtils.setValue(post.getContent(), postDTO.getContent()));

		post.setCreatedDate(ControllerUtils.setValue(post.getCreatedDate(), postDTO.getCreatedDate()));

		post.setLikes(ControllerUtils.setValue(post.getLikes(), postDTO.getLikes()));



        post = postDao.save(post);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PostDTO getPostDTOById(Integer postId) {
	
		Post post = postDao.getById(postId);
			
		
		PostConvertCriteriaDTO convertCriteria = new PostConvertCriteriaDTO();
		return(this.convertPostToPostDTO(post,convertCriteria));
	}







}
