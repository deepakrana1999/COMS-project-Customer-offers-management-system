/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;



/**
 * @author HP
 */
@Data
@JsonPropertyOrder({"statusBlock","offers"})
@JsonInclude(value = Include.NON_NULL)
public class OffersResponse implements Serializable{

	private static final long serialVersionUID = 1L;
	private List<OfferDetails> offers;
	private StatusBlock statusBlock;
}
