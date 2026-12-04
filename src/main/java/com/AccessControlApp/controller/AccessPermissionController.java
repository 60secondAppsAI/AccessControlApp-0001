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

import com.AccessControlApp.domain.AccessPermission;
import com.AccessControlApp.dto.AccessPermissionDTO;
import com.AccessControlApp.dto.AccessPermissionSearchDTO;
import com.AccessControlApp.dto.AccessPermissionPageDTO;
import com.AccessControlApp.service.AccessPermissionService;
import com.AccessControlApp.dto.common.RequestDTO;
import com.AccessControlApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessPermission")
@RestController
public class AccessPermissionController {

	private final static Logger logger = LoggerFactory.getLogger(AccessPermissionController.class);

	@Autowired
	AccessPermissionService accessPermissionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AccessPermission> getAll() {

		List<AccessPermission> accessPermissions = accessPermissionService.findAll();
		
		return accessPermissions;	
	}

	@GetMapping(value = "/{accessPermissionId}")
	@ResponseBody
	public AccessPermissionDTO getAccessPermission(@PathVariable Integer accessPermissionId) {
		
		return (accessPermissionService.getAccessPermissionDTOById(accessPermissionId));
	}

 	@RequestMapping(value = "/addAccessPermission", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessPermission(@RequestBody AccessPermissionDTO accessPermissionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessPermissionService.addAccessPermission(accessPermissionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessPermissions")
	public ResponseEntity<AccessPermissionPageDTO> getAccessPermissions(AccessPermissionSearchDTO accessPermissionSearchDTO) {
 
		return accessPermissionService.getAccessPermissions(accessPermissionSearchDTO);
	}	

	@RequestMapping(value = "/updateAccessPermission", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessPermission(@RequestBody AccessPermissionDTO accessPermissionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessPermissionService.updateAccessPermission(accessPermissionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
