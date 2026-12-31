package com.AccessControlApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class AccessPermissionDTO {

	private Integer accessPermissionId;

	private Integer accessBadgeId;

	private Integer accessZoneId;

	private Date validFrom;

	private Date validUntil;






}
