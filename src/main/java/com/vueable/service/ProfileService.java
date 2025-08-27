package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Profile;
import com.vueable.dto.ProfileDTO;
import com.vueable.dto.ProfileSearchDTO;
import com.vueable.dto.ProfilePageDTO;
import com.vueable.dto.ProfileConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProfileService extends GenericService<Profile, Integer> {

	List<Profile> findAll();

	ResultDTO addProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

	ResultDTO updateProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

    Page<Profile> getAllProfiles(Pageable pageable);

    Page<Profile> getAllProfiles(Specification<Profile> spec, Pageable pageable);

	ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO);
	
	List<ProfileDTO> convertProfilesToProfileDTOs(List<Profile> profiles, ProfileConvertCriteriaDTO convertCriteria);

	ProfileDTO getProfileDTOById(Integer profileId);







}





