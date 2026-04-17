/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.exception;

import lombok.Getter;
import lombok.ToString;

/**
 * @author HP
 */

@Getter
@ToString
public class OffersInvalidRequestDataException extends Exception{


	private static final long serialVersionUID = 1L;
	private String respCode;
	private String resMsg;
	
	public OffersInvalidRequestDataException(String respCode,String respMsg) 
	{
		this.respCode = respCode;
		this.resMsg   = respMsg;
	}
}
