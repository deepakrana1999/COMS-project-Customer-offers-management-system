/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyResponse;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OfferDetails;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.model.StatusBlock;

/**
 * @author HP
 */
@Component
public class OffersResponseBuilder {

	/**
	 * Description : Prepare the OfferResponse with the help of daoResp
	 * @param daoResp
	 * @param cardVerifyResp
	 * @param enrollmentResp
	 * @return OffersREsponse
	 */
public OffersResponse buildOffersResp(OffersDaoResponse daoResp,
			EnrollmentResponse enrollmentResp) {
		
		//System.out.println(daoResp);
		OffersResponse offerResponse = new OffersResponse();
		
		List<OfferDetails> offerList = new ArrayList<OfferDetails>();
		
		//get the list of Offers from dao and prepare the service offers object
		
		for (OfferDetailsDao offerDaoDtls : daoResp.getOfferDaoList()) 
		{
			OfferDetails offerDetails = new OfferDetails();
			
			offerDetails.setData(offerDaoDtls.getEnDate());
			offerDetails.setDesc(offerDaoDtls.getDesc());
			offerDetails.setImageUrl(offerDaoDtls.getImageUrl());
			offerDetails.setName(offerDaoDtls.getName());
			offerDetails.setOfferId(offerDaoDtls.getOfferId());
			offerDetails.setStatus(offerDaoDtls.getStatus());
			 
			offerList.add(offerDetails);
		}
		StatusBlock satatusBlock = new StatusBlock();
		satatusBlock.setResMsg(daoResp.getResMsg());
		satatusBlock.setRespCode(daoResp.getRespCode());
		
		offerResponse.setOffers(offerList);
		offerResponse.setStatusBlock(satatusBlock);
		return offerResponse;
	}
	
	
	public OffersResponse buildOfferResp(String RespCode,String RespMsg) {
		OffersResponse offersResponse = new OffersResponse();
		
		StatusBlock statusBlock = new StatusBlock();
		statusBlock.setResMsg(RespMsg);
		statusBlock.setRespCode(RespCode);
		
		offersResponse.setStatusBlock(statusBlock);
		return offersResponse;
	}

}
