package com.AccessControlApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.AccessControlApp.domain.AccessPermission;
import com.AccessControlApp.dto.AccessPermissionDTO;
import com.AccessControlApp.dto.AccessPermissionSearchDTO;
import com.AccessControlApp.dto.AccessPermissionPageDTO;
import com.AccessControlApp.dto.AccessPermissionConvertCriteriaDTO;
import com.AccessControlApp.service.GenericService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessPermissionService extends GenericService<AccessPermission, Integer> {

	List<AccessPermission> findAll();

	ResultDTO addAccessPermission(AccessPermissionDTO accessPermissionDTO, RequestDTO requestDTO);

	ResultDTO updateAccessPermission(AccessPermissionDTO accessPermissionDTO, RequestDTO requestDTO);

    Page<AccessPermission> getAllAccessPermissions(Pageable pageable);

    Page<AccessPermission> getAllAccessPermissions(Specification<AccessPermission> spec, Pageable pageable);

	ResponseEntity<AccessPermissionPageDTO> getAccessPermissions(AccessPermissionSearchDTO accessPermissionSearchDTO);
	
	List<AccessPermissionDTO> convertAccessPermissionsToAccessPermissionDTOs(List<AccessPermission> accessPermissions, AccessPermissionConvertCriteriaDTO convertCriteria);

	AccessPermissionDTO getAccessPermissionDTOById(Integer accessPermissionId);



	
}
