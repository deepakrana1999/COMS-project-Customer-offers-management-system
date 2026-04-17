/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.dao;



import java.sql.SQLException;

import org.springframework.stereotype.Component;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;

/**
 * @author HP
 */
@Component
public class GOffersDaoImpl /*implements IOffersDao*/ {

	//@Override
	public OffersDaoResponse getOffers(OffersDaoRequest daoRequest) throws BusinessException,SystemException{
		// TODO 
		return null;
	}

}
