package com.AccessControlApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="access_badges")
@Getter @Setter @NoArgsConstructor
public class AccessBadge {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="access_badge_id")
	private Integer accessBadgeId;
    
  	@Column(name="badge_number")
	private String badgeNumber;
    
  	@Column(name="holder_name")
	private String holderName;
    
  	@Column(name="status")
	private String status;
    
  	@Column(name="expiration_date")
	private Date expirationDate;
    

}
