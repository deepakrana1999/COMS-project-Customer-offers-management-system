 /*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.dao.IOffersDao;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.*;
import com.barclays.offers.verify.svcclient.ICardVerifyServiceClient;

/**
 * @author HP
 */
@Component
public class OffersServiceImpl implements IOffersService {

	@Autowired
	IEnrollmentServiceClient enrollmentServiceClient;
	@Autowired
	ICardVerifyServiceClient cardVerifyServiceClient;
	@Autowired
	IOffersDao offersDao;
	@Autowired
	OffersRequestBuilder requestBuilder;
	@Autowired
	OffersResponseBuilder responseBuilder;



	@Override
	@Cacheable(value = "offers", key = "#offersRequest.cardNum")
	public OffersResponse getOffers(OffersRequest offersRequest) throws BusinessException, SystemException {
		
		System.out.println("Entered into OfferServiceImpl getOffers method");
		
		OffersDaoResponse daoResp =null;
		 //1. Get the request from controller layer
		 
		 //2. prepare the request for enrollmentServiceClient i.e convert offers request to EmrollmentRequest
		EnrollmentRequest enrollmentRequest = requestBuilder.builderEnrollemtRequest(offersRequest);
		
		 //3. call the enrollmentServiceClient by sending enrollmentRequest object and get the EntollmrntResponse
		EnrollmentResponse enrollmentResp = enrollmentServiceClient.enrollment(enrollmentRequest);
		  
		 //4. apply the some business logic on enrollmentResp
		if(enrollmentResp != null && "0".equals(enrollmentResp.getRespCode()) && "active".equals(enrollmentResp.getStatus())) {
			
			OffersDaoRequest daoReq = requestBuilder.buildDaoRequest(offersRequest);
		    daoResp = offersDao.getOffers(daoReq);
		}
		 
		
		//5. prepare the request for crdVerifyRequest Object  i.e. convert offersRequest to CardVerifyRequest
		
		 // CardVerifyRequest cardVerifyRequest = requestBuilder.buildCardVerifyReq(offersRequest);
		  
		//6. call the cardVerifySvcClient by Sending cardverifyreq and get the cardverify response
		  
		 // CardVerifyResponse cardVerifyResp = cardVerifyServiceClient.verifyCard(cardVerifyRequest);
		  
		//7. apply business logic on cardverify response 
		  
	    //8. prepare the request for dao object. convert offersRequest to daoRequest
		  
	    OffersDaoRequest daoReq1 = requestBuilder.buildDaoRequest(offersRequest);
		
		//9. call dao by Sending offerDaoReq and get the DaoRes
	    
	    OffersDaoResponse daoResp1 = offersDao.getOffers(daoReq1);
	    
	    System.out.println(daoResp1);
	    //10. apply business logic in dao response
	    
	    //11.prepare the offersResponse
	    
	   OffersResponse offersResp = responseBuilder.buildOffersResp(daoResp,enrollmentResp);
	   
	   
	   
		return offersResp ;
	}

}
