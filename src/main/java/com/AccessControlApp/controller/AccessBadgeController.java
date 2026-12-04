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

import com.AccessControlApp.domain.AccessBadge;
import com.AccessControlApp.dto.AccessBadgeDTO;
import com.AccessControlApp.dto.AccessBadgeSearchDTO;
import com.AccessControlApp.dto.AccessBadgePageDTO;
import com.AccessControlApp.service.AccessBadgeService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessBadge")
@RestController
public class AccessBadgeController {

	private final static Logger logger = LoggerFactory.getLogger(AccessBadgeController.class);

	@Autowired
	AccessBadgeService accessBadgeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AccessBadge> getAll() {

		List<AccessBadge> accessBadges = accessBadgeService.findAll();
		
		return accessBadges;	
	}

	@GetMapping(value = "/{accessBadgeId}")
	@ResponseBody
	public AccessBadgeDTO getAccessBadge(@PathVariable Integer accessBadgeId) {
		
		return (accessBadgeService.getAccessBadgeDTOById(accessBadgeId));
	}

 	@RequestMapping(value = "/addAccessBadge", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessBadge(@RequestBody AccessBadgeDTO accessBadgeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessBadgeService.addAccessBadge(accessBadgeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessBadges")
	public ResponseEntity<AccessBadgePageDTO> getAccessBadges(AccessBadgeSearchDTO accessBadgeSearchDTO) {
 
		return accessBadgeService.getAccessBadges(accessBadgeSearchDTO);
	}	

	@RequestMapping(value = "/updateAccessBadge", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessBadge(@RequestBody AccessBadgeDTO accessBadgeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessBadgeService.updateAccessBadge(accessBadgeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
