/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.util;

/**
 * @author HP
 */
public class OfferDetailsConstant {
	
	public static final String SUCCESS_RESP_CODE="0";
	public static final String SUCCESS_RESP_MSG="success";

	public static final String GENERIC_ERROR_CODE = "8888";
	public static final String GENERIC_ERROR_MSG = "unknown error from service";
	
	public static final String DB_UNKNOWN_ERROR_CODE = "9999";
	public static final String DB_UNKNOWN_ERROR_MSG = "unknown error from service";
	
	public static final String DATA_ERROR = "DATA ERROR";
	public static final String SYSTEM_ERROR = "SYSTEM ERROR";
	
    /** stored procedure call */
	public static final String SP_CALL = "CALL coms.GET_OFFERS_V1(?,?,?,?,?)";
	
	/** database details */
	public static final String DB_URL = "jdbc:mysql://localhost:3306/coms";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "Deepakkumar@rana";
	public static final String DRIVER_CALSS ="com.mysql.cj.jdbc.Driver";
	
}
