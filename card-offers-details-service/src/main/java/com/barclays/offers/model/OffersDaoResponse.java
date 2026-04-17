/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import java.util.List;

import lombok.Data;

/**
 * @author HP
 */

@Data
public class OffersDaoResponse {

	private String respCode;
	private String resMsg;
	
	private List<OfferDetailsDao> offerDaoList;
}
