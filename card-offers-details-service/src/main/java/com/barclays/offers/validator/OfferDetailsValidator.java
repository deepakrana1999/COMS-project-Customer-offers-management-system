/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.validator;

import org.springframework.stereotype.Component;

import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.model.OffersRequest;

/**
 * @author HP
 */
@Component
public class OfferDetailsValidator {

	/**
	 * @param offersRequest
	 * @throws OffersInvalidRequestDataException 
	 */
	public void validateRequest(OffersRequest offersRequest) throws OffersInvalidRequestDataException {
	
		System.out.println("Entered into OfferdetailsValidator validateRequest Method");
		
		if(offersRequest.getClientId() == null || " ".equals(offersRequest.getClientId())) 
		{
			throw new OffersInvalidRequestDataException("offsvc001", "Client id is invalid");
		}
		
		
		if(offersRequest.getChannelId() == null || " ".equals(offersRequest.getChannelId())) 
		{
			throw new OffersInvalidRequestDataException("offsvc002", "Channel id is invalid");
		}
		
		
		if(offersRequest.getCardNum() == null || " ".equals(offersRequest.getCardNum()) || offersRequest.getCardNum().length() <16)
		{
			throw new OffersInvalidRequestDataException("offsvc003", "Card number is invalid");
		}
		
		
		
		//Todo : apply validation for all the mandatory elements
		
	}

}
