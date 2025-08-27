package com.vueable.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ReportDTO {

	private Integer reportId;

	private Integer reportedContentId;

	private String reportType;

	private Date reportDate;






}
