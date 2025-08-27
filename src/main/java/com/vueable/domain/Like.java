package com.vueable.domain;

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
@Table(name="likes")
@Getter @Setter @NoArgsConstructor
public class Like {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="like_id")
	private Integer likeId;
    
  	@Column(name="liked_date")
	private Date likedDate;
    
	




}
