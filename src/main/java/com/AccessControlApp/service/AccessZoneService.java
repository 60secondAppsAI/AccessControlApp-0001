package com.AccessControlApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.AccessControlApp.domain.AccessZone;
import com.AccessControlApp.dto.AccessZoneDTO;
import com.AccessControlApp.dto.AccessZoneSearchDTO;
import com.AccessControlApp.dto.AccessZonePageDTO;
import com.AccessControlApp.dto.AccessZoneConvertCriteriaDTO;
import com.AccessControlApp.service.GenericService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessZoneService extends GenericService<AccessZone, Integer> {

	List<AccessZone> findAll();

	ResultDTO addAccessZone(AccessZoneDTO accessZoneDTO, RequestDTO requestDTO);

	ResultDTO updateAccessZone(AccessZoneDTO accessZoneDTO, RequestDTO requestDTO);

    Page<AccessZone> getAllAccessZones(Pageable pageable);

    Page<AccessZone> getAllAccessZones(Specification<AccessZone> spec, Pageable pageable);

	ResponseEntity<AccessZonePageDTO> getAccessZones(AccessZoneSearchDTO accessZoneSearchDTO);
	
	List<AccessZoneDTO> convertAccessZonesToAccessZoneDTOs(List<AccessZone> accessZones, AccessZoneConvertCriteriaDTO convertCriteria);

	AccessZoneDTO getAccessZoneDTOById(Integer accessZoneId);



	
}
