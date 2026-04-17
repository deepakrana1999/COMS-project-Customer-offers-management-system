 /*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.util.OfferDetailsConstant;
import com.barclays.offers.util.OfferDetailsErrorCodeEnum;

/**
 * @author HP
 */
@Primary
@Component
public class MOffersDaoImpl /*implements IOffersDao */{

	//@Override
	public OffersDaoResponse getOffers(OffersDaoRequest daoRequest) throws BusinessException,SystemException {
		//1. get the request from service
		
		//2. prepare the request from data base
		
		//3.call database and get the response
		
	  
	    
        OffersDaoResponse offersDaoResponse = new OffersDaoResponse();
		
		
			try {
				Class.forName(OfferDetailsConstant.DRIVER_CALSS);
		         
		         Connection connection = DriverManager.getConnection(OfferDetailsConstant.DB_URL,OfferDetailsConstant.USERNAME,OfferDetailsConstant.PASSWORD);
		         
		         String sp = OfferDetailsConstant.SP_CALL;
		         
		         CallableStatement cstmt = connection.prepareCall(sp);
		         
		         cstmt.setString(1,daoRequest.getClientId());
		         cstmt.setString(2,daoRequest.getChannelId());
		         cstmt.setString(3,daoRequest.getCardNum());
		         cstmt.registerOutParameter(4,Types.VARCHAR);
		         cstmt.registerOutParameter(5,Types.VARCHAR);
		         
		         cstmt.execute();
		         
		        ResultSet rs = cstmt.getResultSet();
		     
		        
				String dbRespCode = cstmt.getString(4);
				String dbRespMsg = cstmt.getString(5);
				
				
				
				List<OfferDetailsDao> offerDaoList = new ArrayList<OfferDetailsDao>();
				
				if(OfferDetailsConstant.SUCCESS_RESP_CODE.equals(dbRespCode)) {
				
					  while(rs.next()) 
		              {
						 OfferDetailsDao offerDetailsDao = new OfferDetailsDao();
						 
						
					    offerDetailsDao.setOfferId(rs.getString(1));
						offerDetailsDao.setName(rs.getString(2));
		              	offerDetailsDao.setImageUrl(rs.getString(3));
		              	offerDetailsDao.setDesc(rs.getString(4));
		              	offerDetailsDao.setOfferType(rs.getString(5));
		              	offerDetailsDao.setStDate(rs.getString(6));
		              	offerDetailsDao.setEnDate(rs.getString(7));
		              	offerDetailsDao.setStatus(rs.getString(8));
		              	offerDetailsDao.setRemarks(rs.getString(9));
		              	offerDetailsDao.setCardnum(rs.getString(10));
		              	
		              	offerDaoList.add(offerDetailsDao);
		              	
		              }
				
				
				offersDaoResponse.setOfferDaoList(offerDaoList);
				offersDaoResponse.setResMsg(dbRespMsg);
				offersDaoResponse.setRespCode(dbRespCode);
				
				}else if(OfferDetailsErrorCodeEnum.checkErrorCode(dbRespCode, OfferDetailsConstant.DATA_ERROR) ) {
					
					throw new BusinessException(dbRespCode, dbRespMsg);
					
				}else if(OfferDetailsErrorCodeEnum.checkErrorCode(dbRespCode, OfferDetailsConstant.SYSTEM_ERROR ) ) {
					
					throw new SystemException(dbRespCode, dbRespMsg);
				}else {
					
					throw new SystemException(OfferDetailsConstant.DB_UNKNOWN_ERROR_CODE,
							                   OfferDetailsConstant.DB_UNKNOWN_ERROR_MSG );
				}
			} catch (BusinessException be) {
				
				be.printStackTrace();
				throw be;
			} catch (SystemException se) {
				
				se.printStackTrace();
				throw se;
			}catch (Exception se) {
				
				se.printStackTrace();
				throw new  SystemException(OfferDetailsConstant.DB_UNKNOWN_ERROR_CODE,
						                   OfferDetailsConstant.DB_UNKNOWN_ERROR_MSG );
			}
		     
		
		return offersDaoResponse;
	}

}
