package com.barclays.offers.validator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.model.OffersRequest;

import java.util.Date;
import java.util.UUID;

class OfferDetailsValidatorTest {
	
	OfferDetailsValidator offerDtlsValidator;
	OffersRequest offersRequest;

	@BeforeEach
	public void setUp() throws Exception {
		
		offerDtlsValidator = new OfferDetailsValidator();
		offersRequest = bulidOffersRequest();
	
	}

	/**
	 * @return
	 */
	private OffersRequest bulidOffersRequest() {
		 
		OffersRequest offersRequest = new OffersRequest();
		
		offersRequest.setClientId("web");
		offersRequest.setChannelId("online");
		offersRequest.setMsgTs(new Date().toString());
		offersRequest.setCorrelationId(UUID.randomUUID().toString());
		offersRequest.setCardNum("0521114005823912");
		offersRequest.setAuthToken("#$%^&*(**&^%$%^#");
		
		return offersRequest;
		
	}

	@AfterEach
	public void tearDown() throws Exception {
		
		offerDtlsValidator = null ;
		offersRequest = null;
	}

	@Test
	public void testValidateRequest_ClientId_Null_Scenario(){
		
		offersRequest.setClientId(null);
		
		try {
			offerDtlsValidator.validateRequest(offersRequest);
		}catch(OffersInvalidRequestDataException e) {
			
			assertEquals("offsvc001",e.getRespCode());
		}
	}
	
	@Test
	public void testValidateRequest_ClientId_Emplty_Scenario(){
		
		offersRequest.setClientId(" ");
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc001",e.getRespCode());
			
		}
	}
	
	@Test
	public void testValidateRequest_ChannelId_Null_Scenario(){
		
		offersRequest.setChannelId(null);
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc002",e.getRespCode());
			
		}
	}
	
	@Test
	public void testValidateRequest_ChannelId_Emplty_Scenario(){
		
		offersRequest.setChannelId(" ");
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc002",e.getRespCode());
			
		}
	}
	
	@Test
	public void testValidateRequest_CardNum_Null_Scenario(){
		
		offersRequest.setCardNum(null);
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc003",e.getRespCode());
			
		}
	}
	
	@Test
	public void testValidateRequest_CardNum_Emplty_Scenario(){
		
		offersRequest.setCardNum(" ");
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc003",e.getRespCode());
			
		}
	}
	
	@Test
	public void testValidateRequest_CardNum_LengthLessthan_16_Scenario(){
		
		offersRequest.setCardNum("43854378954");
		try {
			offerDtlsValidator.validateRequest(offersRequest);
			
		}catch (OffersInvalidRequestDataException e){
			
			assertEquals("offsvc003",e.getRespCode());
			
		}
	}
	
	
	@Test
	public void testValidateRequest_CardNum_LengthGreaterthan_16_Scenario() throws OffersInvalidRequestDataException{
		
		offersRequest.setCardNum("43854378954345654654565");
		
			offerDtlsValidator.validateRequest(offersRequest);
			
		}
	

}
