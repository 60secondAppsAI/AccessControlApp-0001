package com.AccessControlApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAccessEventDTO {

	private Integer ownerId;

	private Integer accessEventId;

	private Integer accessEventStatus;
	
	private Integer nextOrPrevious;
}

