/*  \
 * }"{oi  
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.util.OfferDetailsConstant;


/**
 * @author HP
 */

@ControllerAdvice
public class OfferDetailsControllerAdvice {
	
	@Autowired
    OffersResponseBuilder offersResponseBuilder;

	@ExceptionHandler(value=OffersInvalidRequestDataException.class)
	@ResponseBody
	public OffersResponse handleRequestInvalidException(OffersInvalidRequestDataException exception) 
	{
		return offersResponseBuilder.buildOfferResp(exception.getRespCode(),exception.getResMsg());
	}

	
    @ExceptionHandler(value=BusinessException.class)
    @ResponseBody
    public OffersResponse handleRequestInvalidException(BusinessException exception) 
    {
	return offersResponseBuilder.buildOfferResp(exception.getRespCode(),exception.getResMsg());
    }

    
    @ExceptionHandler(value=SystemException.class)
    @ResponseBody
    public OffersResponse handleRequestInvalidException(SystemException exception) 
    {
	return offersResponseBuilder.buildOfferResp(exception.getRespCode(),exception.getResMsg());
    }


    @ExceptionHandler(value=Exception.class)
    @ResponseBody
    public OffersResponse handleRequestInvalidException(Exception exception) 
    {
    	exception.printStackTrace();
	return offersResponseBuilder.buildOfferResp(OfferDetailsConstant.GENERIC_ERROR_CODE,OfferDetailsConstant.GENERIC_ERROR_MSG);
    }





}
