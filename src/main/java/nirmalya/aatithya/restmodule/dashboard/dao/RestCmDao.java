package nirmalya.aatithya.restmodule.dashboard.dao;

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
import nirmalya.aatithya.restmodule.common.utils.DashBoardPieChartModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.dao.DmDashboardDao;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@Repository
public class RestCmDao {
	Logger logger = LoggerFactory.getLogger(DmDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardGenderWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : viewdmDashboardCount starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_genderwise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(m[0], m[1], null, null, null, null,
						null, m[2]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : viewdmDashboardCount ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardAreaWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : viewdmDashboardCount starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_areawise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, m[0], null, null, null,
						null, m[1]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardAgeWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_agewise_healthcheckup")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {

				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardDiseaseMaleFemaleWisePatientno(
			String stateId, String date, String type) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_genderwise_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], null, null, m[1], null,
						null, m[2]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardRiskWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : cmDashboardTestWisePatientno starts");

		CMDashboardGraphicalModel req = new CMDashboardGraphicalModel();
		JsonResponse<CMDashboardGraphicalModel> resp = new JsonResponse<CMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_riskwise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, null, null,
						m[0], m[1]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : cmDashboardRiskWisePatientno ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardPhcWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : cmDashboardTestWisePatientno starts");

		CMDashboardGraphicalModel req = new CMDashboardGraphicalModel();
		JsonResponse<CMDashboardGraphicalModel> resp = new JsonResponse<CMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_phcwise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, null, m[0],
						m[1], m[2]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : cmDashboardRiskWisePatientno ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardDieaseWisePatientno(String stateId,
			String date, String type) {
		logger.info("Method : cmDashboardDieaseWisePatientno starts");

		CMDashboardGraphicalModel req = new CMDashboardGraphicalModel();
		JsonResponse<CMDashboardGraphicalModel> resp = new JsonResponse<CMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_dieaseswise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : cmDashboardDieaseWisePatientno ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardpercentageDieaseWisePatientno(
			String stateId, String date, String type) {
		logger.info("Method : cmDashboardpercentageDieaseWisePatientno starts");

		CMDashboardGraphicalModel req = new CMDashboardGraphicalModel();
		JsonResponse<CMDashboardGraphicalModel> resp = new JsonResponse<CMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_percentagedieaseswise_patientno")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req = reqemp;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : cmDashboardDieaseWisePatientno ends");
		return response;
	}

	// Total Health Checkup Status
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> totalHealthCheckup(String stateId, String date,
			String type) {
		logger.info("Method : totalHealthCheckup starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_checkup_status")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {

				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], null, null, m[1], null,
						null, m[2]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : totalHealthCheckup ends");
		return response;
	}

	// Area Wise Total Health Checkup Drill down Dao

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHlthChkStatusDrkdwn(String stateId,
			String value, String gender1) {
		logger.info("Method : getHlthChkStatusDrkdwn starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_hlthchkup_status_drilldown")
					.setParameter("stateId", stateId).setParameter("value", value).setParameter("gender1", gender1)
					.getResultList();

			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], null, null, null, null,
						m[1], m[2]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getHlthChkStatusDrkdwn ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<CMDashboardGraphicalModel>> getHlthChkStatusDiseasewisedrilldwn(String state,
			String value1, String value2) {
		
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();

		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_hlthchkup_diseasewise_drilldown")
					.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
					.getResultList();

			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], m[2], null, null,
						null, null);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn ends");
		return resp;
	}

	/*
	 * Total Health Checkup Status Ag grid
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> healthChkupStatusagGrid(String state, String value1,
			String value2) {
		logger.info("Method : healthChkupStatusagGrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_hlthchkup_status_aggrid")
					.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
					.getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], m[4], null);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : healthChkupStatusagGrid ends");
		return resp;
	}

	// High Risk Data Location Wise
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskLocationWise(String stateId,
			String date, String type) {
		logger.info("Method : totalHealthCheckup starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_areawise_highrisk")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, null, m[0],
						m[1], m[2]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getHighRiskLocationWise ends");
		return response;
	}

	// Rest Disese wise total patient no DAo
	@SuppressWarnings("unchecked")
	public JsonResponse<List<CMDashboardGraphicalModel>> cmDashboardDieaseWisePatientnoDao(String state, String date,
			String type) {
		logger.info("Method : cmDashboardDieaseWisePatientno starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_diseasewise_total")
					.setParameter("stateId", state).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : cmDashboardDieaseWisePatientno ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardTreandingDisease(String stateId,
			String date, String type) {
		logger.info("Method : cmDashboardTreandingDisease starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_disease_trand")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : cmDashboardTreandingDisease ends");
		return response;
	}

	// count test details

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> countTestDetailsDao(String stateId, String date,
			String type) {
		logger.info("Method : countTestDetailsDao starts");
		CMDashboardGraphicalModel req = new CMDashboardGraphicalModel();
		JsonResponse<CMDashboardGraphicalModel> resp = new JsonResponse<CMDashboardGraphicalModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_count_test_details")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel countDetails = new CMDashboardGraphicalModel(m[0], m[1], m[2], m[3], m[4],
						m[5], m[6], m[7], null);
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : countTestDetailsDao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public List<RestCmDashboardModel> cmDashboardGetIdd(String id) {
		logger.info("Method : getCountryLists Dao starts");
		List<RestCmDashboardModel> cmDashboardGetIdd = new ArrayList<RestCmDashboardModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_get_idd").setParameter("cmid", id)
					.getResultList();
			for (Object[] m : x) {
				RestCmDashboardModel dropDownModel = new RestCmDashboardModel(m[0].toString(), m[1], m[2], m[3], null,
						null, null, m[4]);
				cmDashboardGetIdd.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getCountryLists Dao ends");

		return cmDashboardGetIdd;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> countTestDisease(String state) {

		logger.info("Method : countTestDisease starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_disease_list")
					.setParameter("state", state).getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1], null, null, null);
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : countTestDisease ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<CMDashboardGraphicalModel>> getDiseaseBodyAnalyser(String stateId, String diease) {
		logger.info("Method : getDiseaseBodyAnalyser starts");
		List<CMDashboardGraphicalModel> stateList = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_areawise_body_analyzer")
					.setParameter("stateId", stateId).setParameter("diease", diease).getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel dropDownModel = new CMDashboardGraphicalModel(null, m[0], m[1], m[2], null,
						m[3], null, null);
				stateList.add(dropDownModel);
			}
			resp.setBody(stateList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseBodyAnalyser ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBp(String stateId, String date,
			String type) {
		logger.info("Method : getTotalBp starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bp")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalBp ends");
		return response;
	}

	// Total Bmi
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmi(String stateId, String date,
			String type) {
		logger.info("Method : getTotalBmi starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bmi")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalBmi ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroid(String stateId, String date,
			String type) {
		logger.info("Method : getTotalThyroid starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_thyroid_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalThyroid ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDisease(String state, String date,
			String type) {
		logger.info("Method : getTotalLiverDisease starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_liver_disease")
					.setParameter("stateId", state).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalLiverDisease ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidney(String stateId, String date,
			String type) {
		logger.info("Method : getTotalKidney starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_kidney_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalKidney ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DashBoardPieChartModel>>> getTotalHeartDisease(String stateId, String date,
			String type) {
		logger.info("Method : getTotalHeartDisease starts");

		List<DashBoardPieChartModel> req = new ArrayList<DashBoardPieChartModel>();
		JsonResponse<List<DashBoardPieChartModel>> resp = new JsonResponse<List<DashBoardPieChartModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				DashBoardPieChartModel reqemp = new DashBoardPieChartModel(m[0], Integer.parseInt(m[1].toString()));
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DashBoardPieChartModel>>> response = new ResponseEntity<JsonResponse<List<DashBoardPieChartModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalHeartDisease ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCopronaryDisease(String stateId,
			String date, String type) {
		logger.info("Method : getTotalCopronaryDisease starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_coronary_heart_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalCopronaryDisease ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDisease(String stateId,
			String date, String type) {
		logger.info("Method : getTotalCardioVascularDisease starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_cardiovascular_heart_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalCardioVascularDisease ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalSugar(String stateId, String date,
			String type) {
		logger.info("Method : getTotalSugar starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_sugar_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				// String date1 = null;

				// date1 = DateFormatter.returnStringDateNew(m[0].toString());
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalSugar ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMyeloma(String stateId, String date,
			String type) {
		logger.info("Method : getTotalMyeloma starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_myeloma_disease")
					.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {
				// String date1 = null;

				// date1 = DateFormatter.returnStringDateNew(m[0].toString());
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalMyeloma ends");
		return response;
	}
	// Area Wise Total Health Checkup Drill down Dao
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAreaHlthChkDrkdwn(String stateId,
				String value) {
			logger.info("Method : getAreaHlthChkDrkdwn starts");
			List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
			JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_areawise_patientno_drilldown")
						.setParameter("stateId", stateId).setParameter("value", value).getResultList();
				for (Object[] m : x) {
					CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
							null, m[2]);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getAreaHlthChkDrkdwn ends");
			return response;
		}

		/*
		 * Area Wise Total Health Checkup Ag grid
		 *
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> arawiseHealthChkupagGrid(String state, String value1,
				String value2) {
			logger.info("Method : arawiseHealthChkupagGrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_areawise_patientno_aggrid")
						.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : arawiseHealthChkupagGrid ends");
			return resp;
		}
		// Age Wise Total Health Check-Up Drill down
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgeWiseTotalHealthDrkdwn(String stateId,
				String value) {
			logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");
			List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
			JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_age_wise_healthchkup_drilldown")
						.setParameter("stateId", stateId).setParameter("value", value).getResultList();
				for (Object[] m : x) {
					CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
							null, m[2]);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
		 	}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getAgeWiseTotalHealthDrkdwn ends");
			return response;
		}
		/*
		 * Total Health Checkup Status Ag grid
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getAgeWiseAggrid(String state, String value1,
				String value2) {
			logger.info("Method : getAgeWiseAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_agewise_status_aggrid")
						.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : agewiseHealthchkupAggrid ends");
			return resp;
		}
		/*
		 * Total Health Checkup Status Ag grid
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> agewiseHealthchkupAggrid(String state, String value1,
				String value2) {
			logger.info("Method : agewiseHealthchkupAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_hlthchkup_status_aggrid")
						.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], m[4], null);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : agewiseHealthchkupAggrid ends");
			return resp;
		}
		
		// High Risk Data Location Wise Drill down Dao
			@SuppressWarnings("unchecked")
			public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskDataDrilldown(String stateId,
					String value) {
				logger.info("Method : getHighRiskDataDrilldown starts");
				List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
				JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

				try {
					List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_highrisk_location_wise_drilldown")
							.setParameter("stateId", stateId).setParameter("value", value).getResultList();

					for (Object[] m : x) {
						CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
								null, m[2]);
						req.add(reqemp);
					}
					resp.setBody(req);
				} catch (Exception e) {
					e.printStackTrace();
				}

				HttpHeaders responseHeaders = new HttpHeaders();
				responseHeaders.set("MyResponseHeader", "MyValue");

				ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
						resp, responseHeaders, HttpStatus.CREATED);
				logger.info("Method : getHighRiskDataDrilldown ends");
				return response;
			}

			/*
			 * High Risk Data Location Wise Ag grid
			 *
			 */
			@SuppressWarnings("unchecked")
			public JsonResponse<List<RestCmDashboardModel>> getHighRiskAggrid(String state, String value1,
					String value2) {
				logger.info("Method : getHighRiskAggrid starts");
				List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

				JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

				try {
					List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_highriskdata_aggrid")
							.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
							.getResultList();

					for (Object[] m : x) {
						RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
						req.add(reqemp);
						resp.setBody(req);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
				logger.info("Method : getHighRiskAggrid ends");
				return resp;
			}
			
			// Test Wise Health Check-Up Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTestWiseHealthChkupDrilldown(String stateId,
							String value) {
						logger.info("Method : getTestWiseHealthChkupDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_testwise_health_checkup_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTestWiseHealthChkupDrilldown ends");
						return response;
					}

					/*
					 * Test Wise Health Check-Up Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTestWiseHealthChkupAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTestWiseHealthChkupAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_testwise_health_checkup_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTestWiseHealthChkupAggrid ends");
						return resp;
					}
					
					//  Top Trendind Disease Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTopTrendingDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTopTrendingDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_top_trending_disease_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTopTrendingDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Top Trendind Disease Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTopTrendingAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTopTrendingAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_top_trending_disease_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], null, null);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTopTrendingAggrid ends");
						return resp;
					}
					
					// Total BP Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBpDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalBpDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bp_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalBpDrilldown ends");
						return response;
					}

					/*
					 * Total BP Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalBpAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalBpAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bp_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalBpAggrid ends");
						return resp;
					}
					
					// Total Bmi Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmiDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalBmiDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bmi_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalBmiDrilldown ends");
						return response;
					}

					/*
					 * Total Bmi Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalBmiAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalBmiAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_bmi_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalBmiAggrid ends");
						return resp;
					}
					
					// Total Cardiovascular Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCoronaryDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_coronary_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalCoronaryDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Total Cardiovascular Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalCoronaryDiseaseAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalCoronaryDiseaseAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_coronary_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalCoronaryDiseaseAggrid ends");
						return resp;
					}
					// Total Cardiovascular Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalCardioVascularDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_cardiovascular_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalCardioVascularDrilldown ends");
						return response;
					}

					/*
					 * Total Cardiovascular Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalCardioVascularAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalCardioVascularAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_cardiovascular_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalCardioVascularAggrid ends");
						return resp;
					}
					
					// Total Heart Disease Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalHeartDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalHeartDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_disease_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalHeartDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Total Heart Disease Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalHeartDiseaseAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalHeartDiseaseAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_heart_disease_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalHeartDiseaseAggrid ends");
						return resp;
					}
					

					// Total Kidney Disease Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidneyDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalKidneyDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_kidney_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalKidneyDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Total Kidney Disease Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalHKidneyDiseaseAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalHKidneyDiseaseAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_kidney_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalHKidneyDiseaseAggrid ends");
						return resp;
					}
					
					// Total Liver Disease Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalLiverDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_liver_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalLiverDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Total Liver Disease Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalLiverDiseaseAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalLiverDiseaseAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_liver_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalLiverDiseaseAggrid ends");
						return resp;
					}
					
					
					// Total Thyroid Disease Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroidDiseaseDrilldown(String stateId,
							String value) {
						logger.info("Method : getTotalThyroidDiseaseDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_thyroid_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();
							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getTotalThyroidDiseaseDrilldown ends");
						return response;
					}

					/*
					 * Total Thyroid Disease Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getTotalThyroidDiseaseAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getTotalThyroidDiseaseAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_thyroid_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getTotalThyroidDiseaseAggrid ends");
						return resp;
					}
					
					//  Gender Wise No Of Patient Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldown(String stateId,
							String value) {
						logger.info("Method : getGenderPatientDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_genderwise_patient_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getGenderPatientDrilldown ends");
						return response;
					}

					/*
					 * Gender Wise No Of Patient Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getGenderPatientAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getGenderPatientAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_genderwise_patient_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], m[3], m[4]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getGenderPatientAggrid ends");
						return resp;
					}

					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDiseaseMaleFemaleDrilldown(String stateId,
							String value, String gender1) {
						logger.info("Method : getDiseaseMaleFemaleDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_disease_male_female_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).setParameter("gender1", gender1)
									.getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], null, null, null, null,
										m[1], m[2]);

								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getDiseaseMaleFemaleDrilldown ends");
						return response;
					}
			
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getDiseaseMaleFemaleAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getDiseaseMaleFemaleAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_disease_male_female_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], m[4], null);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getDiseaseMaleFemaleAggrid ends");
						return resp;
					}
					
				//  Disease Sugar Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(String stateId,
							String value) {
						logger.info("Method : getSugarDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_sugar_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();
							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getSugarDrilldown ends");
						return response;
					}

					/*
					 * Disease Sugar Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getSugarAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_sugar_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getSugarAggrid ends");
						return resp;
					}
					
				//  Disease Myeloma Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMyelomaDrilldown(String stateId,
							String value) {
						logger.info("Method : getMyelomaDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_myeloma_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getMyelomaDrilldown ends");
						return response;
					}

					/*
					 * Disease Myeloma Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getMyelomaAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getMyelomaAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_myeloma_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getMyelomaAggrid ends");
						return resp;
					}
					// Total getTotalMalnutrition
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMalnutrition(String stateId, String date,
							String type) {
						logger.info("Method : getTotalMalnutrition starts");

						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_malnutrition_disease")
									.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
									.getResultList();
							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
										null, m[1]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);

						logger.info("Method : getTotalMalnutrition ends");
						return response;
					}

					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalDehydration(String stateId, String date,
							String type) {
						logger.info("Method : getTotalDehydration starts");

						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_total_dehydration_disease")
									.setParameter("stateId", stateId).setParameter("date", date).setParameter("type", type)
									.getResultList();
							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, null, null, null, m[0], null,
										null, m[1]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);

						logger.info("Method : getTotalDehydration ends");
						return response;
					}


					
				//  Disease Myeloma Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMalnutritionDrilldown(String stateId,
							String value) {
						logger.info("Method : getMalnutritionDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_malnutrition_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getMalnutritionDrilldown ends");
						return response;
					}

					/*
					 * Disease Malnutrition Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getMalnutritionAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getMalnutritionAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_malnutrition_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getMalnutritionAggrid ends");
						return resp;
					}
					
				//  Disease Dehydration Drill down Dao
					@SuppressWarnings("unchecked")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDehydrationDrilldown(String stateId,
							String value) {
						logger.info("Method : getDehydrationDrilldown starts");
						List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
						JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_dehydration_drilldown")
									.setParameter("stateId", stateId).setParameter("value", value).getResultList();

							for (Object[] m : x) {
								CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], m[1], null, null, null,
										null, m[2]);
								req.add(reqemp);
							}
							resp.setBody(req);
						} catch (Exception e) {
							e.printStackTrace();
						}

						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");

						ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>>(
								resp, responseHeaders, HttpStatus.CREATED);
						logger.info("Method : getDehydrationDrilldown ends");
						return response;
					}

					/*
					 * Disease Dehydration Ag grid
					 *
					 */
					@SuppressWarnings("unchecked")
					public JsonResponse<List<RestCmDashboardModel>> getDehydrationAggrid(String state, String value1,
							String value2) {
						logger.info("Method : getDehydrationAggrid starts");
						List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

						JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

						try {
							List<Object[]> x = em.createNamedStoredProcedureQuery("cm_dashboard_dehydration_aggrid")
									.setParameter("state", state).setParameter("value1", value1).setParameter("value2", value2)
									.getResultList();

							for (Object[] m : x) {
								RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
								req.add(reqemp);
								resp.setBody(req);
							}

						} catch (Exception e) {
							e.printStackTrace();
						}
						logger.info("Method : getDehydrationAggrid ends");
						return resp;
					}
}
