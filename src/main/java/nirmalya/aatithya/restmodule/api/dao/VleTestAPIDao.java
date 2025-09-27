package nirmalya.aatithya.restmodule.api.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;
import nirmalya.aatithya.restmodule.api.model.APIPharmacyOrderModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentModel;
import nirmalya.aatithya.restmodule.api.model.MedicalDataUploadModel;
import nirmalya.aatithya.restmodule.api.model.RestVenderApiTestModel;
import nirmalya.aatithya.restmodule.api.model.TestModel;
import nirmalya.aatithya.restmodule.api.model.VleTestAPIModel;
import nirmalya.aatithya.restmodule.api.model.VleTestNameDocumentModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.vlelab.model.RestPackageListModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;
import nirmalya.aatithya.restmodule.patient.model.RestDoctorPrescriptionDetailsModel;
//import nirmalya.aatithya.restmodule.demo.dao.RestInvestmentDeclarationModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicalUploadModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicationModel;

@Repository
public class VleTestAPIDao {
	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	PasswordEncoder passEncoder;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(PharmacyRestAPIDao.class);

	@SuppressWarnings("unchecked")

	public JsonResponse<List<VleTestAPIModel>> viewVleVenderTestListDao(String patientId, String date, String time) {

		logger.info("Method in Dao: viewVleVenderTestList Dao starts");

		List<VleTestAPIModel> orderList = new ArrayList<VleTestAPIModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("view_vlevendelist").getResultList();
			for (Object m : x) {

				VleTestAPIModel reqEdit = new VleTestAPIModel(null, null, null, null, null, null, null, m);
				orderList.add(reqEdit);

				System.out.println("VendorData" + reqEdit);
			}
			/*
			 * Object vleId, Object patientId, Object testId, Object testName, Object
			 * status, Object venderId, Object venderName
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (orderList != null) {
			System.out.println("orderList" + orderList);
			for (VleTestAPIModel a : orderList) {
				List<RestVenderApiTestModel> vendorList = new ArrayList<RestVenderApiTestModel>();
				try {

					/*
					 * if (date != null && date != "") { date =
					 * DateFormatter.getStringDateNew(date); }
					 */
					logger.info("patientId" + patientId);
					logger.info("time" + date);
					logger.info("time" + time);
					logger.info("vendor()" + a.getType());
					System.out.println("VenderId" + a.getType());
					List<Object[]> x1 = em.createNamedStoredProcedureQuery("view_vlevender_testlist")
							.setParameter("bookingId", patientId).setParameter("date", date).setParameter("time", time)
							.setParameter("vendorId", a.getType()).getResultList();
					for (Object[] m : x1) {

						RestVenderApiTestModel restVenderApiTestModel = new RestVenderApiTestModel(m[0], m[1], m[2],
								m[3], m[4], m[5], m[6],m[7],m[8],m[9]);

						vendorList.add(restVenderApiTestModel);
						logger.info("restVenderApiTestModel"+restVenderApiTestModel);			}

				} catch (Exception e) {
					e.printStackTrace();
				}

				a.setGetvendertestLists(vendorList);
			}
		}

		JsonResponse<List<VleTestAPIModel>> resp = new JsonResponse<List<VleTestAPIModel>>();
		resp.setBody(orderList);

		/*
		 * if (resp.) { resp.setCode("success");
		 * resp.setMessage("Data Fetched Successfully"); } else {
		 * resp.setCode("failed"); resp.setMessage("No Data Found"); }
		 */

		resp.setCode("success");
		resp.setMessage("Data Fetched Successfully");
		logger.info("Method in Dao: viewVleVenderTestList Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<VleTestAPIModel>> getAllLabRegdListViewDao(String id) {

		logger.info("Method : getAllLabRegdListView Dao starts");
		List<VleTestAPIModel> purchaseOrder = new ArrayList<VleTestAPIModel>();
		JsonResponse<List<VleTestAPIModel>> resp = new JsonResponse<List<VleTestAPIModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("lab_regd_patient_list")
					.setParameter("p_enteredby", id).getResultList();
			for (Object[] m : x) {
				VleTestAPIModel so = new VleTestAPIModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], m[9],
						m[10], m[11], m[12]);

				purchaseOrder.add(so);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);

		resp.setCode("success");
		resp.setMessage("Data Fetched Successfully");
		logger.info("Method : getAllLabRegdListView Dao ends" + resp);

		return resp;

	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getAllLabMedtelTestsDao(String id, String date, String time) {

		logger.info("Method : getAllLabMedtelTests Dao starts");
		List<DropDownModel> purchaseOrder = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vlelab_medtel_test_name").setParameter("pid", id)
					.setParameter("datee", date).setParameter("timee", time).getResultList();
			for (Object[] m : x) {
				DropDownModel so = new DropDownModel(m[0], m[1]);

				purchaseOrder.add(so);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);

		resp.setCode("success");
		resp.setMessage("Data Fetched Successfully");
		logger.info("Method : getAllLabMedtelTests Dao ends" + resp);

		return resp;

	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getAllvlelabDateTimeListsDao(String id, String idd) {

		logger.info("Method : getAllvlelabDateTimeLists Dao starts");
		List<DropDownModel> writzo = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		System.out.println("====>>>>" + id);
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_vlelab_date_time_lists")
					.setParameter("datee", id).setParameter("idd", idd).getResultList();
			for (Object[] m : x) {

				DropDownModel ro = new DropDownModel(m[0], m[1]);
				writzo.add(ro);
				resp.setBody(writzo);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("writzoPdfList" + resp);
		logger.info("Method : getAllvlelabDateTimeLists Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	public ResponseEntity<JsonResponse<Object>> posttestnamedocumentupload(VleTestNameDocumentModel data) {
		logger.info("Method : posttestnamedocumentupload Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		Boolean validation = true;
		String docdate = null;

		if (StringUtil.isNull(data.getPatientId())) {
			validation = false;
			jsonResponse.setMessage("Patient id Required");
		}

		// DataUpload Details list
		String dataUploadDetails = "('" + data.getPatientId() + "','" + data.getDocName() + "','" + data.getFileName()
				+ "','" + data.getTestCode() + "','" + data.getTestName() + "')";

		if (validation) {

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("post_testname_document_dataupload_api")
						.setParameter("dataUploaddetails", dataUploadDetails).getResultList();
				Util.setJsonResponse(jsonResponse, data.getPatientId(), ResponseStatus.success,
						ApiResponseMessage.UPLOADED_SUCCESSFULLY);

			} catch (Exception e) {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());

			}

		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : posttestnamedocumentupload Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> vlelabAppointmentlistDao(String labid) {
		logger.info("Method : vlelabAppointmentlist Dao starts");

		logger.info("labid" + labid);

		List<AppointmentModel> countryList = new ArrayList<AppointmentModel>();
		JsonResponse<List<AppointmentModel>> jsonResponse = new JsonResponse<List<AppointmentModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_vlelab_appointmentlist_apiscrntestdata")
					.setParameter("labid", labid).getResultList();
			for (Object[] m : x) {

				String gender = null;
				if (m[4] != null) {
					if (m[4].toString().contentEquals("1")) {
						gender = "Male";
					} else if (m[4].toString().contentEquals("2")) {
						gender = "Female";
					} else {
						gender = "Others";
					}
				}

				String appStatusName = null;
				if (m[8] != null) {
					if (m[8].toString().contentEquals("0")) {
						appStatusName = "Booked";
					} else if (m[8].toString().contentEquals("1")) {
						appStatusName = "In Progress";
					} else {
						appStatusName = "Completed";
					}
				}

				AppointmentModel dropDownModel = new AppointmentModel(m[0], m[1], m[2], m[3], gender, m[5], m[6], m[7],
						m[8], appStatusName, null);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				Util.setJsonResponse(jsonResponse, countryList, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.NO_DATA_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
		}
		ResponseEntity<JsonResponse<List<AppointmentModel>>> response = new ResponseEntity<JsonResponse<List<AppointmentModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : vlelabAppointmentlist Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addstatusbirlaDao(VleTestAPIModel vleTestAPIModel) {
		logger.info("Method : addstatusbirla Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		
		String[] tokens = vleTestAPIModel.getTestName().split("@");

		for (String s : tokens) {
			logger.info("testname====== "+s);
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("birla_status_add")
						.setParameter("p_pid", vleTestAPIModel.getPatientId()).setParameter("p_date", vleTestAPIModel.getDate())
						.setParameter("p_time", vleTestAPIModel.getTime()).setParameter("p_testname", s)
						.getResultList();

			} catch (Exception e) {
				logger.info("addSchemeToVle: " + e);
				try {
					String[] err = serverDao.errorProcedureCall(e);

					resp.setCode(err[0]);
					resp.setMessage(err[1]);

				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		}
		resp.setCode("success");
		resp.setMessage("Test Posted Successfully");
		logger.info("Method : addstatusbirla Dao ends" + resp);

		return resp;
	}

	//update height weight
	
	/*
	 * @SuppressWarnings("unchecked") public ResponseEntity<JsonResponse<Object>>
	 * updateheightweightDao(VleTestAPIModel data) {
	 * logger.info("Method : updateheightweight DAO starts");
	 * 
	 * JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
	 * 
	 * 
	 * 
	 * 
	 * try { logger.info("id" + data.getPatientId()); List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("update_height_weight")
	 * .setParameter("p_pid", data.getPatientId()) .setParameter("p_height",
	 * data.getHeight()).setParameter("p_weight", data.getWeight())
	 * .setParameter("p_dob", data.getDob()) .setParameter("p_age", data.getAge())
	 * 
	 * 
	 * .getResultList(); jsonResponse.setBody(x.get(0)); //
	 * logger.info("return"+x.get(0)[1].toString());
	 * jsonResponse.setCode("success");
	 * jsonResponse.setMessage("Updated  Successfully"); } catch (Exception e) {
	 * e.printStackTrace(); jsonResponse.setCode("failed");
	 * jsonResponse.setMessage("Something went wrong."); }
	 * 
	 * 
	 * ResponseEntity<JsonResponse<Object>> response = new
	 * ResponseEntity<JsonResponse<Object>>(jsonResponse, HttpStatus.OK);
	 * 
	 * logger.info("Method : updateheightweight DAO ends"); return response; }
	 */

	
	
}
