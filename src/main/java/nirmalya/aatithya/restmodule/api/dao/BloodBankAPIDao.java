package nirmalya.aatithya.restmodule.api.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.model.APIDoctorMonthlyOverviewModel;
import nirmalya.aatithya.restmodule.api.model.BloodBankAPIModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.util.StringUtil;
@Repository
public class BloodBankAPIDao {
	@Autowired
	EntityManager em;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(BloodBankAPIDao.class);
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> bloodbankOrgList() {
		logger.info("Method : bloodbankOrgList Dao starts");

		List<DropDownModel> orgList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_bloodbank_org_list_api").getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				orgList.add(dropDownModel);
			}
			jsonResponse.setBody(orgList);
			jsonResponse.setCode("success");
			jsonResponse.setMessage("Data Fetched Successfully");
		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<DropDownModel>>> response = new ResponseEntity<JsonResponse<List<DropDownModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : bloodbankOrgList Dao ends");

		return response;
	}
	/************************************** OrerId creation **************************************/
	public static String generateRandom(int length) {
		Random random = new Random();
		char[] digits = new char[length];
		digits[0] = (char) (random.nextInt(9) + '1');
		for (int i = 1; i < length; i++) {
			digits[i] = (char) (random.nextInt(10) + '0');
		}
		return new String(digits);
	}
	
	
	
	// Add Ambulance Details
		@SuppressWarnings({ "unchecked", "unused" })
		public ResponseEntity<JsonResponse<Object>> postBloodbankList(BloodBankAPIModel data) {
			logger.info("Method : postBloodbankList Dao starts");

			JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
			Boolean validation = true;
			String date = null;

			if (data.getBloodBankId() == null || data.getBloodBankId() == "") {
				validation = false;
				jsonResponse.setMessage("Blood Bank Name Required");
			}
			
			if (data.getBookedDate() != null && data.getBookedDate() != "") {
				date = DateFormatter.getStringDateNew(data.getBookedDate());
			}
			long nowTime = new Date().getTime();
			String orderid = "ORDR" + generateRandom(5)  + nowTime;
			
			// Ambulance details list
			int status = 7;
			String bloodBankDetails = "(" + data.getBloodBankId() + ",'" + data.getBloodGrId() + "','" + date + "','"+ orderid + "','" + status + "','" +
			data.getPatientNote() + "','"+ data.getPatientId()+ "')";

			System.out.println("bloodBankDetails::" + bloodBankDetails);
			if (validation) {
				System.out.println("bloodBankDetails::");

				try {
					List<Object[]> x = em.createNamedStoredProcedureQuery("post_bloodbank_details_api")
							.setParameter("bloodBankDetails", bloodBankDetails).getResultList(); 
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Requested Successfully");

				} catch (Exception e) {
					e.printStackTrace();
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Something went wrong.");
				}
			}
			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);

			logger.info("Method : postBloodbankList Dao ends");
			return response;
		}
		
		
		// Get patient blood bank details
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> getPatientBloodBankList(String userid) {
			logger.info("Method : getPatientAmbulanceList Dao starts");

			List<BloodBankAPIModel> patientBloodBankDetails = new ArrayList<BloodBankAPIModel>();
			JsonResponse<List<BloodBankAPIModel>> jsonResponse = new JsonResponse<List<BloodBankAPIModel>>();
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("get_patient_bloodbank_details_api")
						.setParameter("userid", userid).getResultList();
				for (Object[] m : x) {

					BloodBankAPIModel dropDownModel = new BloodBankAPIModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7],
							m[8],m[9]);
					patientBloodBankDetails.add(dropDownModel);
				}
				jsonResponse.setBody(patientBloodBankDetails);

				if (patientBloodBankDetails.size() > 0) {
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Data Fetched Successfully");
				} else {
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Data not found");
				}

			} catch (Exception e) {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(e.getMessage());
			}
			ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> response = new ResponseEntity<JsonResponse<List<BloodBankAPIModel>>>(
					jsonResponse, HttpStatus.OK);
			logger.info("Method : getPatientAmbulanceList Dao ends");
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> bloodbankActionList(String userid, String status) {
			logger.info("Method : ambulanceActionList Dao starts");

			List<BloodBankAPIModel> patientDetails = new ArrayList<BloodBankAPIModel>();
			JsonResponse<List<BloodBankAPIModel>> jsonResponse = new JsonResponse<List<BloodBankAPIModel>>();
			try {
				
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_patient_bloodbank_request_list")
						.setParameter("uid", userid).setParameter("pstatus", status).getResultList();
				for (Object[] m : x) {
					String appstatus = null;
						if (m[2] != null) {
							if (m[2].toString().contentEquals("7")) {
								appstatus = "Requested";
							}
							if (m[2].toString().contentEquals("2")) {
								appstatus = "Accepted";
							}
							if (m[2].toString().contentEquals("4")) {
								appstatus = "Rejected";
							}
						}	

					BloodBankAPIModel dropDownModel = new BloodBankAPIModel(m[0], m[1],appstatus, m[3], m[4],m[5],m[6],m[7],m[8],m[9]);
					patientDetails.add(dropDownModel);
					System.out.println(patientDetails+"patientDetails");
				}
				jsonResponse.setBody(patientDetails);

				if (patientDetails.size() > 0) {
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Data Fetched Successfully");
				} else {
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Data not found");
				}

			} catch (Exception e) {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(e.getMessage());
			}
			ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> response = new ResponseEntity<JsonResponse<List<BloodBankAPIModel>>>(
					jsonResponse, HttpStatus.OK);
			logger.info("Method : ambulanceActionList Dao ends");
			return response;
		}



		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<Object>> changeBloodbankStatus(String orderid, String status) {
			logger.info("Method : changeBloodbankStatus DAO starts");

			JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

			Boolean validity = true;

			if (validity) {
				try {

					List<Object[]> x = em.createNamedStoredProcedureQuery("change_bloodbank_status")
							.setParameter("orderid", orderid).setParameter("status", status).getResultList();
				
					jsonResponse.setBody(x.get(0));
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Status Changed Successfully");
				} catch (Exception e) {
					e.printStackTrace();
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Something went wrong.");
				}
			}

			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);
			logger.info("Method : changeBloodbankStatus DAO ends");
			return response;
		}
		
		
		// Get Doctor monthly overview list
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<APIDoctorMonthlyOverviewModel>> getBldbnkMyMonthlyOverviewListDao(String bldbnkid,String fromdate,String todate) {
			logger.info("Method : getBldbnkMyMonthlyOverviewListDao Dao starts");

			JsonResponse<APIDoctorMonthlyOverviewModel> jsonResponse = new JsonResponse<APIDoctorMonthlyOverviewModel>();
			try {
				
				if(!StringUtil.isNull(fromdate)) {
					fromdate = DateFormatter.getStringDate(fromdate);
				}
				if(!StringUtil.isNull(todate)) {
					todate = DateFormatter.getStringDate(todate);
				}

				List<Object[]> x = em.createNamedStoredProcedureQuery("get_bldbnk_monthlyoverview_api")
						.setParameter("bldbnkid", bldbnkid)
						.setParameter("fromdate", fromdate)
						.setParameter("todate", todate).getResultList();
				for (Object[] m : x) {

					APIDoctorMonthlyOverviewModel dropDownModel = new APIDoctorMonthlyOverviewModel(m[0], m[1], m[2], m[3],
							m[4]);
					jsonResponse.setBody(dropDownModel);
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Data Fetched Successfully");
				}

			} catch (Exception e) {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(e.getMessage());

			}
			ResponseEntity<JsonResponse<APIDoctorMonthlyOverviewModel>> response = new ResponseEntity<JsonResponse<APIDoctorMonthlyOverviewModel>>(
					jsonResponse, HttpStatus.OK);
			logger.info("Method : getBldbnkMyMonthlyOverviewListDao Dao ends");
			return response;
		}
		

		// Get doctor monthly patient details
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<APIDoctorMonthlyOverviewModel>>> getbldbnkMonthlyOverviewByStatusDao(
				String bldbnkid, String status, String frmdt, String todt) {
			logger.info("Method : getDoctorMonthlyOverviewByStatusDao Dao starts");

			List<APIDoctorMonthlyOverviewModel> patientMonthlyDetails = new ArrayList<APIDoctorMonthlyOverviewModel>();
			JsonResponse<List<APIDoctorMonthlyOverviewModel>> jsonResponse = new JsonResponse<List<APIDoctorMonthlyOverviewModel>>();

			if (frmdt != null && frmdt != "") {
				frmdt = DateFormatter.getStringDate(frmdt);
			}

			if (todt != null && todt != "") {
				todt = DateFormatter.getStringDate(todt);
			}

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("get_bldbnkmonthlyoverview_bystatus_list")
						.setParameter("bldbnkid", bldbnkid).setParameter("apptstatus", status).setParameter("frmdt", frmdt)
						.setParameter("todt", todt).getResultList();

				for (Object[] m : x) {

					APIDoctorMonthlyOverviewModel dropDownModel = new APIDoctorMonthlyOverviewModel(m[0], m[1], m[2]);
					patientMonthlyDetails.add(dropDownModel);
				}
				jsonResponse.setBody(patientMonthlyDetails);

				if (patientMonthlyDetails.size() > 0) {
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Data Fetched Successfully");
				} else {
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Data not found");
				}

			} catch (Exception e) {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(e.getMessage());
			}
			ResponseEntity<JsonResponse<List<APIDoctorMonthlyOverviewModel>>> response = new ResponseEntity<JsonResponse<List<APIDoctorMonthlyOverviewModel>>>(
					jsonResponse, HttpStatus.OK);
			logger.info("Method : getDoctorMonthlyOverviewByStatusDao Dao ends");
			return response;
		}

}
