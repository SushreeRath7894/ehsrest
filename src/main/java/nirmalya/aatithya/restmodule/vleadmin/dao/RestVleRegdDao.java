package nirmalya.aatithya.restmodule.vleadmin.dao;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.adminorganization.model.RestMacfosnnnNewModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.user.dao.RestUserRegistrationDao;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;
import nirmalya.aatithya.restmodule.vleadmin.controller.RestVleRegdController;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleBillingModel;
@Repository
public class RestVleRegdDao {
	Logger logger = LoggerFactory.getLogger(RestVleRegdDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestUserRegistrationModel>> getUserInterestschemeDao() {
		logger.info("Method in Dao: getUserInterestDao starts");

		List<RestUserRegistrationModel> interestList = new ArrayList<RestUserRegistrationModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_user_interest_scheme_catagorylist").getResultList();

			List<String> categoryList = new ArrayList<String>();

			for (Object[] m : x) {
				if (!StringUtil.isNull(m[0])) {
					categoryList.add(m[0].toString());
				}
			}

			HashSet<String> uniqueCategoryList = new HashSet<String>(categoryList);
			
			logger.info("unique=="+uniqueCategoryList);
			
			for (String p : uniqueCategoryList) {
				RestUserRegistrationModel interest = new RestUserRegistrationModel();
				List<String> subCategory = new ArrayList<String>();
				for (Object[] m : x) {
					if (!StringUtil.isNull(m[0])) {
						interest.setCatagory(p);
						if (m[0].toString().equals(p) && !StringUtil.isNull(m[1])) {
							subCategory.add(m[1].toString());
						}
					}
					interest.setSubcatagoryList(subCategory);
				}
				interestList.add(interest);
			}

			logger.info("getUserInterestDao: " + interestList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getUserInterestDao: " + e.getMessage());
		}
		
		JsonResponse<List<RestUserRegistrationModel>> resp = new JsonResponse<List<RestUserRegistrationModel>>();
		
		Util.setJsonResponse(resp, interestList,ResponseStatus.success, ApiResponseMessage.DATA_FETCH_SUCCESS);
		
		logger.info("Method in Dao: getUserInterestDao ends");
		return resp;
	}
	

	/*
	 * Get Amount
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestVleBillingModel>> getSchemeAmount(String id) {

		logger.info("Method : getSchemeAmount Dao starts");
		RestVleBillingModel schemeAmount = new RestVleBillingModel();
		JsonResponse<RestVleBillingModel> resp = new JsonResponse<RestVleBillingModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_scheme_amount").setParameter("scheme_id", id)
					.getResultList();
			for (Object m : x) {
				RestVleBillingModel res = new RestVleBillingModel(m, null);

				schemeAmount = res;
			}

			resp.setBody(schemeAmount);

		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestVleBillingModel>> response = new ResponseEntity<JsonResponse<RestVleBillingModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getSchemeAmount Dao ends");

		return response;

	}
}
