/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.verify.svcclient;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResponse;

/**
 * @author HP
 */
public interface ICardVerifyServiceClient {

	/**
	 * 
	 */
	CardVerifyResponse verifyCard(CardVerifyRequest verifyRequest);

}
