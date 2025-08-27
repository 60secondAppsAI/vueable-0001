package com.vueable.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PostDTO {

	private Integer postId;

	private String content;

	private Date createdDate;

	private int likes;






}
