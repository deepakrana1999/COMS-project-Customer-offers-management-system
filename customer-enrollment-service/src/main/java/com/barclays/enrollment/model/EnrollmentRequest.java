/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.enrollment.model;

import lombok.Data;

/**
 * @author HP
 */
@Data
public class EnrollmentRequest {
	
	private String cardNum;
	private String date;
	private String name;

}
