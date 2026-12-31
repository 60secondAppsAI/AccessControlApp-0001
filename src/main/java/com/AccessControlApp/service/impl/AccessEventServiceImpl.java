package com.AccessControlApp.service.impl;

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
import com.AccessControlApp.dao.GenericDAO;
import com.AccessControlApp.service.GenericService;
import com.AccessControlApp.service.impl.GenericServiceImpl;
import com.AccessControlApp.dao.AccessEventDAO;
import com.AccessControlApp.domain.AccessEvent;
import com.AccessControlApp.dto.AccessEventDTO;
import com.AccessControlApp.dto.AccessEventSearchDTO;
import com.AccessControlApp.dto.AccessEventPageDTO;
import com.AccessControlApp.dto.AccessEventConvertCriteriaDTO;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import com.AccessControlApp.service.AccessEventService;
import com.AccessControlApp.util.ControllerUtils;


@Service
public class AccessEventServiceImpl extends GenericServiceImpl<AccessEvent, Integer> implements AccessEventService {

    private final static Logger logger = LoggerFactory.getLogger(AccessEventServiceImpl.class);

	@Autowired
	AccessEventDAO accessEventDao;

	

	@Override
	public GenericDAO<AccessEvent, Integer> getDAO() {
		return (GenericDAO<AccessEvent, Integer>) accessEventDao;
	}
	
	public List<AccessEvent> findAll () {
		List<AccessEvent> accessEvents = accessEventDao.findAll();
		
		return accessEvents;	
		
	}

	public ResultDTO addAccessEvent(AccessEventDTO accessEventDTO, RequestDTO requestDTO) {

		AccessEvent accessEvent = new AccessEvent();

		accessEvent.setAccessEventId(accessEventDTO.getAccessEventId());

		accessEvent.setAccessBadgeId(accessEventDTO.getAccessBadgeId());

		accessEvent.setAccessZoneId(accessEventDTO.getAccessZoneId());

		accessEvent.setEventType(accessEventDTO.getEventType());

		accessEvent.setOccurredAt(accessEventDTO.getOccurredAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		accessEvent = accessEventDao.save(accessEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AccessEvent> getAllAccessEvents(Pageable pageable) {
		return accessEventDao.findAll(pageable);
	}

	public Page<AccessEvent> getAllAccessEvents(Specification<AccessEvent> spec, Pageable pageable) {
		return accessEventDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessEventPageDTO> getAccessEvents(AccessEventSearchDTO accessEventSearchDTO) {
	
			Integer accessEventId = accessEventSearchDTO.getAccessEventId(); 
 			Integer accessBadgeId = accessEventSearchDTO.getAccessBadgeId(); 
 			Integer accessZoneId = accessEventSearchDTO.getAccessZoneId(); 
 			String eventType = accessEventSearchDTO.getEventType(); 
 			Date occurredAt = accessEventSearchDTO.getOccurredAt();
 			String sortBy = accessEventSearchDTO.getSortBy();
			String sortOrder = accessEventSearchDTO.getSortOrder();
			String searchQuery = accessEventSearchDTO.getSearchQuery();
			Integer page = accessEventSearchDTO.getPage();
			Integer size = accessEventSearchDTO.getSize();

	        Specification<AccessEvent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessEventId, "accessEventId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, accessBadgeId, "accessBadgeId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, accessZoneId, "accessZoneId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, eventType, "eventType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, occurredAt, "occurredAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("eventType")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AccessEvent> accessEvents = this.getAllAccessEvents(spec, pageable);
		
		//System.out.println(String.valueOf(accessEvents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessEvents.getTotalPages()));
		
		List<AccessEvent> accessEventsList = accessEvents.getContent();
		
		AccessEventConvertCriteriaDTO convertCriteria = new AccessEventConvertCriteriaDTO();
		List<AccessEventDTO> accessEventDTOs = this.convertAccessEventsToAccessEventDTOs(accessEventsList,convertCriteria);
		
		AccessEventPageDTO accessEventPageDTO = new AccessEventPageDTO();
		accessEventPageDTO.setAccessEvents(accessEventDTOs);
		accessEventPageDTO.setTotalElements(accessEvents.getTotalElements());
		return ResponseEntity.ok(accessEventPageDTO);
	}

	public List<AccessEventDTO> convertAccessEventsToAccessEventDTOs(List<AccessEvent> accessEvents, AccessEventConvertCriteriaDTO convertCriteria) {
		
		List<AccessEventDTO> accessEventDTOs = new ArrayList<AccessEventDTO>();
		
		for (AccessEvent accessEvent : accessEvents) {
			accessEventDTOs.add(convertAccessEventToAccessEventDTO(accessEvent,convertCriteria));
		}
		
		return accessEventDTOs;

	}
	
	public AccessEventDTO convertAccessEventToAccessEventDTO(AccessEvent accessEvent, AccessEventConvertCriteriaDTO convertCriteria) {
		
		AccessEventDTO accessEventDTO = new AccessEventDTO();

		accessEventDTO.setAccessEventId(accessEvent.getAccessEventId());

		accessEventDTO.setAccessBadgeId(accessEvent.getAccessBadgeId());

		accessEventDTO.setAccessZoneId(accessEvent.getAccessZoneId());

		accessEventDTO.setEventType(accessEvent.getEventType());

		accessEventDTO.setOccurredAt(accessEvent.getOccurredAt());
		
		return accessEventDTO;
	}

	public ResultDTO updateAccessEvent(AccessEventDTO accessEventDTO, RequestDTO requestDTO) {
		
		AccessEvent accessEvent = accessEventDao.getById(accessEventDTO.getAccessEventId());
		
		accessEvent.setAccessEventId(ControllerUtils.setValue(accessEvent.getAccessEventId(), accessEventDTO.getAccessEventId()));
		
		accessEvent.setAccessBadgeId(ControllerUtils.setValue(accessEvent.getAccessBadgeId(), accessEventDTO.getAccessBadgeId()));
		
		accessEvent.setAccessZoneId(ControllerUtils.setValue(accessEvent.getAccessZoneId(), accessEventDTO.getAccessZoneId()));
		
		accessEvent.setEventType(ControllerUtils.setValue(accessEvent.getEventType(), accessEventDTO.getEventType()));
		
		accessEvent.setOccurredAt(ControllerUtils.setValue(accessEvent.getOccurredAt(), accessEventDTO.getOccurredAt()));

        accessEvent = accessEventDao.save(accessEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessEventDTO getAccessEventDTOById(Integer accessEventId) {
	
		AccessEvent accessEvent = accessEventDao.getById(accessEventId);
		
		AccessEventConvertCriteriaDTO convertCriteria = new AccessEventConvertCriteriaDTO();
		return(this.convertAccessEventToAccessEventDTO(accessEvent,convertCriteria));
	}

}
