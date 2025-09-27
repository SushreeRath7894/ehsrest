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

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestImmunizationModel;
import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminUserModel;
@Repository
public class AdminUserDao {
	Logger logger = LoggerFactory.getLogger(AdminUserDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	
	/*
	 * For Patient Insurance View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestAdminUserModel>> getorganizationViewDataDao() {
		logger.info("Method : getorganizationViewData Dao starts");

		List<RestAdminUserModel> getAllemployee = new ArrayList<RestAdminUserModel>();
		JsonResponse<List<RestAdminUserModel>> resp = new JsonResponse<List<RestAdminUserModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("admin_user_organization").getResultList();
			for (Object[] m : x) {
				
				RestAdminUserModel viewdemo = new RestAdminUserModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7],
					 m[8],m[9],m[10]);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getorganizationViewData Dao ends");
		return resp;
	}
	
	/*
	 * Edit Organization
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestAdminUserModel>> getAllOrganizationEditDao(String id) {

		logger.info("Method : getAllOrganizationEdit Dao starts");
		RestAdminUserModel purchaseOrder = new RestAdminUserModel();
		JsonResponse<RestAdminUserModel> resp = new JsonResponse<RestAdminUserModel>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("admin_user_organization_edit").setParameter("p_ords", id)
					.getResultList();
			for (Object[] m : x) {
				RestAdminUserModel so = new RestAdminUserModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7],
						null, m[8],m[9]);
			
				purchaseOrder=so;
						}
			

			resp.setBody(purchaseOrder);

		} catch (Exception e) {
			e.printStackTrace();
		}
		//resp.setBody(purchaseOrder);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestAdminUserModel>> response = new ResponseEntity<JsonResponse<RestAdminUserModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getAllOrganizationEdit Dao ends");

		return response;

	}
	
	/*
	 * modify  Status
	 */
	
	public ResponseEntity<JsonResponse<RestAdminUserModel>> addAdminUserModifyDao(RestAdminUserModel Admin) {
		logger.info("Method : addImunization starts");
		
		JsonResponse<RestAdminUserModel> resp = new JsonResponse<RestAdminUserModel>();
		try {
			if (Admin.getHospitalId() == null || Admin.getHospitalId() == "") {

				em.createNamedStoredProcedureQuery("imunization_add")
				.setParameter("p_patientId", Admin.getHospitalId())
					.execute();

			}
			else {
				
				em.createNamedStoredProcedureQuery("adminUser_modify")
				.setParameter("p_slNo", Admin.getHospitalId())
				.setParameter("p_statuss", Admin.getStatus())
				
				.execute();
				
			}

		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);
				

				//resp.setBody(pur);


			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestAdminUserModel>> response = new ResponseEntity<JsonResponse<RestAdminUserModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : addImunization ends");
		return response;
	}
}
