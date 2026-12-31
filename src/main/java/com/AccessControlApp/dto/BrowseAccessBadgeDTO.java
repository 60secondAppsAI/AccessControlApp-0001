package com.AccessControlApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAccessBadgeDTO {

	private Integer ownerId;

	private Integer accessBadgeId;

	private Integer accessBadgeStatus;
	
	private Integer nextOrPrevious;
}

