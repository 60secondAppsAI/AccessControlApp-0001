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
import com.AccessControlApp.dao.AccessZoneDAO;
import com.AccessControlApp.domain.AccessZone;
import com.AccessControlApp.dto.AccessZoneDTO;
import com.AccessControlApp.dto.AccessZoneSearchDTO;
import com.AccessControlApp.dto.AccessZonePageDTO;
import com.AccessControlApp.dto.AccessZoneConvertCriteriaDTO;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import com.AccessControlApp.service.AccessZoneService;
import com.AccessControlApp.util.ControllerUtils;


@Service
public class AccessZoneServiceImpl extends GenericServiceImpl<AccessZone, Integer> implements AccessZoneService {

    private final static Logger logger = LoggerFactory.getLogger(AccessZoneServiceImpl.class);

	@Autowired
	AccessZoneDAO accessZoneDao;

	

	@Override
	public GenericDAO<AccessZone, Integer> getDAO() {
		return (GenericDAO<AccessZone, Integer>) accessZoneDao;
	}
	
	public List<AccessZone> findAll () {
		List<AccessZone> accessZones = accessZoneDao.findAll();
		
		return accessZones;	
		
	}

	public ResultDTO addAccessZone(AccessZoneDTO accessZoneDTO, RequestDTO requestDTO) {

		AccessZone accessZone = new AccessZone();

		accessZone.setAccessZoneId(accessZoneDTO.getAccessZoneId());

		accessZone.setName(accessZoneDTO.getName());

		accessZone.setLocationCode(accessZoneDTO.getLocationCode());

		accessZone.setSecurityLevel(accessZoneDTO.getSecurityLevel());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		accessZone = accessZoneDao.save(accessZone);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AccessZone> getAllAccessZones(Pageable pageable) {
		return accessZoneDao.findAll(pageable);
	}

	public Page<AccessZone> getAllAccessZones(Specification<AccessZone> spec, Pageable pageable) {
		return accessZoneDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessZonePageDTO> getAccessZones(AccessZoneSearchDTO accessZoneSearchDTO) {
	
			Integer accessZoneId = accessZoneSearchDTO.getAccessZoneId(); 
 			String name = accessZoneSearchDTO.getName(); 
 			String locationCode = accessZoneSearchDTO.getLocationCode(); 
 			String securityLevel = accessZoneSearchDTO.getSecurityLevel(); 
 			String sortBy = accessZoneSearchDTO.getSortBy();
			String sortOrder = accessZoneSearchDTO.getSortOrder();
			String searchQuery = accessZoneSearchDTO.getSearchQuery();
			Integer page = accessZoneSearchDTO.getPage();
			Integer size = accessZoneSearchDTO.getSize();

	        Specification<AccessZone> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessZoneId, "accessZoneId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, locationCode, "locationCode"); 
			
			spec = ControllerUtils.andIfNecessary(spec, securityLevel, "securityLevel"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("locationCode")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("securityLevel")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AccessZone> accessZones = this.getAllAccessZones(spec, pageable);
		
		//System.out.println(String.valueOf(accessZones.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessZones.getTotalPages()));
		
		List<AccessZone> accessZonesList = accessZones.getContent();
		
		AccessZoneConvertCriteriaDTO convertCriteria = new AccessZoneConvertCriteriaDTO();
		List<AccessZoneDTO> accessZoneDTOs = this.convertAccessZonesToAccessZoneDTOs(accessZonesList,convertCriteria);
		
		AccessZonePageDTO accessZonePageDTO = new AccessZonePageDTO();
		accessZonePageDTO.setAccessZones(accessZoneDTOs);
		accessZonePageDTO.setTotalElements(accessZones.getTotalElements());
		return ResponseEntity.ok(accessZonePageDTO);
	}

	public List<AccessZoneDTO> convertAccessZonesToAccessZoneDTOs(List<AccessZone> accessZones, AccessZoneConvertCriteriaDTO convertCriteria) {
		
		List<AccessZoneDTO> accessZoneDTOs = new ArrayList<AccessZoneDTO>();
		
		for (AccessZone accessZone : accessZones) {
			accessZoneDTOs.add(convertAccessZoneToAccessZoneDTO(accessZone,convertCriteria));
		}
		
		return accessZoneDTOs;

	}
	
	public AccessZoneDTO convertAccessZoneToAccessZoneDTO(AccessZone accessZone, AccessZoneConvertCriteriaDTO convertCriteria) {
		
		AccessZoneDTO accessZoneDTO = new AccessZoneDTO();

		accessZoneDTO.setAccessZoneId(accessZone.getAccessZoneId());

		accessZoneDTO.setName(accessZone.getName());

		accessZoneDTO.setLocationCode(accessZone.getLocationCode());

		accessZoneDTO.setSecurityLevel(accessZone.getSecurityLevel());
		
		return accessZoneDTO;
	}

	public ResultDTO updateAccessZone(AccessZoneDTO accessZoneDTO, RequestDTO requestDTO) {
		
		AccessZone accessZone = accessZoneDao.getById(accessZoneDTO.getAccessZoneId());
		
		accessZone.setAccessZoneId(ControllerUtils.setValue(accessZone.getAccessZoneId(), accessZoneDTO.getAccessZoneId()));
		
		accessZone.setName(ControllerUtils.setValue(accessZone.getName(), accessZoneDTO.getName()));
		
		accessZone.setLocationCode(ControllerUtils.setValue(accessZone.getLocationCode(), accessZoneDTO.getLocationCode()));
		
		accessZone.setSecurityLevel(ControllerUtils.setValue(accessZone.getSecurityLevel(), accessZoneDTO.getSecurityLevel()));

        accessZone = accessZoneDao.save(accessZone);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessZoneDTO getAccessZoneDTOById(Integer accessZoneId) {
	
		AccessZone accessZone = accessZoneDao.getById(accessZoneId);
		
		AccessZoneConvertCriteriaDTO convertCriteria = new AccessZoneConvertCriteriaDTO();
		return(this.convertAccessZoneToAccessZoneDTO(accessZone,convertCriteria));
	}

}
