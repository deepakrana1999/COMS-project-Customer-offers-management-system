/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.service.IOffersService;
import com.barclays.offers.validator.OfferDetailsValidator;

/**
 * @author HP
 */
@RestController
@RequestMapping("/v1")
public class OfferDetailsController {
	@Autowired
    OfferDetailsValidator offerDetailsValidator;
    @Autowired
    IOffersService offersService ;
    
    
 /**
  * Description : This method is use to get the list of all the offers for the given card number
  * @param cardNum
  * @param clientId
  * @param channelId
  * @param msgTs
  * @param correlationId
  * @param authToken
  * @return
 * @throws OffersInvalidRequestDataException 
 * @throws SystemException 
 * @throws BusinessException 
  */
    @GetMapping("/offers/{cardnumber}")
   public  OffersResponse getOffers(@PathVariable("cardnumber") String cardNum,
    		                 @RequestHeader(name="clientId",required=false) String clientId,
    		                 @RequestHeader(name="channelId",required=false) String channelId,
    		                 @RequestHeader(name="msgTs",required=false) String msgTs,
    		                 @RequestHeader(name="correlationId",required=false) String correlationId,
    		                 @RequestHeader(name="authToken",required=false) String authToken) throws OffersInvalidRequestDataException, BusinessException, SystemException
    {
    	  
    	OffersRequest offersRequest = new OffersRequest();
    	offersRequest.setCardNum(cardNum);
    	offersRequest.setClientId(clientId);
    	offersRequest.setChannelId(channelId);
    	offersRequest.setMsgTs(msgTs);
    	offersRequest.setCorrelationId(correlationId);
    	offersRequest.setAuthToken(authToken);
    	
    	//1. validate the request
    	 
    	offerDetailsValidator.validateRequest(offersRequest);
    	
    	//2. prepare the request for service layer
    	
    	
    	
    	//3. Call the service layer and get the response
    	
    	OffersResponse offerResponse = offersService.getOffers(offersRequest);
    	
							
    	return offerResponse;
    }    
}
