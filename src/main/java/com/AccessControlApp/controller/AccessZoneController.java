package com.AccessControlApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.AccessControlApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.AccessControlApp.domain.AccessZone;
import com.AccessControlApp.dto.AccessZoneDTO;
import com.AccessControlApp.dto.AccessZoneSearchDTO;
import com.AccessControlApp.dto.AccessZonePageDTO;
import com.AccessControlApp.service.AccessZoneService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessZone")
@RestController
public class AccessZoneController {

	private final static Logger logger = LoggerFactory.getLogger(AccessZoneController.class);

	@Autowired
	AccessZoneService accessZoneService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AccessZone> getAll() {

		List<AccessZone> accessZones = accessZoneService.findAll();
		
		return accessZones;	
	}

	@GetMapping(value = "/{accessZoneId}")
	@ResponseBody
	public AccessZoneDTO getAccessZone(@PathVariable Integer accessZoneId) {
		
		return (accessZoneService.getAccessZoneDTOById(accessZoneId));
	}

 	@RequestMapping(value = "/addAccessZone", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessZone(@RequestBody AccessZoneDTO accessZoneDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessZoneService.addAccessZone(accessZoneDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessZones")
	public ResponseEntity<AccessZonePageDTO> getAccessZones(AccessZoneSearchDTO accessZoneSearchDTO) {
 
		return accessZoneService.getAccessZones(accessZoneSearchDTO);
	}	

	@RequestMapping(value = "/updateAccessZone", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessZone(@RequestBody AccessZoneDTO accessZoneDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessZoneService.updateAccessZone(accessZoneDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
