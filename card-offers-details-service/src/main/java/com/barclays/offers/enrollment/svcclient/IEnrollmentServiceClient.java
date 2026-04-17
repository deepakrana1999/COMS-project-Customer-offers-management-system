/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.enrollment.svcclient;

import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;

/**
 * @author HP
 */
public interface IEnrollmentServiceClient {
   
	       EnrollmentResponse enrollment(EnrollmentRequest enrollmentRequest);
	       
	       //1. Get the request from the service layer
	       
	       //2. prepare the Request from enrollment service
	       
	       //3.call enrollment service and get the response
	       
}
