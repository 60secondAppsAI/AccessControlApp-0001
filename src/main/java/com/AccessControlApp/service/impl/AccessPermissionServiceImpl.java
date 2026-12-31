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
import com.AccessControlApp.dao.AccessPermissionDAO;
import com.AccessControlApp.domain.AccessPermission;
import com.AccessControlApp.dto.AccessPermissionDTO;
import com.AccessControlApp.dto.AccessPermissionSearchDTO;
import com.AccessControlApp.dto.AccessPermissionPageDTO;
import com.AccessControlApp.dto.AccessPermissionConvertCriteriaDTO;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import com.AccessControlApp.service.AccessPermissionService;
import com.AccessControlApp.util.ControllerUtils;


@Service
public class AccessPermissionServiceImpl extends GenericServiceImpl<AccessPermission, Integer> implements AccessPermissionService {

    private final static Logger logger = LoggerFactory.getLogger(AccessPermissionServiceImpl.class);

	@Autowired
	AccessPermissionDAO accessPermissionDao;

	

	@Override
	public GenericDAO<AccessPermission, Integer> getDAO() {
		return (GenericDAO<AccessPermission, Integer>) accessPermissionDao;
	}
	
	public List<AccessPermission> findAll () {
		List<AccessPermission> accessPermissions = accessPermissionDao.findAll();
		
		return accessPermissions;	
		
	}

	public ResultDTO addAccessPermission(AccessPermissionDTO accessPermissionDTO, RequestDTO requestDTO) {

		AccessPermission accessPermission = new AccessPermission();

		accessPermission.setAccessPermissionId(accessPermissionDTO.getAccessPermissionId());

		accessPermission.setAccessBadgeId(accessPermissionDTO.getAccessBadgeId());

		accessPermission.setAccessZoneId(accessPermissionDTO.getAccessZoneId());

		accessPermission.setValidFrom(accessPermissionDTO.getValidFrom());

		accessPermission.setValidUntil(accessPermissionDTO.getValidUntil());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		accessPermission = accessPermissionDao.save(accessPermission);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AccessPermission> getAllAccessPermissions(Pageable pageable) {
		return accessPermissionDao.findAll(pageable);
	}

	public Page<AccessPermission> getAllAccessPermissions(Specification<AccessPermission> spec, Pageable pageable) {
		return accessPermissionDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessPermissionPageDTO> getAccessPermissions(AccessPermissionSearchDTO accessPermissionSearchDTO) {
	
			Integer accessPermissionId = accessPermissionSearchDTO.getAccessPermissionId(); 
 			Integer accessBadgeId = accessPermissionSearchDTO.getAccessBadgeId(); 
 			Integer accessZoneId = accessPermissionSearchDTO.getAccessZoneId(); 
 			Date validFrom = accessPermissionSearchDTO.getValidFrom();
 			Date validUntil = accessPermissionSearchDTO.getValidUntil();
 			String sortBy = accessPermissionSearchDTO.getSortBy();
			String sortOrder = accessPermissionSearchDTO.getSortOrder();
			String searchQuery = accessPermissionSearchDTO.getSearchQuery();
			Integer page = accessPermissionSearchDTO.getPage();
			Integer size = accessPermissionSearchDTO.getSize();

	        Specification<AccessPermission> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessPermissionId, "accessPermissionId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, accessBadgeId, "accessBadgeId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, accessZoneId, "accessZoneId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, validFrom, "validFrom");
			
			spec = ControllerUtils.andIfNecessary(spec, validUntil, "validUntil");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<AccessPermission> accessPermissions = this.getAllAccessPermissions(spec, pageable);
		
		//System.out.println(String.valueOf(accessPermissions.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessPermissions.getTotalPages()));
		
		List<AccessPermission> accessPermissionsList = accessPermissions.getContent();
		
		AccessPermissionConvertCriteriaDTO convertCriteria = new AccessPermissionConvertCriteriaDTO();
		List<AccessPermissionDTO> accessPermissionDTOs = this.convertAccessPermissionsToAccessPermissionDTOs(accessPermissionsList,convertCriteria);
		
		AccessPermissionPageDTO accessPermissionPageDTO = new AccessPermissionPageDTO();
		accessPermissionPageDTO.setAccessPermissions(accessPermissionDTOs);
		accessPermissionPageDTO.setTotalElements(accessPermissions.getTotalElements());
		return ResponseEntity.ok(accessPermissionPageDTO);
	}

	public List<AccessPermissionDTO> convertAccessPermissionsToAccessPermissionDTOs(List<AccessPermission> accessPermissions, AccessPermissionConvertCriteriaDTO convertCriteria) {
		
		List<AccessPermissionDTO> accessPermissionDTOs = new ArrayList<AccessPermissionDTO>();
		
		for (AccessPermission accessPermission : accessPermissions) {
			accessPermissionDTOs.add(convertAccessPermissionToAccessPermissionDTO(accessPermission,convertCriteria));
		}
		
		return accessPermissionDTOs;

	}
	
	public AccessPermissionDTO convertAccessPermissionToAccessPermissionDTO(AccessPermission accessPermission, AccessPermissionConvertCriteriaDTO convertCriteria) {
		
		AccessPermissionDTO accessPermissionDTO = new AccessPermissionDTO();

		accessPermissionDTO.setAccessPermissionId(accessPermission.getAccessPermissionId());

		accessPermissionDTO.setAccessBadgeId(accessPermission.getAccessBadgeId());

		accessPermissionDTO.setAccessZoneId(accessPermission.getAccessZoneId());

		accessPermissionDTO.setValidFrom(accessPermission.getValidFrom());

		accessPermissionDTO.setValidUntil(accessPermission.getValidUntil());
		
		return accessPermissionDTO;
	}

	public ResultDTO updateAccessPermission(AccessPermissionDTO accessPermissionDTO, RequestDTO requestDTO) {
		
		AccessPermission accessPermission = accessPermissionDao.getById(accessPermissionDTO.getAccessPermissionId());
		
		accessPermission.setAccessPermissionId(ControllerUtils.setValue(accessPermission.getAccessPermissionId(), accessPermissionDTO.getAccessPermissionId()));
		
		accessPermission.setAccessBadgeId(ControllerUtils.setValue(accessPermission.getAccessBadgeId(), accessPermissionDTO.getAccessBadgeId()));
		
		accessPermission.setAccessZoneId(ControllerUtils.setValue(accessPermission.getAccessZoneId(), accessPermissionDTO.getAccessZoneId()));
		
		accessPermission.setValidFrom(ControllerUtils.setValue(accessPermission.getValidFrom(), accessPermissionDTO.getValidFrom()));
		
		accessPermission.setValidUntil(ControllerUtils.setValue(accessPermission.getValidUntil(), accessPermissionDTO.getValidUntil()));

        accessPermission = accessPermissionDao.save(accessPermission);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessPermissionDTO getAccessPermissionDTOById(Integer accessPermissionId) {
	
		AccessPermission accessPermission = accessPermissionDao.getById(accessPermissionId);
		
		AccessPermissionConvertCriteriaDTO convertCriteria = new AccessPermissionConvertCriteriaDTO();
		return(this.convertAccessPermissionToAccessPermissionDTO(accessPermission,convertCriteria));
	}

}
