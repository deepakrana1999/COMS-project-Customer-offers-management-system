/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;

/**
 * @author HP
 */
@Data
@JsonInclude(value =Include.NON_NULL )
public class OfferDetails implements Serializable{

	private static final long serialVersionUID = 1L;
	private String offerId;
	private String name;
	private String imageUrl;
	private String desc;
	private String data;
	private String status;
}
