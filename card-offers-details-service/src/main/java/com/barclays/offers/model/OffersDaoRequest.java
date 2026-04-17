/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import lombok.Data;

/**
 * @author HP
 */
@Data
public class OffersDaoRequest {

	private String cardNum;
	private String clientId;
	private String channelId;
	private String typeOfOffers;
}
