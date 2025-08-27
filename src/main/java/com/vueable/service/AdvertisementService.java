package com.vueable.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.vueable.domain.Advertisement;
import com.vueable.dto.AdvertisementDTO;
import com.vueable.dto.AdvertisementSearchDTO;
import com.vueable.dto.AdvertisementPageDTO;
import com.vueable.dto.AdvertisementConvertCriteriaDTO;
import com.vueable.service.GenericService;
import com.vueable.dto.common.RequestDTO;
import com.vueable.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvertisementService extends GenericService<Advertisement, Integer> {

	List<Advertisement> findAll();

	ResultDTO addAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO);

	ResultDTO updateAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO);

    Page<Advertisement> getAllAdvertisements(Pageable pageable);

    Page<Advertisement> getAllAdvertisements(Specification<Advertisement> spec, Pageable pageable);

	ResponseEntity<AdvertisementPageDTO> getAdvertisements(AdvertisementSearchDTO advertisementSearchDTO);
	
	List<AdvertisementDTO> convertAdvertisementsToAdvertisementDTOs(List<Advertisement> advertisements, AdvertisementConvertCriteriaDTO convertCriteria);

	AdvertisementDTO getAdvertisementDTOById(Integer advertisementId);







}





