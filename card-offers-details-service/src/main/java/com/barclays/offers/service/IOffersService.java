/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.service;





import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;

/**
 * @author HP
 */

public interface IOffersService {
 OffersResponse getOffers(OffersRequest offersRequest) throws BusinessException, SystemException;
 

}
