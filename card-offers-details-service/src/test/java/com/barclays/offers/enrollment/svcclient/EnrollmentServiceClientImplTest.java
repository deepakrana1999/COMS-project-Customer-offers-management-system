package com.barclays.offers.enrollment.svcclient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;



class EnrollmentServiceClientImplTest {
	
	@InjectMocks
	 EnrollmentServiceClientImpl enrollmentServiceClientImpl;
	 @Mock
	 RestTemplate restTemplate;

	@BeforeEach
	void setUp() throws Exception {
		
		MockitoAnnotations.openMocks(this);
		
		ReflectionTestUtils.setField(enrollmentServiceClientImpl, "enrollmentSvcUri", "http://test-url");
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testEnrollment() {
		
	
		
		Mockito.when(
		        restTemplate.exchange(
		                ArgumentMatchers.anyString(),
		                ArgumentMatchers.any(HttpMethod.class),
		                ArgumentMatchers.any(),
		                ArgumentMatchers.<Class<EnrollmentResponse>>any()
		        )
		).thenReturn(buildResponseEntity());
		

		EnrollmentRequest enrollmentRequest = new EnrollmentRequest();
		enrollmentRequest.setCardNum("7372737272727273");
		enrollmentRequest.setDate("23-05-2024");
		enrollmentRequest.setName("sreenu");
		
		EnrollmentResponse enrollmentResponse = enrollmentServiceClientImpl.enrollment(enrollmentRequest);
		
		assertNotNull(enrollmentResponse);
		assertEquals("0", enrollmentResponse.getRespCode());
	}

	/**
	 * @return
	 */
	private ResponseEntity<EnrollmentResponse> buildResponseEntity() {
		
		System.out.println("Entered into mock Enrollment");
		EnrollmentResponse enrollmentResponse = new  EnrollmentResponse();
		enrollmentResponse.setRespCode("0");
		enrollmentResponse.setRespMsg("success");
		enrollmentResponse.setStatus("active");
		
		return new ResponseEntity<EnrollmentResponse>(enrollmentResponse,HttpStatus.OK);
	}
 
}
