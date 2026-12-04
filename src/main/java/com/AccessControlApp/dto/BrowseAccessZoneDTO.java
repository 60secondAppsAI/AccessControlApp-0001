package com.AccessControlApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAccessZoneDTO {

	private Integer ownerId;

	private Integer accessZoneId;

	private Integer accessZoneStatus;
	
	private Integer nextOrPrevious;
}

