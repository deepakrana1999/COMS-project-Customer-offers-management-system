/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.builder;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersRequest;

/**
 * 
 */
@Component
public class OffersRequestBuilder {

	/**Description : Prepare the request object with the help of offersRequest
	 * @param offersRequest
	 * @return EnrollmentRequest
	 */
	public EnrollmentRequest builderEnrollemtRequest(OffersRequest offersRequest) {
		
		EnrollmentRequest enrollmentReq=new EnrollmentRequest();
		enrollmentReq.setCardNum(offersRequest.getCardNum());
		enrollmentReq.setDate(new Date().toString());
		enrollmentReq.setName("sreenu");
		return enrollmentReq;
	}

	/**Description : Prepare the cardVerify request object with the help of offersReqiuest Object.  i.e converting offerRequest to cradVerifyRequest
	 * @param offersRequest
	 * @return
	 */
	public CardVerifyRequest buildCardVerifyReq(OffersRequest offersRequest) {
		// TODO :Prepare the CardVerifyRequest with the help of offersRequest
		
		CardVerifyRequest cardVerifyRequest=new CardVerifyRequest();
		
		return cardVerifyRequest;
	}

	/**
	 * @param offersRequest
	 * @return
	 */
	public OffersDaoRequest buildDaoRequest(OffersRequest offersRequest) {
		
		OffersDaoRequest offersDaoRequest = new OffersDaoRequest();
		
		offersDaoRequest.setCardNum(offersRequest.getCardNum());
		offersDaoRequest.setChannelId(offersRequest.getChannelId());
		offersDaoRequest.setClientId(offersRequest.getClientId());
		//offersDaoRequest.setTypeOfOffers(null);
		return offersDaoRequest;
	}

}
