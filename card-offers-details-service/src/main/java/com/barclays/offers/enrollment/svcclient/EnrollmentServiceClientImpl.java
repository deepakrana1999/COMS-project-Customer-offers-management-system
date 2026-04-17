/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.enrollment.svcclient;


import java.util.UUID;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;



/**
 * @author HP
 * 
 */
@Component
public class EnrollmentServiceClientImpl implements IEnrollmentServiceClient {

	@Value("${enrollment_svc_uri}")
	private String enrollmentSvcUri;
	
	@Autowired
	RestTemplate restTemplate;
	
	
	@Override
	public EnrollmentResponse enrollment(EnrollmentRequest enrollmentRequest) {
		
		System.out.println("Enter into Enrollment service");
		
		EnrollmentResponse enrollmentResponse = new EnrollmentResponse();
		
		
		//2. prepare the request for enrollment service
		
		//Write the restclient code to call the service and get the response
		MultiValueMap<String, String> headers = new LinkedMultiValueMap<String, String>();
		
		headers.add("authToken","@#$*%#@(#$%*)");
		headers.add("chennelid","app");
		headers.add("clientId","coms");
		headers.add("correlationId",UUID.randomUUID().toString().substring(0, 16));
		headers.add("msgts", new java.util.Date().toString());
		
		HttpEntity<EnrollmentRequest> requestEntity = new HttpEntity<EnrollmentRequest>(enrollmentRequest,headers);
		
		
		//restTemplate.exchange(enrollmentSvcUri, HttpMethod, requestEntity, responseType, uriVariable)
		ResponseEntity<EnrollmentResponse> responseEntity = restTemplate.exchange(enrollmentSvcUri, HttpMethod.POST, requestEntity, EnrollmentResponse.class);
		
		if(responseEntity != null && responseEntity.getStatusCode() != null) 
		{
			if(200 == responseEntity.getStatusCode().OK.value()) {
				
				enrollmentResponse = responseEntity.getBody();
			}
		}
		
		
		return enrollmentResponse ;
	}

}
