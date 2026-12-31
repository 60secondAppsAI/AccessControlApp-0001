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
import com.AccessControlApp.dao.AccessBadgeDAO;
import com.AccessControlApp.domain.AccessBadge;
import com.AccessControlApp.dto.AccessBadgeDTO;
import com.AccessControlApp.dto.AccessBadgeSearchDTO;
import com.AccessControlApp.dto.AccessBadgePageDTO;
import com.AccessControlApp.dto.AccessBadgeConvertCriteriaDTO;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import com.AccessControlApp.service.AccessBadgeService;
import com.AccessControlApp.util.ControllerUtils;


@Service
public class AccessBadgeServiceImpl extends GenericServiceImpl<AccessBadge, Integer> implements AccessBadgeService {

    private final static Logger logger = LoggerFactory.getLogger(AccessBadgeServiceImpl.class);

	@Autowired
	AccessBadgeDAO accessBadgeDao;

	

	@Override
	public GenericDAO<AccessBadge, Integer> getDAO() {
		return (GenericDAO<AccessBadge, Integer>) accessBadgeDao;
	}
	
	public List<AccessBadge> findAll () {
		List<AccessBadge> accessBadges = accessBadgeDao.findAll();
		
		return accessBadges;	
		
	}

	public ResultDTO addAccessBadge(AccessBadgeDTO accessBadgeDTO, RequestDTO requestDTO) {

		AccessBadge accessBadge = new AccessBadge();

		accessBadge.setAccessBadgeId(accessBadgeDTO.getAccessBadgeId());

		accessBadge.setBadgeNumber(accessBadgeDTO.getBadgeNumber());

		accessBadge.setHolderName(accessBadgeDTO.getHolderName());

		accessBadge.setStatus(accessBadgeDTO.getStatus());

		accessBadge.setExpirationDate(accessBadgeDTO.getExpirationDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		accessBadge = accessBadgeDao.save(accessBadge);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AccessBadge> getAllAccessBadges(Pageable pageable) {
		return accessBadgeDao.findAll(pageable);
	}

	public Page<AccessBadge> getAllAccessBadges(Specification<AccessBadge> spec, Pageable pageable) {
		return accessBadgeDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessBadgePageDTO> getAccessBadges(AccessBadgeSearchDTO accessBadgeSearchDTO) {
	
			Integer accessBadgeId = accessBadgeSearchDTO.getAccessBadgeId(); 
 			String badgeNumber = accessBadgeSearchDTO.getBadgeNumber(); 
 			String holderName = accessBadgeSearchDTO.getHolderName(); 
 			String status = accessBadgeSearchDTO.getStatus(); 
 			Date expirationDate = accessBadgeSearchDTO.getExpirationDate();
 			String sortBy = accessBadgeSearchDTO.getSortBy();
			String sortOrder = accessBadgeSearchDTO.getSortOrder();
			String searchQuery = accessBadgeSearchDTO.getSearchQuery();
			Integer page = accessBadgeSearchDTO.getPage();
			Integer size = accessBadgeSearchDTO.getSize();

	        Specification<AccessBadge> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessBadgeId, "accessBadgeId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, badgeNumber, "badgeNumber"); 
			
			spec = ControllerUtils.andIfNecessary(spec, holderName, "holderName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			
			spec = ControllerUtils.andIfNecessary(spec, expirationDate, "expirationDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("badgeNumber")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("holderName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AccessBadge> accessBadges = this.getAllAccessBadges(spec, pageable);
		
		//System.out.println(String.valueOf(accessBadges.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessBadges.getTotalPages()));
		
		List<AccessBadge> accessBadgesList = accessBadges.getContent();
		
		AccessBadgeConvertCriteriaDTO convertCriteria = new AccessBadgeConvertCriteriaDTO();
		List<AccessBadgeDTO> accessBadgeDTOs = this.convertAccessBadgesToAccessBadgeDTOs(accessBadgesList,convertCriteria);
		
		AccessBadgePageDTO accessBadgePageDTO = new AccessBadgePageDTO();
		accessBadgePageDTO.setAccessBadges(accessBadgeDTOs);
		accessBadgePageDTO.setTotalElements(accessBadges.getTotalElements());
		return ResponseEntity.ok(accessBadgePageDTO);
	}

	public List<AccessBadgeDTO> convertAccessBadgesToAccessBadgeDTOs(List<AccessBadge> accessBadges, AccessBadgeConvertCriteriaDTO convertCriteria) {
		
		List<AccessBadgeDTO> accessBadgeDTOs = new ArrayList<AccessBadgeDTO>();
		
		for (AccessBadge accessBadge : accessBadges) {
			accessBadgeDTOs.add(convertAccessBadgeToAccessBadgeDTO(accessBadge,convertCriteria));
		}
		
		return accessBadgeDTOs;

	}
	
	public AccessBadgeDTO convertAccessBadgeToAccessBadgeDTO(AccessBadge accessBadge, AccessBadgeConvertCriteriaDTO convertCriteria) {
		
		AccessBadgeDTO accessBadgeDTO = new AccessBadgeDTO();

		accessBadgeDTO.setAccessBadgeId(accessBadge.getAccessBadgeId());

		accessBadgeDTO.setBadgeNumber(accessBadge.getBadgeNumber());

		accessBadgeDTO.setHolderName(accessBadge.getHolderName());

		accessBadgeDTO.setStatus(accessBadge.getStatus());

		accessBadgeDTO.setExpirationDate(accessBadge.getExpirationDate());
		
		return accessBadgeDTO;
	}

	public ResultDTO updateAccessBadge(AccessBadgeDTO accessBadgeDTO, RequestDTO requestDTO) {
		
		AccessBadge accessBadge = accessBadgeDao.getById(accessBadgeDTO.getAccessBadgeId());
		
		accessBadge.setAccessBadgeId(ControllerUtils.setValue(accessBadge.getAccessBadgeId(), accessBadgeDTO.getAccessBadgeId()));
		
		accessBadge.setBadgeNumber(ControllerUtils.setValue(accessBadge.getBadgeNumber(), accessBadgeDTO.getBadgeNumber()));
		
		accessBadge.setHolderName(ControllerUtils.setValue(accessBadge.getHolderName(), accessBadgeDTO.getHolderName()));
		
		accessBadge.setStatus(ControllerUtils.setValue(accessBadge.getStatus(), accessBadgeDTO.getStatus()));
		
		accessBadge.setExpirationDate(ControllerUtils.setValue(accessBadge.getExpirationDate(), accessBadgeDTO.getExpirationDate()));

        accessBadge = accessBadgeDao.save(accessBadge);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessBadgeDTO getAccessBadgeDTOById(Integer accessBadgeId) {
	
		AccessBadge accessBadge = accessBadgeDao.getById(accessBadgeId);
		
		AccessBadgeConvertCriteriaDTO convertCriteria = new AccessBadgeConvertCriteriaDTO();
		return(this.convertAccessBadgeToAccessBadgeDTO(accessBadge,convertCriteria));
	}

}
