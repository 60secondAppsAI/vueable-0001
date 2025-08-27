package com.vueable.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class AdvertisementDTO {

	private Integer advertisementId;

	private String companyName;

	private double price;

	private String content;

	private Date displayDate;






}
