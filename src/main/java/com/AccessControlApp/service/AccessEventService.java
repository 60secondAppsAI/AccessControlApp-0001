package com.AccessControlApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.AccessControlApp.domain.AccessEvent;
import com.AccessControlApp.dto.AccessEventDTO;
import com.AccessControlApp.dto.AccessEventSearchDTO;
import com.AccessControlApp.dto.AccessEventPageDTO;
import com.AccessControlApp.dto.AccessEventConvertCriteriaDTO;
import com.AccessControlApp.service.GenericService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessEventService extends GenericService<AccessEvent, Integer> {

	List<AccessEvent> findAll();

	ResultDTO addAccessEvent(AccessEventDTO accessEventDTO, RequestDTO requestDTO);

	ResultDTO updateAccessEvent(AccessEventDTO accessEventDTO, RequestDTO requestDTO);

    Page<AccessEvent> getAllAccessEvents(Pageable pageable);

    Page<AccessEvent> getAllAccessEvents(Specification<AccessEvent> spec, Pageable pageable);

	ResponseEntity<AccessEventPageDTO> getAccessEvents(AccessEventSearchDTO accessEventSearchDTO);
	
	List<AccessEventDTO> convertAccessEventsToAccessEventDTOs(List<AccessEvent> accessEvents, AccessEventConvertCriteriaDTO convertCriteria);

	AccessEventDTO getAccessEventDTOById(Integer accessEventId);



	
}
