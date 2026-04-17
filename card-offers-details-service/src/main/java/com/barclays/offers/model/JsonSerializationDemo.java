/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author HP
 */
public class JsonSerializationDemo {

	public static void main(String[] args) throws JsonProcessingException {
		
	OffersResponse offerResponse = new OffersResponse();
	
	StatusBlock statusBlock = new StatusBlock();
	statusBlock.setRespCode("0");
	statusBlock.setResMsg("sucess");
	
	List<OfferDetails> offersList = new ArrayList<OfferDetails>();
	
	OfferDetails offer1 = new OfferDetails();
	offer1.setData("01-04-2025");
	offer1.setDesc("good");
	offer1.setImageUrl("https://s3.amazon.com:8080/apple.png");
	offer1.setName("apple 17x");
	offer1.setOfferId("101010");
	offer1.setStatus("active");
	
	
	OfferDetails offer2 = new OfferDetails();
	offer2.setData("01-04-2025");
	offer2.setDesc("good");
	offer2.setImageUrl("https://s3.amazon.com:8080/apple.png");
	offer2.setName("apple 17x");
	offer2.setOfferId("101010");
	offer2.setStatus("active");
	
	
	OfferDetails offer3 = new OfferDetails();
	offer3.setData("01-04-2025");
	offer3.setDesc("good");
	offer3.setImageUrl("https://s3.amazon.com:8080/apple.png");
	offer3.setName("apple 17x");
	offer3.setOfferId("101010");
	offer3.setStatus("active");
	
	
	OfferDetails offer4 = new OfferDetails();
	offer4.setData("01-04-2025");
	offer4.setDesc("good");
	offer4.setImageUrl("https://s3.amazon.com:8080/apple.png");
	offer4.setName("apple 17x");
	offer4.setOfferId("101010");
	offer4.setStatus("active");
	
	OfferDetails offer5 = new OfferDetails();
	offer5.setData("01-04-2025");
	offer5.setDesc("good");
	offer5.setImageUrl("https://s3.amazon.com:8080/apple.png");
	offer5.setName("apple 17x");
	offer5.setOfferId("101010");
	offer5.setStatus("active");
	
	offersList.add(offer1);
	offersList.add(offer2);
	offersList.add(offer3);
	offersList.add(offer4);
	offersList.add(offer5);
	
	offerResponse.setStatusBlock(statusBlock);
	offerResponse.setOffers(offersList);
	
	ObjectMapper mapper = new ObjectMapper();
	String jsionData = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(offerResponse);
	
	System.out.println("jsion Data is :"+jsionData);
	}
}
