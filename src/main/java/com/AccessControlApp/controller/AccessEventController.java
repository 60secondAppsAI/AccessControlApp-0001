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

import com.AccessControlApp.domain.AccessEvent;
import com.AccessControlApp.dto.AccessEventDTO;
import com.AccessControlApp.dto.AccessEventSearchDTO;
import com.AccessControlApp.dto.AccessEventPageDTO;
import com.AccessControlApp.service.AccessEventService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessEvent")
@RestController
public class AccessEventController {

	private final static Logger logger = LoggerFactory.getLogger(AccessEventController.class);

	@Autowired
	AccessEventService accessEventService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AccessEvent> getAll() {

		List<AccessEvent> accessEvents = accessEventService.findAll();
		
		return accessEvents;	
	}

	@GetMapping(value = "/{accessEventId}")
	@ResponseBody
	public AccessEventDTO getAccessEvent(@PathVariable Integer accessEventId) {
		
		return (accessEventService.getAccessEventDTOById(accessEventId));
	}

 	@RequestMapping(value = "/addAccessEvent", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessEvent(@RequestBody AccessEventDTO accessEventDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessEventService.addAccessEvent(accessEventDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessEvents")
	public ResponseEntity<AccessEventPageDTO> getAccessEvents(AccessEventSearchDTO accessEventSearchDTO) {
 
		return accessEventService.getAccessEvents(accessEventSearchDTO);
	}	

	@RequestMapping(value = "/updateAccessEvent", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessEvent(@RequestBody AccessEventDTO accessEventDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessEventService.updateAccessEvent(accessEventDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
