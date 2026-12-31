package com.AccessControlApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.AccessControlApp.domain.AccessBadge;
import com.AccessControlApp.dto.AccessBadgeDTO;
import com.AccessControlApp.dto.AccessBadgeSearchDTO;
import com.AccessControlApp.dto.AccessBadgePageDTO;
import com.AccessControlApp.dto.AccessBadgeConvertCriteriaDTO;
import com.AccessControlApp.service.GenericService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessBadgeService extends GenericService<AccessBadge, Integer> {

	List<AccessBadge> findAll();

	ResultDTO addAccessBadge(AccessBadgeDTO accessBadgeDTO, RequestDTO requestDTO);

	ResultDTO updateAccessBadge(AccessBadgeDTO accessBadgeDTO, RequestDTO requestDTO);

    Page<AccessBadge> getAllAccessBadges(Pageable pageable);

    Page<AccessBadge> getAllAccessBadges(Specification<AccessBadge> spec, Pageable pageable);

	ResponseEntity<AccessBadgePageDTO> getAccessBadges(AccessBadgeSearchDTO accessBadgeSearchDTO);
	
	List<AccessBadgeDTO> convertAccessBadgesToAccessBadgeDTOs(List<AccessBadge> accessBadges, AccessBadgeConvertCriteriaDTO convertCriteria);

	AccessBadgeDTO getAccessBadgeDTOById(Integer accessBadgeId);



	
}
