/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.enrollment.controller;
 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barclays.enrollment.model.EnrollmentRequest;
import com.barclays.enrollment.model.EnrollmentResponse;

/**
 * @author HP
 */
@RestController
@RequestMapping("/v1")
public class EnrollmentDetailsController {

	@PostMapping("/enrollment")
	public EnrollmentResponse enrollment(@RequestBody EnrollmentRequest enrollmentRequest,
			                      @RequestHeader(name = "ClientId" , required=false) String clientId,
			                      @RequestHeader(name = "ChannelId" , required=false) String channelId,
			                      @RequestHeader(name = "MsgTs" , required=false) String msgTs,
			                      @RequestHeader(name = "CorelationId" , required=false) String corelationId,
			                      @RequestHeader(name = "AuthToken" , required=false) String authToken) 
	{
		EnrollmentResponse enrollmentResponse = new EnrollmentResponse();
		
		enrollmentResponse.setRespCode("0");
		enrollmentResponse.setRespMsg("sucess");
		enrollmentResponse.setStatus("active");
		
		return enrollmentResponse;
	}
}
