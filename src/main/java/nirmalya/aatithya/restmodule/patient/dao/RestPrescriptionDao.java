package nirmalya.aatithya.restmodule.patient.dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.dao.CheckDuplicateDao;
import nirmalya.aatithya.restmodule.api.model.APIMedicineReminder;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorDashboardCountModel;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicationModel;
import nirmalya.aatithya.restmodule.patient.model.RestPrescriptionModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class RestPrescriptionDao {
	Logger logger = LoggerFactory.getLogger(PatientMedicationDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	@Autowired
	CheckDuplicateDao checkDuplicateDao;// used to get casepaperno
	

	@Autowired
	EnvironmentVaribles env;

	/*
	 * View current medicine Details
	 */

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewPrescriptionDrDetailsDao(String uid,String id,String date, String appno) {
		
		logger.info("Method in Dao: viewPrescriptionDrDetailsDao starts"+uid+"@@@@@@@@@@"+id+"@@@@@@@@"+date+" @@@@ "+appno);
		
		JsonResponse<List<RestPrescriptionModel>> jsonResponse = new JsonResponse<List<RestPrescriptionModel>>();
		List<RestPrescriptionModel> prescriptionList = new ArrayList<RestPrescriptionModel>();
	   	try {
	   		BigInteger userId = null;
			if (uid != null) {
				userId = new BigInteger(uid);
			}
	   
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("patient_prescription_drlist_details")
					.setParameter("userId", userId).setParameter("dr_ids", id)
					.setParameter("prescr_date", date).setParameter("appno", appno).getResultList();
			for (Object[] m : x) {
				String catagoryImg ="";
				if (m[9] != null && m[9] != "" && m[9] != " " && !m[9].toString().equals(" ")
						&& !m[9].toString().equals(null) && !m[9].toString().equals("")) {
					catagoryImg = env.getWebURL() + "document/profile/" + m[9].toString();
				} else {
					catagoryImg = "";
				}
				
				RestPrescriptionModel medicineModel = new RestPrescriptionModel(m[0], m[1], m[2], m[3], m[4],m[5], m[6],m[7],
						m[8],catagoryImg, m[10], m[11], m[12], m[13], m[14]);
				prescriptionList.add(medicineModel);
			}
			if (prescriptionList.size() > 0) {
				Util.setJsonResponse(jsonResponse, prescriptionList, ResponseStatus.success, ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, prescriptionList, ResponseStatus.failed,ApiResponseMessage.NO_DATA_FOUND);
			}
			
			logger.info("viewPrescriptionMedicineDetails"+prescriptionList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPrescriptionDrDetailsDao"+e.getMessage());
		}
	   	ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> response = new ResponseEntity<JsonResponse<List<RestPrescriptionModel>>>(
				jsonResponse, HttpStatus.OK);
	   	logger.info("Method in Dao: viewPrescriptionDrDetailsDao ends");

	   	return response;
	
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewPrescriptionMedicineDetails(String uid, String id, String date, String appno) {
		logger.info("Method in Dao: viewPrescriptionMedicineDetails starts");
		JsonResponse<List<RestPrescriptionModel>> jsonResponse = new JsonResponse<List<RestPrescriptionModel>>();
		List<RestPrescriptionModel> prescriptionMedList = new ArrayList<RestPrescriptionModel>();
	   	try {
	   		BigInteger userId = null;
			if (uid != null) {
				userId = new BigInteger(uid);
			}
	   
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("patient_prescription_medcnlist_details")
					.setParameter("userId", userId).setParameter("dr_id", id).setParameter("prescr_date", date)
					.setParameter("appno", appno).getResultList();
			for (Object[] m : x) {
				
				RestPrescriptionModel prescriptionMedicineModel = new RestPrescriptionModel(m[0], m[1], m[2], m[3], m[4]);
				prescriptionMedList.add(prescriptionMedicineModel);
			}
			if (prescriptionMedList.size() > 0) {
				Util.setJsonResponse(jsonResponse, prescriptionMedList, ResponseStatus.success, ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, prescriptionMedList, ResponseStatus.failed,ApiResponseMessage.NO_DATA_FOUND);
			}
			
			logger.info("viewPrescriptionMedicineDetails"+prescriptionMedList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPrescriptionMedicineDetails"+e.getMessage());
		}
		ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> response = new ResponseEntity<JsonResponse<List<RestPrescriptionModel>>>(
				jsonResponse, HttpStatus.OK);
	   	logger.info("Method in Dao: viewPrescriptionMedicineDetails ends");

		return response;
	
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewPrescriptionTestDetails(String uid, String id, String date, String appno) {
		logger.info("Method in Dao: viewPrescriptionTestDetails starts");
		JsonResponse<List<RestPrescriptionModel>> jsonResponse = new JsonResponse<List<RestPrescriptionModel>>();
		List<RestPrescriptionModel> prescriptionTestList = new ArrayList<RestPrescriptionModel>();
	   	try {
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("patient_prescription_testlist_details")
					.setParameter("userId", uid).setParameter("dr_id", id).setParameter("prescr_date", date)
					.setParameter("appno", appno).getResultList();
			for (Object[] m : x) {
				
				RestPrescriptionModel prescriptionMedicineModel = new RestPrescriptionModel(m[0], m[1], m[2]);
				prescriptionTestList.add(prescriptionMedicineModel);
			}
			if (prescriptionTestList.size() > 0) {
				Util.setJsonResponse(jsonResponse, prescriptionTestList, ResponseStatus.success, ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, prescriptionTestList, ResponseStatus.failed,ApiResponseMessage.NO_DATA_FOUND);
			}
			
			
			logger.info("viewPrescriptionTestDetails: "+prescriptionTestList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPrescriptionTestDetails: "+e.getMessage());
		}
		ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> response = new ResponseEntity<JsonResponse<List<RestPrescriptionModel>>>(
				jsonResponse, HttpStatus.OK);
	   	logger.info("Method in Dao: viewPrescriptionTestDetails ends");

		return response;
	}

}


