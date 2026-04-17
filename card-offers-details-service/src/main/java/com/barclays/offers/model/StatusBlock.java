/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import java.io.Serializable;

import lombok.Data;

/**
 * @author HP
 */
@Data
public class StatusBlock implements Serializable{

	private static final long serialVersionUID = 1L;
	private String respCode;
	private String resMsg;
}
