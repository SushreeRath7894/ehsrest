package nirmalya.aatithya.restmodule.patient.dao;

import java.math.BigDecimal;
import java.math.BigInteger;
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
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.customer.model.RestCustoomerNewModel;
import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestImmunizationModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDetailsNewModel;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;

@Repository
public class RestImmunizationDao {
	Logger logger = LoggerFactory.getLogger(RestImmunizationDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	// get Immunization Type
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getImmunizationTypeList() {
		logger.info("Method : getImmunizationType Dao starts");

		List<DropDownModel> geimunizationList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_immunization_type").getResultList();

			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				geimunizationList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getImmunizationType Dao ends");

		return geimunizationList;
	}
	
	// view

	  
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestImmunizationModel>> viewImmunizationDao(String id) {
		logger.info("Method : viewImmunization Dao starts");

		List<RestImmunizationModel> immunization = new ArrayList<RestImmunizationModel>();
		JsonResponse<List<RestImmunizationModel>> resp = new JsonResponse<List<RestImmunizationModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_immunization_view")
					.setParameter("p_patid", id).getResultList();

			for (Object[] m : x) {
				RestImmunizationModel so = new RestImmunizationModel(m[0], m[1], m[2], m[3],m[4],m[5]);
				immunization.add(so);
				System.out.println("RESRT#$%6789" +immunization);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(immunization);
		logger.info("Method : viewImmunization Dao ends");
		return resp;
	}

	
	/*
	 * Add Imunization
	 */
	
	public ResponseEntity<JsonResponse<RestImmunizationModel>> addImunization(RestImmunizationModel lifeHistoryModel) {
		logger.info("Method : addImunization starts");
		RestImmunizationModel pur = new RestImmunizationModel();

		JsonResponse<RestImmunizationModel> resp = new JsonResponse<RestImmunizationModel>();
		System.out.println("@@@@@@@@@@@@@@@@@"+lifeHistoryModel);
		try {
			if (lifeHistoryModel.getSlNo() == null || lifeHistoryModel.getSlNo() == "") {

				em.createNamedStoredProcedureQuery("imunization_add")
				.setParameter("p_patientId", lifeHistoryModel.getPatientId())
				.setParameter("p_imunizationId", lifeHistoryModel.getImmunizationId())
				.setParameter("p_imunizationdetails", lifeHistoryModel.getComment())
				.setParameter("p_startDate", lifeHistoryModel.getImmunizationDate())
				.setParameter("p_status", lifeHistoryModel.getStatus())
				.setParameter("p_pescribedby", lifeHistoryModel.getPrescribedBy())
				.execute();

			}
			else {
				System.out.println("hiii modify"+lifeHistoryModel.getSlNo());
				
				em.createNamedStoredProcedureQuery("imunization_modify")
				.setParameter("p_slNo", lifeHistoryModel.getSlNo())
				.setParameter("p_imunizationId", lifeHistoryModel.getImmunizationId())
				.setParameter("p_imunizationdetails", lifeHistoryModel.getComment())
				.setParameter("p_startDate", lifeHistoryModel.getImmunizationDate())
				.setParameter("p_pescribedby", lifeHistoryModel.getPrescribedBy())
				.setParameter("p_status", lifeHistoryModel.getStatus())
				.execute();
				
			}

		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);
				
				System.out.println("DAO"+pur);

				resp.setBody(pur);


			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestImmunizationModel>> response = new ResponseEntity<JsonResponse<RestImmunizationModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : addImunization ends");
		return response;
	}

	
	
	
	/*
	 * Edit Imunization
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestImmunizationModel>> editPatientImunization(String id) {

		logger.info("Method : editManageGRN Dao starts");
		RestImmunizationModel purchaseOrder = new RestImmunizationModel();
		JsonResponse<RestImmunizationModel> resp = new JsonResponse<RestImmunizationModel>();
		System.out.println("ID"+id);
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("edit_patient_imunization").setParameter("p_patids", id)
					.getResultList();
			for (Object[] m : x) {
				RestImmunizationModel so = new RestImmunizationModel(m[0],m[1], m[2], m[3],m[4],m[5]);
			
				purchaseOrder=so;
						}
			
			System.out.println("DAO"+purchaseOrder);

			resp.setBody(purchaseOrder);

		} catch (Exception e) {
			e.printStackTrace();
		}
		//resp.setBody(purchaseOrder);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestImmunizationModel>> response = new ResponseEntity<JsonResponse<RestImmunizationModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : editImunizationGRN Dao ends");

		System.out.println("RESPP"+response);
		return response;

	}
	

	
}
