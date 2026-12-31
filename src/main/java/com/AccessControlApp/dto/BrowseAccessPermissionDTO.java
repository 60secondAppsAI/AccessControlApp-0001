package com.AccessControlApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAccessPermissionDTO {

	private Integer ownerId;

	private Integer accessPermissionId;

	private Integer accessPermissionStatus;
	
	private Integer nextOrPrevious;
}

