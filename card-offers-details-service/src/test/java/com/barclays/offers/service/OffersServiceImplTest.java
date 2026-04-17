package com.barclays.offers.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;


import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.dao.IOffersDao;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;




class OffersServiceImplTest {
	
	@InjectMocks
	OffersServiceImpl mockOffersServiceImpl;
	OffersRequest offersRequest;
	@Mock
	IEnrollmentServiceClient enrollmentServiceClient;
	
	@Mock
	IOffersDao offersDao;
	@Mock
	OffersRequestBuilder requestBuilder;
	@Mock
	OffersResponseBuilder responseBuilder;
	

	@BeforeEach
	void setUp() throws Exception {
		offersRequest = buildOffersRequest();
		
		MockitoAnnotations.openMocks(this);
	}



	@Test
	void testGetOffers_Success_Scenario() throws BusinessException, SystemException {
		
		Mockito.when(requestBuilder.builderEnrollemtRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class))).thenCallRealMethod();
		Mockito.when(enrollmentServiceClient.enrollment(org.mockito.ArgumentMatchers.any(EnrollmentRequest.class))).thenReturn(buildEnrollmentResp());
		
		Mockito.when(requestBuilder.buildDaoRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class))).thenCallRealMethod();
		Mockito.when(offersDao.getOffers(org.mockito.ArgumentMatchers.any(OffersDaoRequest.class))).thenReturn(buildDaoResp());
		
		Mockito.when(responseBuilder.buildOffersResp(org.mockito.ArgumentMatchers.any(OffersDaoResponse.class), 
				                                     org.mockito.ArgumentMatchers.any(EnrollmentResponse.class))).thenCallRealMethod();
		
		OffersResponse offersResp = mockOffersServiceImpl.getOffers(offersRequest);
		
		assertNotNull(offersResp);
		
		assertEquals("0", offersResp.getStatusBlock().getRespCode());
	}
	
	
	@Test
	void testGetOffers_BusinessException_Scenario()  {
		
		OffersResponse offersResp =null;
		
		try {
		Mockito.when(requestBuilder.builderEnrollemtRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class)))
		.thenCallRealMethod();
		Mockito.when(enrollmentServiceClient.enrollment(org.mockito.ArgumentMatchers.any(EnrollmentRequest.class)))
		.thenReturn(buildEnrollmentResp());
		
		Mockito.when(requestBuilder.buildDaoRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class)))
		.thenCallRealMethod();
		Mockito.when(offersDao.getOffers(org.mockito.ArgumentMatchers.any(OffersDaoRequest.class)))
		.thenThrow(new BusinessException("100", "Client Id Invalid"));
		
		Mockito.when(responseBuilder.buildOffersResp(org.mockito.ArgumentMatchers.any(OffersDaoResponse.class), 
				                                     org.mockito.ArgumentMatchers.any(EnrollmentResponse.class)))
		                                             .thenCallRealMethod();
		
		 offersResp = mockOffersServiceImpl.getOffers(offersRequest);
		
	
      }catch(BusinessException e) {
		assertEquals("100", e.getRespCode());
		System.out.println( e.getRespCode());
	}catch(SystemException e) {
		
	}
	
	}
	
	

	@Test
	void testGetOffers_SystemException_Scenario()  {
		
		OffersResponse offersResp =null;
		
		try {
		Mockito.when(requestBuilder.builderEnrollemtRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class)))
		.thenCallRealMethod();
		Mockito.when(enrollmentServiceClient.enrollment(org.mockito.ArgumentMatchers.any(EnrollmentRequest.class)))
		.thenReturn(buildEnrollmentResp());
		
		Mockito.when(requestBuilder.buildDaoRequest(org.mockito.ArgumentMatchers.any(OffersRequest.class)))
		.thenCallRealMethod();
		Mockito.when(offersDao.getOffers(org.mockito.ArgumentMatchers.any(OffersDaoRequest.class)))
		.thenThrow(new SystemException("111","DATABASE TIME OUT"));
		
		Mockito.when(responseBuilder.buildOffersResp(org.mockito.ArgumentMatchers.any(OffersDaoResponse.class), 
				                                     org.mockito.ArgumentMatchers.any(EnrollmentResponse.class)))
		                                             .thenCallRealMethod();
		
		 offersResp = mockOffersServiceImpl.getOffers(offersRequest);
		
	
      }catch(BusinessException e) {
    	
	}catch(SystemException e) {
		  
			assertEquals("111", e.getRespCode());
			System.out.println( e.getRespCode());
	}
	
	}
	
	
	private OffersDaoResponse buildDaoResp() {
		
		OffersDaoResponse offerDaoResp = new OffersDaoResponse();
		
		offerDaoResp.setRespCode("0");
		offerDaoResp.setResMsg("success");
		
		List<OfferDetailsDao> offerDaoList = new ArrayList<OfferDetailsDao>();
		
		
		OfferDetailsDao offersDao = new OfferDetailsDao();
		offersDao.setOfferId("1234");
		offersDao.setName("iphone");
		offersDao.setEnDate("23-06-2024");
		offersDao.setImageUrl("http://amzone.com/offers/iphone");
		offersDao.setDesc("good");
		offersDao.setOfferType("m-offers");
		offersDao.setRemarks("iphone 16 pro");
		offersDao.setStatus("active");
		offersDao.setStDate("23-05-2024");
		
		offerDaoList.add(offersDao);
		
		offerDaoResp.setOfferDaoList(offerDaoList );
		
		return offerDaoResp;
	}



	private EnrollmentResponse buildEnrollmentResp() {
		
		EnrollmentResponse enrollmentResponse = new EnrollmentResponse();
		
		enrollmentResponse.setRespCode("0");
		enrollmentResponse.setRespMsg("success");
		enrollmentResponse.setStatus("active");
		
		return enrollmentResponse;
	}



	private OffersRequest buildOffersRequest() {
		OffersRequest offerRequest = new OffersRequest();
		offerRequest.setClientId("web");
		offerRequest.setChannelId("online");
		offerRequest.setMsgTs(new java.util.Date().toString());
		offerRequest.setCorrelationId(UUID.randomUUID().toString());
		offerRequest.setCardNum("0521114005823912");
		offerRequest.setAuthToken("@$%^$#^&***^)(^&^");
		
		return offerRequest;
	}

	
	@AfterEach
	void tearDown() throws Exception {
		
		
		 mockOffersServiceImpl = null;
		 offersRequest = null;
	
		enrollmentServiceClient = null;
		
		
		offersDao = null;
		
		 requestBuilder = null;
		
		responseBuilder = null;
		

	}

}
