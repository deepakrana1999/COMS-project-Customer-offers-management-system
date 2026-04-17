/*
 * @CopyRight 2025 KeyBank pvt ltd.  All rights are reserved. you shoul't disclose the infermation
 *  outside world, otherwise terms and conditions will apply.
 */
package com.barclays.offers.dao;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.SqlReturnResultSet;
import org.springframework.jdbc.object.StoredProcedure;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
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
@Component
public class POffersDaoImpl extends StoredProcedure implements RowMapper<OfferDetailsDao>,IOffersDao {

   

	
	
	public POffersDaoImpl(JdbcTemplate jdbcTemplate) 
	{
		super(jdbcTemplate,"GET_OFFERS_V1");
		compileParam();
		
	}
	
	
	//Compile the storedrpocedure parameters
	
	private void compileParam() 
	{
		//register input params
		declareParameter(new SqlParameter("client_id_in",Types.VARCHAR));
		declareParameter(new SqlParameter("channel_id_in",Types.VARCHAR));
		declareParameter(new SqlParameter("cardnumber_in",Types.VARCHAR));
		
		//register output params
		declareParameter(new SqlOutParameter("respcode_out", Types.VARCHAR));
		declareParameter(new SqlOutParameter("respmsg_out", Types.VARCHAR));
		
		//register resultset
		declareParameter(new SqlReturnResultSet("offersResultSet", this));
		
		compile();
	}
	
	
	@Override
	public OffersDaoResponse getOffers(OffersDaoRequest daoRequest) throws BusinessException,SystemException {
		
		System.out.println("Entered into POffers");
		
		OffersDaoResponse offersResponse = new OffersDaoResponse();
		
		try {
		//prepare the store procedure request 
		Map<String, Object> inParams = new HashMap<String, Object>();
		inParams.put("client_id_in", daoRequest.getClientId());
		inParams.put("channel_id_in", daoRequest.getChannelId());
		inParams.put("cardnumber_in", daoRequest.getCardNum());
		
		//execute the stored procedure and get the response
		Map<String, Object> spResp = super.execute(inParams);
		
		System.out.println("sp responce is : "+spResp);
		
		if(spResp != null) 
		{
			String dbRespCode = spResp.get("respcode_out").toString();
			String dbRespMsg = spResp.get("respmsg_out").toString();
			
			offersResponse.setRespCode(dbRespCode);
			offersResponse.setResMsg(dbRespMsg);
			
			if(OfferDetailsConstant.SUCCESS_RESP_CODE.equals(dbRespCode)) 
			{
				List<OfferDetailsDao> offerDaoList = (List<OfferDetailsDao>) spResp.get("offersResultSet") ;
				
				offersResponse.setOfferDaoList(offerDaoList);
				
			}
			else if(OfferDetailsErrorCodeEnum.checkErrorCode(dbRespCode, OfferDetailsConstant.DATA_ERROR) ){
				
				throw new BusinessException(dbRespCode, dbRespMsg);
				
			}else if(OfferDetailsErrorCodeEnum.checkErrorCode(dbRespCode, OfferDetailsConstant.SYSTEM_ERROR ) ) {
				
				throw new SystemException(dbRespCode, dbRespMsg);
			}else {
				
				throw new SystemException(OfferDetailsConstant.DB_UNKNOWN_ERROR_CODE,
						                   OfferDetailsConstant.DB_UNKNOWN_ERROR_MSG );
			}
			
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
			
		
		return offersResponse;
	} 

	
	@Override
	public OfferDetailsDao mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		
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
      	
     
		return offerDetailsDao;
	}

}










