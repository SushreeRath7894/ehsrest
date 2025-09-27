package nirmalya.aatithya.restmodule.adminorganization.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminUserModel;
import nirmalya.aatithya.restmodule.adminorganization.model.RestMacfosnnnNewModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.util.StringUtil;
@Repository
public class RestMacfosNewDao {
	Logger logger = LoggerFactory.getLogger(RestMacfosNewDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	
	/*
	 * For Patient Insurance View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestMacfosnnnNewModel>> getAllmackfocsViewDao() {
		logger.info("Method : getAllmackfocsView Dao starts");

		List<RestMacfosnnnNewModel> getAllemployee = new ArrayList<RestMacfosnnnNewModel>();
		JsonResponse<List<RestMacfosnnnNewModel>> resp = new JsonResponse<List<RestMacfosnnnNewModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("macfos_user_organization").getResultList();
			for (Object[] m : x) {
				
				RestMacfosnnnNewModel viewdemo = new RestMacfosnnnNewModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7],
					 m[8],null,null, null, null, null, null, null, null,null);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllmackfocsView Dao ends");
		return resp;
	}
	

	
	/*
	 * modify  Status
	 */
	
	public ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> addmackfocsAddDao(RestMacfosnnnNewModel Admin) {
		logger.info("Method : addImunization starts");
	
		JsonResponse<RestMacfosnnnNewModel> resp = new JsonResponse<RestMacfosnnnNewModel>();
	
		try {
			if (StringUtil.isNull(Admin.getSchemeId())) {
				
				
				em.createNamedStoredProcedureQuery("macfos_add")
				
				.setParameter("p_schemename", Admin.getSchemeName())
				.setParameter("p_schemetype", Admin.getSchemeType())
				.setParameter("p_fromdate", Admin.getFromDate())
				.setParameter("p_todate", Admin.getToDate())
				.setParameter("p_price", Admin.getPrice())
				.setParameter("p_discountprice", Admin.getDiscountPrice())
				.setParameter("p_couponcode", Admin.getCouponcode())
				.setParameter("p_status", Admin.getStatus())
				.setParameter("p_address", Admin.getAddress())
				.setParameter("p_country", Admin.getCountry())
				.setParameter("p_state", Admin.getState())
				.setParameter("p_dist", Admin.getDist())
				.setParameter("p_pin", Admin.getPin())
				.setParameter("p_location", Admin.getLocation())
					.execute();

			}
			else {
				em.createNamedStoredProcedureQuery("macfos_modify")
				.setParameter("p_schemeId", Admin.getSchemeId())
				.setParameter("p_schemename", Admin.getSchemeName())
				.setParameter("p_schemetype", Admin.getSchemeType())
				.setParameter("p_fromdate", Admin.getFromDate())
				.setParameter("p_todate", Admin.getToDate())
				.setParameter("p_price", Admin.getPrice())
				.setParameter("p_discountprice", Admin.getDiscountPrice())
				.setParameter("p_couponcode", Admin.getCouponcode())
				.setParameter("p_status", Admin.getStatus())
				.setParameter("p_address", Admin.getAddress())
				.setParameter("p_country", Admin.getCountry())
				.setParameter("p_state", Admin.getState())
				.setParameter("p_dist", Admin.getDist())
				.setParameter("p_pin", Admin.getPin())
				.setParameter("p_location", Admin.getLocation())
				
				.execute();
				
			}
			
		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);
				

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		
	
		
		ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> response = new ResponseEntity<JsonResponse<RestMacfosnnnNewModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : addImunization ends");
		return response;
	}
	/*
	 * Edit Macfos Organization
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> getlMacfosEditDao(String id) {

		logger.info("Method : getAllMacfosEdit Dao starts");
		RestMacfosnnnNewModel purchaseOrder = new RestMacfosnnnNewModel();
		JsonResponse<RestMacfosnnnNewModel> resp = new JsonResponse<RestMacfosnnnNewModel>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("macfos_organization_edit").setParameter("p_ords", id)
					.getResultList();
			for (Object[] m : x) {
				RestMacfosnnnNewModel so = new RestMacfosnnnNewModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7],
						 m[8],m[9],m[10], m[11],m[12],m[13],m[14],m[15],m[16],m[17]);
			
				purchaseOrder=so;
						}
			

			resp.setBody(purchaseOrder);

		} catch (Exception e) {
			e.printStackTrace();
		}
		//resp.setBody(purchaseOrder);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> response = new ResponseEntity<JsonResponse<RestMacfosnnnNewModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getAllMacfosEdit Dao ends");

		return response;

	}
}
