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
public class OfferDetailsDao {

	private String OfferId;
	private String name;
	private String imageUrl;
	private String Desc;
	private String stDate;
	private String enDate;
	private String status;
	private String remarks;
	private String cardnum;
	private String offerType;
	
}
