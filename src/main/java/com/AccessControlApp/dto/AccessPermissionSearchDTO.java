package com.AccessControlApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccessPermissionSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer accessPermissionId;
	
	private Integer accessBadgeId;
	
	private Integer accessZoneId;
	
	private Date validFrom;
	
	private Date validUntil;
	
}
