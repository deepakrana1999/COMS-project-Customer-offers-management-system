 package com.barclays.offers.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OfferDetails;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.model.StatusBlock;
import com.barclays.offers.service.IOffersService;
import com.barclays.offers.validator.OfferDetailsValidator;

class OfferDetailsControllerTest {

	@Mock
	OfferDetailsValidator mockOfferDetailsValidator;
	@Mock
	IOffersService mockOffersService;
	@InjectMocks
	OfferDetailsController offerDtlsController;
	
	
	@BeforeEach
	void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
	
	}
	

	
	@Test
	void testGetOffers_Success_Scenario() throws OffersInvalidRequestDataException, BusinessException, SystemException {
		
		Mockito.doCallRealMethod().when(mockOfferDetailsValidator).validateRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class));
		
		Mockito.when(mockOffersService.getOffers(org.mockito.ArgumentMatchers.any(OffersRequest.class))).thenReturn(buildMockResponse());
		
	   OffersResponse offersResp = offerDtlsController.getOffers("2389238429414567","web" , "online", "20-05-2024", "abc123xyz", "%##$%^&&^%##@^_");
	   
	   assertNotNull(offersResp);
	   assertEquals("0", offersResp.getStatusBlock().getRespCode());
	}

	/**
	 * @return
	 */
	private OffersResponse buildMockResponse() {				
		
		OffersResponse offerResp = new OffersResponse();
		
		StatusBlock statusBlock = new StatusBlock();
		
		statusBlock.setRespCode("0");
		statusBlock.setResMsg("success");
		
		offerResp.setStatusBlock(statusBlock);
		
		List<OfferDetails> offersList = new ArrayList<OfferDetails>();
		
		OfferDetails offerDetails = new OfferDetails();
		offerDetails.setOfferId("1234");
		offerDetails.setName("mobile");
		offerDetails.setData("20-05-2024");
		offerDetails.setDesc("good");
		offerDetails.setImageUrl("http://amazon.com/offers/details");
		offerDetails.setStatus("delivered");
		
		offersList.add(offerDetails);
		
		offerResp.setOffers(offersList);
		
		return offerResp;
	}

	
	@AfterEach
	void tearDown() throws Exception {
		
		mockOfferDetailsValidator = null;
		mockOffersService = null;
		offerDtlsController = null;
		
	}
}














