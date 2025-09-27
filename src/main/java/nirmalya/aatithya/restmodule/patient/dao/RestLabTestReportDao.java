package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.model.APIAiplNadiModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.patient.model.RestPatientTestNameModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.Util;
import nirmalya.aatithya.restmodule.patient.model.RestLabTestReportModel;

@Repository
public class RestLabTestReportDao {
	Logger logger = LoggerFactory.getLogger(RestLabTestReportDao.class);

	@Autowired
	ServerDao serverDao;

	@Autowired
	EntityManager em;
	
	@Autowired
	EnvironmentVaribles env;

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLabTestReportModel>> getPatientTestDetails(String id) {
		logger.info("Method : getPatientTestDetails starts");
		List<RestLabTestReportModel> patientdetails = new ArrayList<RestLabTestReportModel>();
		
		JsonResponse<List<RestLabTestReportModel>> resp = new JsonResponse<List<RestLabTestReportModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_details")
					.setParameter("patientid", id).getResultList();

			for (Object[] m : x) {

				Object TODATE = null;
				if (m[6] != null) {
					TODATE = m[6].toString();
				}

				RestLabTestReportModel reqEdit = new RestLabTestReportModel(m[0], m[1], m[2], m[3], m[4], m[5], TODATE,
						m[7],null,null,null,null);
				patientdetails.add(reqEdit);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
			if (patientdetails != null) {
				List<RestPatientTestNameModel> testgroups = new ArrayList<RestPatientTestNameModel>();
				String patientName = patientdetails.get(0).getPatientId();
	
				try {
	
					List<Object[]> x1 = em.createNamedStoredProcedureQuery("user_patient_test_names")
							.setParameter("username", patientName).getResultList();
					for (Object[] m : x1) {
	
						RestPatientTestNameModel dctrPriscription = new RestPatientTestNameModel(m[0], m[1]);
						testgroups.add(dctrPriscription);
					}
	
				} catch (Exception e) {
					e.printStackTrace();
				}
				//System.out.println("testgroups" + testgroups);
				for (RestPatientTestNameModel m : testgroups) {
					List<DropDownModel> testnames = new ArrayList<DropDownModel>();
					String groupname = m.getTestGroupName();
					try {
	
						List<Object[]> x2 = em.createNamedStoredProcedureQuery("user_patient_test_names_groupby")
								.setParameter("groupname", groupname)
								.setParameter("username", patientName).getResultList();
						for (Object[] n : x2) {
	
							DropDownModel dctrPriscription = new DropDownModel(n[0], n[1],n[2]);
							testnames.add(dctrPriscription);
						}
	
					} catch (Exception e) {
						e.printStackTrace();
					}
					//System.out.println("testgroups" + testnames);
					m.setTestlist(testnames);
				}
				//System.out.println("testgroups" + testgroups);
				patientdetails.get(0).setTestgroup(testgroups);
			}
			
		
		resp.setBody(patientdetails);
		logger.info("Method : getPatientTestDetails ends");

		return resp;
	}
	/******************************   Test Report   Download  ***************************/
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLabTestReportModel>> getTestTetailssDao(String id,String id2) {
		logger.info("Method : getTestTetailssDao starts");
		List<RestLabTestReportModel> patienttestdetails = new ArrayList<RestLabTestReportModel>();
		System.out.println("id===="+id);
		System.out.println("date===="+id2);
		JsonResponse<List<RestLabTestReportModel>> resp = new JsonResponse<List<RestLabTestReportModel>>();

		try {
			
			if(id2 != null && id2 != "") {
				id2 = DateFormatter.getStringDate(id2);
			}
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_details_download")
					.setParameter("patientid", id).setParameter("testdate", id2).getResultList();

			for (Object[] m : x) {

				Object TODATE = null;
				if (m[6] != null) {
					TODATE = m[6].toString();
				}
				System.out.println("hiiiiiiii");
				RestLabTestReportModel reqEdit = new RestLabTestReportModel(m[0], m[1], m[2], m[3], m[4], m[5], TODATE,
						m[7],m[8],m[9],m[10],m[11]);
				System.out.println("reqEdit"+reqEdit);
				patienttestdetails.add(reqEdit);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(patienttestdetails);
			if (patienttestdetails.isEmpty()==false) {
				List<RestPatientTestNameModel> testgroups = new ArrayList<RestPatientTestNameModel>();
				String patientName = patienttestdetails.get(0).getPatientId();
				
				System.out.println(patientName);
				System.out.println(id2);
				
	
				try {
	
					List<Object[]> x1 = em.createNamedStoredProcedureQuery("user_patient_test_names_pdf")
							.setParameter("username", patientName)
							.setParameter("testdate", id2).getResultList();
					for (Object[] m : x1) {
	
						RestPatientTestNameModel dctrPriscription = new RestPatientTestNameModel(m[0], m[1]);
						testgroups.add(dctrPriscription);
					}
					System.out.println("testgroups"+testgroups);
				} catch (Exception e) {
					e.printStackTrace();
				}
				//System.out.println("testgroups" + testgroups);
				for (RestPatientTestNameModel m : testgroups) {
					List<DropDownModel> testnames = new ArrayList<DropDownModel>();
					String groupname = m.getTestGroupName();
					try {
	
						List<Object[]> x2 = em.createNamedStoredProcedureQuery("user_patient_test_names_groupby_pdf")
								.setParameter("groupname", groupname)
								.setParameter("username", patientName)
								.setParameter("testdate", id2).getResultList();
						for (Object[] n : x2) {
	
							DropDownModel dctrPriscription = new DropDownModel(n[0], n[1],n[2],n[3],null);
							testnames.add(dctrPriscription);
						}
	
					} catch (Exception e) {
						e.printStackTrace();
					}
					//System.out.println("testgroups" + testnames);
					m.setTestlist(testnames);
				}
				//System.out.println("testgroups" + testgroups);
				patienttestdetails.get(0).setTestgroup(testgroups);
			}
		resp.setBody(patienttestdetails);
		System.out.println("DaOOOOO================"+resp);
		logger.info("Method : getTestTetailssDao ends");

		return resp;
	}
	public JsonResponse<List<RestLabTestReportModel>> getPatientDetailsTest(String id) {
		logger.info("Method : getPatientTestDetails starts");
		List<RestLabTestReportModel> patientdetails = new ArrayList<RestLabTestReportModel>();
		
		JsonResponse<List<RestLabTestReportModel>> resp = new JsonResponse<List<RestLabTestReportModel>>();

		try {
			@SuppressWarnings("unchecked")
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_details_test_reeport")
					.setParameter("patientid", id).getResultList();

			for (Object[] m : x) {

				Object TODATE = null;
				if (m[4] != null) {
					TODATE = m[4].toString();
				}

				RestLabTestReportModel reqEdit = new RestLabTestReportModel(m[0], m[1], m[2],m[3], TODATE,m[5],m[6]);
				patientdetails.add(reqEdit);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
			
		
		resp.setBody(patientdetails);
		logger.info("Method : getPatientTestDetails ends"+resp);

		return resp;
	}
	@SuppressWarnings("unchecked")
	public JsonResponse<APIAiplNadiModel> getNadiDetails(String id, String id2) {

		logger.info("Method : getNadiDetails Dao starts");
		List<APIAiplNadiModel> IssueNote = new ArrayList<APIAiplNadiModel>();
		JsonResponse<APIAiplNadiModel> resp = new JsonResponse<APIAiplNadiModel>();

		if (id2 != null && id2 != "") {
			id2 = DateFormatter.getStringDate(id2);
		}
		logger.info("date==" + id2 + "idd-----" + id);

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_nadi_details").setParameter("p_userid", id)
					.setParameter("crtDt", id2).getResultList();

			// String fileName = null;
			for (Object[] m : x) {

				Object TODATE = null;
				if (m[14] != null) {
					TODATE = m[14].toString();
				}

				Object TOTIME = null;
				if (m[21] != null) {
					TOTIME = m[21].toString();
				}

				APIAiplNadiModel item = new APIAiplNadiModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], m[9],
						m[10], m[11], m[12], m[13], TODATE, m[15], m[16], m[17], m[18], m[19], m[20], TOTIME, m[22],
						m[23], m[24], m[25], m[26], m[27], m[28], m[29], m[30], m[31], m[32], m[33], m[34], m[35],
						m[36], m[37], m[38], m[39], m[40], m[41], m[42], m[43], m[44], m[45], m[46], m[47], m[48],
						m[49], m[50], m[51], m[52], m[53], m[54], m[55], m[56], m[57], m[58], m[59], m[60], m[61],
						m[62], m[63], m[64], m[65], m[66], m[67], m[68], m[69],null,null);
				IssueNote.add(item);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		APIAiplNadiModel ayurthmTestReportModel = IssueNote.get(0);

		resp.setBody(ayurthmTestReportModel);
		if (resp.getBody() != null) {
			resp.setCode("Success");
			resp.setMessage("Data Fetched Successfully");

		} else {

			resp.setCode("Failed");
			resp.setMessage("Data Not found");
		}

		System.out.println("Resp====" + resp);

		logger.info("Method : getNadiDetails Dao ends" + resp);
		return resp;

	}
	public  ResponseEntity<JsonResponse<List<SpiroTestModel>>> getTestReportSpiro(String userid) {
		logger.info("Method : getPatientTestDetails starts");
		SpiroTestModel IssueNote = new SpiroTestModel();

		JsonResponse<List<SpiroTestModel>> resp = new JsonResponse<List<SpiroTestModel>>();
		List<SpiroTestModel> spirodetails = new ArrayList<SpiroTestModel>();

		try {
			@SuppressWarnings("unchecked")
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_spiro_details").setParameter("p_userid", userid)
					.getResultList();

			// String fileName = null;
			for (Object m : x) {
				logger.info("mmmm" + m);

				String docImg = null;
				if (m != null && m != "" && m != " " && !m.toString().equals(" ") && !m.toString().equals(null)
						&& !m.toString().equals("")) {
					docImg = env.getWebURL() + "document/spiro/" + m.toString();
				} else {
					docImg = "";
				}

				SpiroTestModel item = new SpiroTestModel(docImg);
				logger.info("imggg" + docImg);
				spirodetails.add(item);
			}
			if (spirodetails.size() > 0) {
				Util.setJsonResponse(resp, spirodetails, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
			}

		} catch (Exception e) {
			Util.setJsonResponse(resp, null, ResponseStatus.failed, e.getMessage());
		}
		

		ResponseEntity<JsonResponse<List<SpiroTestModel>>> response = new ResponseEntity<JsonResponse<List<SpiroTestModel>>>(
				resp, HttpStatus.OK);
		logger.info("Method : getNewsMediaDetailsDao Dao ends");
		logger.info("@@@@@@@@@@@",response);
		return response;

	}
	public ResponseEntity<JsonResponse<List<SpiroTestModel>>> getBRScanreport(String id) {
		logger.info("Method : getBRScanreport starts");
		SpiroTestModel IssueNote = new SpiroTestModel();

		JsonResponse<List<SpiroTestModel>> resp = new JsonResponse<List<SpiroTestModel>>();
		List<SpiroTestModel> spirodetails = new ArrayList<SpiroTestModel>();

		try {
			@SuppressWarnings("unchecked")
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_brscan_details").setParameter("p_userid", id)
					.getResultList();

			// String fileName = null;
			for (Object[] m : x) {
				logger.info("mmmm" + m);

				String docImg = null;
				if (m[1] != null && m[1] != "" && m[1] != " " && !m[1].toString().equals(" ") && !m[1].toString().equals(null)
						&& !m[1].toString().equals("")) {
					docImg = env.getWebURL() + "document/brscan/" + m.toString();
				} else {
					docImg = "";
				}

				SpiroTestModel item = new SpiroTestModel(m[0] , docImg);
				logger.info("imggg" + docImg);
				spirodetails.add(item);
			}
			if (spirodetails.size() > 0) {
				Util.setJsonResponse(resp, spirodetails, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
			}

		} catch (Exception e) {
			Util.setJsonResponse(resp, null, ResponseStatus.failed, e.getMessage());
		}
		

		ResponseEntity<JsonResponse<List<SpiroTestModel>>> response = new ResponseEntity<JsonResponse<List<SpiroTestModel>>>(
				resp, HttpStatus.OK);
		logger.info("Method : getBRScanreport Dao ends");
		logger.info("@@@@@@@@@@@",response);
		return response;
	}
}
