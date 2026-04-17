/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.util;

/**
 * @author HP
 */
public enum OfferDetailsErrorCodeEnum {
	
	CLIENT_ID_100("100","Client id Invalid",OfferDetailsConstant.DATA_ERROR),
	CHANNEL_ID_101("101","Chennel id Invalid",OfferDetailsConstant.DATA_ERROR),
	CARD_NUM_102("102","Card NumberInvalid",OfferDetailsConstant.DATA_ERROR),
	NO_OFFERS_FOUND_103("103","No Offers Found",OfferDetailsConstant.DATA_ERROR),
	DB_TIMEOUT_111("111","DATABASE TIME OUT",OfferDetailsConstant.SYSTEM_ERROR),
	DB_DOWN_112("112","DATABASE CONNECTION FAIL",OfferDetailsConstant.SYSTEM_ERROR),
	DB_SYNTAX_113("113","DATABASE SYNTAX ERROR",OfferDetailsConstant.SYSTEM_ERROR);
	
	private String errorCode;
	private String errorMsg;
	private String typeOfError;
	
	OfferDetailsErrorCodeEnum(String errorCode, String errorMsg, String TypeOfError){

	this.errorCode = errorCode;
	this.errorMsg = errorMsg;
	this.typeOfError = TypeOfError;
	}
	
	
	public static boolean checkErrorCode(String errorCode, String typeOfError) {
		
		boolean flag=false;
		
		for(OfferDetailsErrorCodeEnum offerEnum : OfferDetailsErrorCodeEnum.values() ) {
			
			if(offerEnum.errorCode.equals(errorCode) && offerEnum.typeOfError.equals(typeOfError))
				flag = true;
		}
		
		return flag;
	}
}
