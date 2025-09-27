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
import org.springframework.web.bind.annotation.RequestParam;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.dao.DmDashboardDao;
import nirmalya.aatithya.restmodule.user.model.DmDashboardRestModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;
import nirmalya.aatithya.restmodule.user.model.RestDmDashboardCountBoxModel;
import nirmalya.aatithya.restmodule.user.model.RestDmHighRiskModel;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class RestDmDao {
	Logger logger = LoggerFactory.getLogger(DmDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> dmDashboardGenderWisePatientno(String district,
			String fromDate, String toDate) {
		logger.info("Method : viewdmDashboardCount starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_patientno")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(m[0], m[1], null, m[2], null, null,
						null, null);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : viewdmDashboardCount ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getgenderwisePatientNoAfter(String district,
			String fromDate, String currentDate) {
		logger.info("Method : getgenderwisePatientNoAfter starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_patientno_after")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("currentDate", currentDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(m[0], m[1], null, m[2], null, null,
						null, null);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getgenderwisePatientNoAfter ends" + response);
		return response;
	}
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> dmDashboardAreaWisePatientno(String district,
			String fromDate, String toDate) {
		logger.info("Method : dmDashboardAreaWisePatientno starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_patientno")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, m[0], null, null, null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : dmDashboardAreaWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> dmDashboardAgeWisePatientno(String district,
			String fromDate, String toDate) {
		logger.info("Method : dmDashboardAgeWisePatientno starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_agewise_healthcheckup")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);
				
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : dmDashboardAgeWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> dmDashboardDiseaseMaleFemaleWisePatientno(
			String district, String fromDate, String toDate) {
		logger.info("Method : dmDashboardDiseaseMaleFemaleWisePatientno starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_diseasenm")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, m[0], null, null, m[1], null,
						null, m[2]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : dmDashboardDiseaseMaleFemaleWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> dmDashboardRiskWisePatientno(String district,
			String date, String type) {
		logger.info("Method : dmDashboardRiskWisePatientno starts");

		DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
		JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_riskwise_patientno")
					.setParameter("district", district).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, null, null,
						m[0], m[1]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : dmDashboardRiskWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> dmDashboardPhcWisePatientno(String district,
			String date, String type) {
		logger.info("Method : dmDashboardPhcWisePatientno starts");

		DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
		JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_phcwise_patientno")
					.setParameter("district", district).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, null, m[0],
						m[1], m[2]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : dmDashboardPhcWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> dmDashboardDieaseWisePatientno(String district,
			String date, String type) {
		logger.info("Method : dmDashboardDieaseWisePatientno starts");

		DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
		JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_dieaseswise_patientno")
					.setParameter("district", district).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : dmDashboardDieaseWisePatientno ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> dmDashboardpercentageDieaseWisePatientno(
			String district, String date, String type) {
		logger.info("Method : dmDashboardpercentageDieaseWisePatientno starts");

		DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
		JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_percentagedieaseswise_patientno")
					.setParameter("district", district).setParameter("date", date).setParameter("type", type)
					.getResultList();

			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);

				req = reqemp;
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : dmDashboardpercentageDieaseWisePatientno ends" + response);
		return response;
	}

	// Total Health Checkup Status
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> totalHealthCheckup(String district,
			String fromDate, String toDate) {
		logger.info("Method : totalHealthCheckup starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_checkup_status")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, m[0], null, null, m[1], null,
						null, m[2]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : totalHealthCheckup ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHighRiskLocationWise(String district,
			String fromDate, String toDate) {
		logger.info("Method : getHighRiskLocationWise starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_highrisk_dm")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, null, m[0],
						m[1], m[2]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getHighRiskLocationWise ends" + response);
		return response;
	}

	// Rest Disese wise total patient no DAo
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DMDashboardGraphicalModel>> dmDashboardDieaseWisePatientnoDao(String district, String fromDate,
			String toDate) {
		logger.info("Method : dmDashboardDieaseWisePatientnoDao starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_diseasewise_total")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}

			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : dmDashboardDieaseWisePatientnoDao ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> dmDashboardTreandingDisease(String district,
			String fromDate, String toDate) {
		logger.info("Method : dmDashboardTreandingDisease starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_disease_trand")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : dmDashboardTreandingDisease ends" + response);
		return response;
	}

	// count test details

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> countTestDetailsDao(String district, String fromDate,
			String currentdatedate) {
		logger.info("Method : countTestDetailsDao starts");
		DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
		JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_detailss")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DMDashboardGraphicalModel countDetails = new DMDashboardGraphicalModel(m,null, null, null, null,
						null, null, null, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : countTestDetailsDao ends" + response);
		return response;
	}
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTotalRegYear(String district, String currentdatedate) {
		logger.info("Method : getCountTotalRegYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_TotalRegYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountTotalRegYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTestcurrentdatedate(String district, String currentdatedate) {
		logger.info("Method : getCountTestcurrentdatedate starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_year")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountTestcurrentdatedate ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getnormalYear(String district, String currentdatedate) {
		logger.info("Method : getnormalYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_normalYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getnormalYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getBothScreeningYear(String district, String currentdatedate) {
		logger.info("Method : getBothScreeningYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_BothScreeningYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getBothScreeningYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getHighRiskYear(String district, String currentdatedate) {
		logger.info("Method : getHighRiskYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_highriskyear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getHighRiskYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getTodayRegYear(String district, String currentdatedate) {
		logger.info("Method : getTodayRegYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_TodayRegYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTodayRegYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountScreeningYear(String district, String currentdatedate) {
		logger.info("Method : getCountScreeningYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_ScreeningYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountScreeningYear ends" + response);
		return response;
	}
	

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountChkupYear(String district, String currentdatedate) {
		logger.info("Method : getCountChkupYear starts"+currentdatedate);
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_ChkupYear")
					.setParameter("district", district).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountChkupYear ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounttested(String district, String fromDate, String currentdatedate) {
		logger.info("Method : getCounttested starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_tested")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate).getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCounttested ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountnormal(String district, String fromDate, String currentdatedate) {
		logger.info("Method : getCountnormal starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_normals")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate).getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m,null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountnormal ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountbothscreeningchckup(String district, String fromDate, String currentdatedate) {
		logger.info("Method : getCountbothscreeningchckup starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_bothscrngchkup")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountbothscreeningchckup ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounthighrisk(String district, String fromDate, String currentdatedate) {
		logger.info("Method : getCounthighrisk starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_highrisk")
					.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCounthighrisk ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounttodayregd(String district, String fromDate,String currentdatedate) {
		logger.info("Method : getCounttodayregd starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_todayregd")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate).getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCounttodayregd ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountscreening(String district, String fromDate,String currentdatedate) {
		logger.info("Method : getCountscreening starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_screening")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate).getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountscreening ends" + response);
		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountchkup(String district, String fromDate,String currentdatedate) {
		logger.info("Method : getCountchkup starts");
		DropDownModel req = new DropDownModel();
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_checkup")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate).getResultList();
			for (Object m : x) {
				DropDownModel countDetails = new DropDownModel(m, null);
			
				req = countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getCountchkup ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> countTestDisease(String district) {

		logger.info("Method : countTestDisease starts");

		List<DropDownModel> districtList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_disease_list")
					.setParameter("district", district).getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1], null, null, null);
				districtList.add(dropDownModel);
			}
			resp.setBody(districtList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : countTestDisease ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DMDashboardGraphicalModel>> getDiseaseBodyAnalyser(String districtId, String diease) {
		logger.info("Method : getDiseaseBodyAnalyser starts");
		List<DMDashboardGraphicalModel> districtList = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_body_analyzer")
					.setParameter("districtId", districtId).setParameter("diease", diease).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel dropDownModel = new DMDashboardGraphicalModel(null, m[0], m[1], m[2], null,
						m[3], null, null);
				districtList.add(dropDownModel);
			}
			resp.setBody(districtList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseBodyAnalyser ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCardio(String districtId, String fromDate,
			String toDate) {
		logger.info("Method : getTotalCardio starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_ashboard_total_cardiovascular_heart_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getTotalCardio ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCoronary(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalCoronary starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_ashboard_total_coronary_heart_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getTotalCoronary ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHeartDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getHeartDiseaseTotal starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_ashboard_total_heart_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getHeartDiseaseTotal ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getKidneyDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getKidneyDiseaseTotal starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_heart_kidney_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getKidneyDiseaseTotal ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getLiverDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getLiverDiseaseTotal starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_liver_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getLiverDiseaseTotal ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getThyroidDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getThyroidDiseaseTotal starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_thyroid_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getThyroidDiseaseTotal ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getBpDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getBpDiseaseTotal starts  "+districtId+" @@@@ "+fromDate+" @@@@ "+toDate);
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bp_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getBpDiseaseTotal ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getBmiDiseaseTotal(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getBmiDiseaseTotal starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bmi_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, m[0], null,
						null, m[1]);
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getBmiDiseaseTotal ends");
		return response;
	}



	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalSugar(String districtId, String fromDate,
			String toDate) {
		logger.info("Method : getTotalSugar starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_heart_sugar_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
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

		logger.info("Method : getTotalSugar ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMyeloma(String districtId, String fromDate,
			String toDate) {
		logger.info("Method : getTotalMyeloma starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_heart_myeloma_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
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

		logger.info("Method : getTotalMyeloma ends");
		return response;
	}

	// Area Wise Total Health Checkup Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAreaHlthChkDrkdwn(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getAreaHlthChkDrkdwn starts" + value);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_patientno_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getAreaHlthChkDrkdwn ends"+response);
		return response;
	}
	// Area Wise Total Health Checkup Drill down Dao

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHlthChkStatusDrkdwn(String districtId,
			String value, String gender1) {
		logger.info("Method : getHlthChkStatusDrkdwn starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_hlthchkup_status_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("gender1", gender1).getResultList();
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
		logger.info("Method : getHlthChkStatusDrkdwn ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<CMDashboardGraphicalModel>> getHlthChkStatusDiseasewisedrilldwn(String district,
			String value1, String value2) {
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_hlthchkup_diseasewise_drilldown")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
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
		logger.info("Method : getHlthChkStatusDiseasewisedrilldwn ends" + resp);
		return resp;
	}

	/*
	 * Total Health Checkup Status Ag grid
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> healthChkupStatusagGrid(String district, String value1,
			String value2) {
		logger.info("Method : healthChkupStatusagGrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_hlthchkup_status_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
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

	/*
	 * Area Wise Total Health Checkup Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> arawiseHealthChkupagGrid(String district, String value1,
			String value2, String fromDate,
			String toDate) {
		logger.info("Method : arawiseHealthChkupagGrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		logger.info("value1"+value1);
		logger.info("value2"+value2);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_patientno_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], m[4], m[5]);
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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgeWiseTotalHealthDrkdwn(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_age_wise_healthchkup_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getAgeWiseTotalHealthDrkdwn ends" + response);
		return response;
	}

	/*
	 * Total Health Checkup Status Ag grid
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getAgeWiseAggrid(String district, String value1, String value2,
			String fromDate, String toDate) {
		logger.info("Method : getAgeWiseAggrid starts");
		
		logger.info("value1------------"+value1);
		logger.info("value2------------"+value2);
		logger.info("fromDate------------"+fromDate);
		logger.info("toDate------------"+toDate);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_agewise_status_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel( m[0], m[1], m[2],m[3], null, m[4]);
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
	public JsonResponse<List<RestCmDashboardModel>> agewiseHealthchkupAggrid(String district, String value1,
			String value2) {
		logger.info("Method : agewiseHealthchkupAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_hlthchkup_status_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskDataDrilldown(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getHighRiskDataDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		logger.info("value"+value);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_highrisk_location_wise_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getHighRiskDataDrilldown ends" + response);
		return response;
	}

	/*
	 * High Risk Data Location Wise Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getHighRiskAggrid(String district, String value1, String value2,String fromDate, String toDate) {
		logger.info("Method : getHighRiskAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_highriskdata_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTestWiseHealthChkupDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTestWiseHealthChkupDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_health_checkup_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTestWiseHealthChkupDrilldown ends" + response);
		return response;
	}

	/*
	 * Test Wise Health Check-Up Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTestWiseHealthChkupAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTestWiseHealthChkupAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_health_checkup_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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

	// Top Trendind Disease Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTopTrendingDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTopTrendingDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_top_trending_disease_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTopTrendingDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Top Trendind Disease Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTopTrendingAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTopTrendingAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_top_trending_disease_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBpDrilldown(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getTotalBpDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bp_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalBpDrilldown ends" + response);
		return response;
	}

	/*
	 * Total BP Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBpAggrid(String district, String value1, String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalBpAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bp_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmiDrilldown(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getTotalBmiDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bmi_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalBmiDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Bmi Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBmiAggrid(String district, String value1, String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalBmiAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_bmi_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCoronaryDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_coronary_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalCoronaryDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Cardiovascular Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalCoronaryDiseaseAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalCoronaryDiseaseAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_coronary_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalCardioVascularDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_cardiovascular_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalCardioVascularDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Cardiovascular Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalCardioVascularAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalCardioVascularAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_cardiovascular_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalHeartDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalHeartDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_heart_disease_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalHeartDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Heart Disease Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalHeartDiseaseAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalHeartDiseaseAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_heart_disease_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					  .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidneyDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalKidneyDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_kidney_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalKidneyDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Kidney Disease Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalHKidneyDiseaseAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalHKidneyDiseaseAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_kidney_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalLiverDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_liver_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalLiverDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Liver Disease Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalLiverDiseaseAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalLiverDiseaseAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_liver_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroidDiseaseDrilldown(
			String districtId, String value,String fromDate, String toDate) {
		logger.info("Method : getTotalThyroidDiseaseDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_thyroid_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalThyroidDiseaseDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Thyroid Disease Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalThyroidDiseaseAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getTotalThyroidDiseaseAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_thyroid_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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

	// Gender Wise No Of Patient Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldown(String districtId,
			String value,String value1) {
		logger.info("Method : getGenderPatientDrilldown starts---"+value+"---aaaa----"+value1);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_patient_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("value1", value1).getResultList();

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
		logger.info("Method : getGenderPatientDrilldown ends" + response);
		return response;
	}
	/*
	 * Gender Wise No Of Patient Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getGenderPatientAggrid(String district, String value1,
			String value2) {
		logger.info("Method : getGenderPatientAggrid starts"+value2);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_patient_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel( m[0], m[1], m[2],m[3], null, m[4]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getGenderPatientAggrid ends");
		return resp;
	}

	// Disease Male/Female Drill down Dao

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDiseaseMaleFemaleDrilldown(
			String districtId, String value, String gender1,String fromDate, String toDate) {
		logger.info("Method : getDiseaseMaleFemaleDrilldown starts");
		logger.info("value------------"+value);
		logger.info("gender1------------"+gender1);
		logger.info("fromDate------------"+fromDate);
		logger.info("toDate------------"+toDate);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_disease_male_female_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("gender1", gender1)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getDiseaseMaleFemaleDrilldown ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getDiseaseMaleFemaleAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getDiseaseMaleFemaleAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_disease_male_female_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel( m[0], m[1], m[2],m[3], null, m[4]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseMaleFemaleAggrid ends");
		return resp;
	}

	// Disease Sugar Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(String districtId,
			String value,String  fromDate, String toDate) {
		logger.info("Method : getSugarDrilldown starts" + districtId);
		logger.info("Method : getSugarDrilldown starts" + value);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_sugar_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				CMDashboardGraphicalModel reqemp = new CMDashboardGraphicalModel(null, m[0], null, null, null, null,
						m[1], null);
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
		logger.info("Method : getSugarDrilldown ends" + response);
		return response;
	}

	/*
	 * Disease Sugar Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(String district, String value1, String value2, String fromDate, String toDate) {
		logger.info("Method : getSugarAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_sugar_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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

	// Disease Myeloma Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMyelomaDrilldown(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getMyelomaDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_myeloma_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getMyelomaDrilldown ends" + response);
		return response;
	}

	/*
	 * Disease Myeloma Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMyelomaAggrid(String district, String value1, String value2,String fromDate, String toDate) {
		logger.info("Method : getMyelomaAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_myeloma_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMalnutrition(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalMalnutrition starts");

		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_malnutrition_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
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
		logger.info("Method : getTotalMalnutrition ends" + response);
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalDehydration(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalDehydration starts");
		
		logger.info("date"+fromDate );
		logger.info("type"+toDate);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_dehydration_disease")
					.setParameter("districtId", districtId).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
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

		logger.info("Method : getTotalDehydration ends" + response);
		return response;
	}

	// Disease Malnutrition Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMalnutritionDrilldown(String districtId,
			String value,
			String fromDate, String toDate) {
		logger.info("Method : getMalnutritionDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_malnutrition_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getMalnutritionDrilldown ends" + response);
		return response;
	}

	/*
	 * Disease Malnutrition Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMalnutritionAggrid(String district, String value1,
			String value2,String fromDate, String toDate) {
		logger.info("Method : getMalnutritionAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_malnutrition_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();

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

	// Disease Dehydration Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDehydrationDrilldown(String districtId,
			String value,String fromDate, String toDate) {
		logger.info("Method : getDehydrationDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_dehydration_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getDehydrationDrilldown ends" + response);
		return response;
	}

	/*
	 * Disease Dehydration Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getDehydrationAggrid(String district, String value1,
			String value2,	String fromDate, String toDate) {
		logger.info("Method : getDehydrationAggrid starts" + value1);
		logger.info("value2 starts" + value2 +"fromDate-" +fromDate+"todate-" +toDate);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_dehydration_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					 .setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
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

	/*
	 * Total registration details
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> dmDashboardViewRegd(String district, String typeId, String fromDate
			, String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : dmDashboardViewRegd starts");
		logger.info("typeId"+typeId);
		logger.info("Method : dmDashboardViewRegd starts"+fromDate +currentdatedate+beforeDate + afterDate);
		List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
		JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
	
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_month")
					.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
					.setParameter("currentdatedate", currentdatedate)
					.setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
			
			for (Object[] m : x) {
				if (Util.isNull(m[3])) {
					m[3] = "";
				}
				if (Util.isNull(m[4])) {
					m[4] = "";
				}
				if (Util.isNull(m[9])) {
					m[9] = "";
				}
			
			
				RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
						, m[5],m[6],m[7],m[8],m[9].toString());
				req.add(reqemp);
				//logger.info("reqemp"+reqemp);			
				}
			
			
			resp.setBody(req);
		} 
	catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : dmDashboardViewRegd ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTotalRegdTested(String district, String typeId, String fromDate
			, String currentdatedate,  String beforeDate,  String afterDate) {
		logger.info("Method : viewdmDashboardTotalRegdTested starts"+typeId);
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("currentdatedate"+currentdatedate);
		logger.info("beforeDate"+beforeDate);
		logger.info("afterDate"+afterDate);
		List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
		JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
	
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_totaltested")
					.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
					
					.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate)
					.setParameter("afterDate", afterDate).getResultList();
			
			for (Object[] m : x) {
				if (Util.isNull(m[3])) {
					m[3] = "";
				}
				if (Util.isNull(m[4])) {
					m[4] = "";
				}
				if (Util.isNull(m[9])) {
					m[9] = "";
				}
			
			
				RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
						, m[5],m[6],m[7],m[8],m[9].toString());
				req.add(reqemp);
			}
			
			
			resp.setBody(req);
		} 
	catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewdmDashboardTotalRegdTested ends");
		return resp;
	}

	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> dmDashboardViewRegdyears(String district, String typeId, String currentdatedate) {
		logger.info("Method : dmDashboardViewRegdyear starts"+typeId);
		logger.info("Method : dmDashboardViewRegdyear starts"+currentdatedate);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
		
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_year")
					.setParameter("district", district).setParameter("typeId", typeId).setParameter("currentdatedate", currentdatedate)
					.getResultList();
			for (Object[] m : x) {
				if (Util.isNull(m[3])) {
					m[3] = "";
				}
				if (Util.isNull(m[4])) {
					m[4] = "";
				}
				if (Util.isNull(m[5])) {
					m[5] = "";
				}
				RestCmDashboardModel reqemp = new RestCmDashboardModel(m[0], m[1], m[2], m[3], m[4].toString(), m[5].toString());
				req.add(reqemp);
			}
			
			
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : dmDashboardViewRegdyear ends" + resp);
		return resp;
	}

	// Gender Wise Sidenav
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DMDashboardGraphicalModel>> getDiseaseGenderSidenav(String districtId, String diease,
			String fromDate, String toDate) {
		logger.info("Method : getDiseaseGenderSidenav starts");
		List<DMDashboardGraphicalModel> districtList = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_sidenav")
					.setParameter("districtId", districtId).setParameter("diease", diease)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel dropDownModel = new DMDashboardGraphicalModel(m[0], m[1], null, null, null,
						null, null, m[2]);
				districtList.add(dropDownModel);
			}
			resp.setBody(districtList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDiseaseGenderSidenav ends" + resp);
		return resp;
	}
//Area Wise Sidenav
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DMDashboardGraphicalModel>> getAreaWiseSidenav(String districtId, String diease,
			String fromDate, String toDate) {
		logger.info("Method : getAreaWiseSidenav starts");
		List<DMDashboardGraphicalModel> districtList = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_sidenav")
					.setParameter("districtId", districtId).setParameter("diease", diease)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel dropDownModel = new DMDashboardGraphicalModel(null, null, m[0], null, null, null,
						null, m[1]);
				districtList.add(dropDownModel);
			}
			resp.setBody(districtList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getAreaWiseSidenav ends" + resp);
		return resp;
	}

//Age Wise Sidenav

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getAgeWiseSidenav(String district, String diease,
			String fromDate, String toDate) {
		logger.info("Method : getAgeWiseSidenav starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
	
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_agewise_sidenavs")
					.setParameter("district", district).setParameter("diease", diease)
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getAgeWiseSidenav ends" + response);
		return response;
	}
// High Risk Wise Sidenav
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DMDashboardGraphicalModel>> getHighRiskDataSidenav(String districtId, String diease,String fromDate, String toDate) {
		logger.info("Method : getHighRiskDataSidenav starts");
		List<DMDashboardGraphicalModel> districtList = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_highriskdata_sidenav")
					.setParameter("districtId", districtId).setParameter("diease", diease).setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel dropDownModel = new DMDashboardGraphicalModel(null, null, null, null, null, m[0],
						m[1], m[2]);
				districtList.add(dropDownModel);
			}
			resp.setBody(districtList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getHighRiskDataSidenav ends" + resp);
		return resp;
	}
	
	// Gender Wise No Of Patient Drill down Dao
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldownsidenav(String districtId,
				String value) {
			logger.info("Method : getGenderPatientDrilldown starts");
			List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
			JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_genderwise_patient_drilldown_sidenav")
						.setParameter("districtId", districtId).setParameter("value", value).getResultList();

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
			logger.info("Method : getGenderPatientDrilldown ends" + response);
			return response;
		}
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getAgeWiseSidenavs(String district,String diease,
				String fromDate, String toDate) {
			logger.info("Method : getAgeWiseSidenavs starts");

			List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
			JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
			logger.info("district"+district);
			logger.info("fromDate"+fromDate);
			logger.info("toDate"+toDate);
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_age_wise_sideNav")
						.setParameter("district", district).setParameter("diease", diease).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
						.getResultList();
				for (Object[] m : x) {
					DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
							null, m[1]);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getAgeWiseSidenavs ends" + response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHighRisk(String district,
				String fromDate, String toDate) {
			logger.info("Method : getHighRisk starts");

			List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
			JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
			logger.info("district"+district);
			logger.info("fromDate"+fromDate);
			logger.info("toDate"+toDate);
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_areawise_highrisk_dm")
						.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
						.getResultList();
				for (Object[] m : x) {
					DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, null, null, m[0],
							m[1], m[2]);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> response = new ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getHighRisk ends" + response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public List<DropDownModel> getMonthList() {
			logger.info("Method : getMonthList Dao starts");

			List<DropDownModel> getMonthList = new ArrayList<DropDownModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("user_month_list").getResultList();

				for (Object[] m : x) {

					DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(),null);
					getMonthList.add(dropDownModel);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getMonthList Dao ends"+getMonthList);

			return getMonthList;
		}
		
		
		@SuppressWarnings("unchecked")
		public List<DropDownModel> getYearList() {
			logger.info("Method : getYearList Dao starts");

			List<DropDownModel> getMonthList = new ArrayList<DropDownModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("user_year_list").getResultList();

				for (Object[] m : x) {

					DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(),null);
					getMonthList.add(dropDownModel);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getYearList Dao ends"+getMonthList);

			return getMonthList;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountTotalAll(String district) {
			logger.info("Method : getCountTotalAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_total_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountTotalAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountTestAll(String district) {
			logger.info("Method : getCountTestAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_tested_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountTestAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getnormalAll(String district) {
			logger.info("Method : getnormalAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_normal_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getnormalAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getBothScreeningAll(String district) {
			logger.info("Method : getBothScreeningAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_bothscreening_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getBothScreeningAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getHighRiskAll(String district) {
			logger.info("Method : getHighRiskAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_highrisk_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getHighRiskAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getTodayRegAll(String district) {
			logger.info("Method : getTodayRegAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_today_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getTodayRegAll ends" + response);
			return response;
		}
		

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getScreeningAll(String district) {
			logger.info("Method : getScreeningAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_screening_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getScreeningAll ends" + response);
			return response;
		}	
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountChkupAll(String district) {
			logger.info("Method : getCountChkupAll starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_chkup_all")
						.setParameter("district", district)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountChkupAll ends" + response);
			return response;
		}	
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> getMonthLists(Integer id) {

			logger.info("Method : getMonthLists starts");
			List<DropDownModel> stateList = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("user_month_onchange_list").setParameter("yearId", id)
						.getResultList();
				for (Object[] m : x) {
					DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), null);
					stateList.add(dropDownModel);
				}

				resp.setBody(stateList);

			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : getMonthLists ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTotalRegdNormal(String district, String typeId, String fromDate
				, String currentdatedate,  String beforeDate, String afterDate) {
			logger.info("Method : viewdmDashboardTotalRegdNormal starts"+typeId);
			logger.info("Method : viewdmDashboardTotalRegdNormal starts"+fromDate);
			List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
			JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_normal")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
				
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[9])) {
						m[9] = "";
					}
				
				
					RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString());
					req.add(reqemp);
				}
				
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardTotalRegdNormal ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardBothscrngchkup(String district, String typeId, String fromDate
				, String currentdatedate,  String beforeDate, String afterDate) {
			logger.info("Method : viewdmDashboardBothscrngchkup starts"+typeId);
			logger.info("Method : viewdmDashboardBothscrngchkup starts"+fromDate);
			List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
			JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_bothscrngchkup")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
				
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[9])) {
						m[9] = "";
					}
				
				
					RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString());
					req.add(reqemp);
				}
				
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardBothscrngchkup ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmHighRiskModel>> viewdmDashboardTotalRegdHighrisk(String district, String typeId, String fromDate
				, String currentdatedate,  String beforeDate, String afterDate) {
			logger.info("Method : viewdmDashboardTotalRegdHighrisk starts"+typeId);
			logger.info("Method : viewdmDashboardTotalRegdHighrisk starts"+fromDate);
			List<RestDmHighRiskModel> req = new ArrayList<RestDmHighRiskModel>();
			JsonResponse<List<RestDmHighRiskModel>> resp = new JsonResponse<List<RestDmHighRiskModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_highrisk")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
			
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[10])) {
						m[10] = "";
					}
				
				
					RestDmHighRiskModel reqemp = new RestDmHighRiskModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString(),m[10].toString());		
					req.add(reqemp);
									}
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardTotalRegdHighrisk ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTodayRegd(String district, String typeId, String fromDate
				, String currentdatedate) {
			logger.info("Method : viewdmDashboardTodayRegd starts"+typeId);
			logger.info("Method : viewdmDashboardTodayRegd starts"+fromDate);
			List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
			JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_todayregd")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).getResultList();
				
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[9])) {
						m[9] = "";
					}
				
				
					RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString());
					req.add(reqemp);
				}
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardTodayRegd ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardHealthScreening(String district, String typeId, String fromDate
				, String currentdatedate,  String beforeDate, String afterDate) {
			logger.info("Method : viewdmDashboardHealthScreening starts"+typeId);
			logger.info("Method : viewdmDashboardHealthScreening starts"+fromDate);
			List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
			JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_screening")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[9])) {
						m[9] = "";
					}
				
				
					RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString());
					req.add(reqemp);
				}
				
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardHealthScreening ends");
			return resp;
		}

		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardHealthCheckup(String district, String typeId, String fromDate
				, String currentdatedate,  String beforeDate, String afterDate) {
			logger.info("Method : viewdmDashboardHealthCheckup starts"+typeId);
			logger.info("Method : viewdmDashboardHealthCheckup starts"+fromDate +beforeDate +afterDate);
			List<RestDmDashboardCountBoxModel> req = new ArrayList<RestDmDashboardCountBoxModel>();
			JsonResponse<List<RestDmDashboardCountBoxModel>> resp = new JsonResponse<List<RestDmDashboardCountBoxModel>>();
		
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_view_patientdetails_checkup")
						.setParameter("district", district).setParameter("typeId", typeId).setParameter("fromDate", fromDate)
						
						.setParameter("currentdatedate", currentdatedate).setParameter("beforeDate", beforeDate).setParameter("afterDate", afterDate).getResultList();
				
				for (Object[] m : x) {
					if (Util.isNull(m[3])) {
						m[3] = "";
					}
					if (Util.isNull(m[4])) {
						m[4] = "";
					}
					if (Util.isNull(m[9])) {
						m[9] = "";
					}
				
				
					RestDmDashboardCountBoxModel reqemp = new RestDmDashboardCountBoxModel(m[0], m[1], m[2], m[3], m[4].toString()
							, m[5],m[6],m[7],m[8],m[9].toString());
					req.add(reqemp);
				}
				
				
				resp.setBody(req);
			} 
		catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewdmDashboardHealthCheckup ends");
			return resp;
		}
//Total Health Checkup Status
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> getTotalHealthCheckupStatus(String district,
				String fromDate, String toDate) {
			logger.info("Method : getTotalHealthCheckupStatus starts");
			List<DropDownModel> req = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_healthcheckup_highrisk")
						.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
						.getResultList();
				for (Object[] m : x) {
					DropDownModel reqemp = new DropDownModel(m[0], m[1].toString(),null, null,null);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			
			logger.info("Method : getTotalHealthCheckupStatus ends" + resp);
			return resp;
		}

		
		//Total Health Check-Up Drill down
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<DropDownModel>>> getTotalHealthCheckupStatusDrilldown(String districtId,
				String value,String fromDate, String toDate) {
			logger.info("Method : getTotalHealthCheckupStatusDrilldown starts");
			List<DropDownModel> req = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_healthcheckup_highrisk_drilldown")
						.setParameter("districtId", districtId).setParameter("value", value)
						.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
				for (Object[] m : x) {
					DropDownModel reqemp = new DropDownModel(m[0], m[1].toString(), m[2], null, null);
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<DropDownModel>>> response = new ResponseEntity<JsonResponse<List<DropDownModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalHealthCheckupStatusDrilldown ends" + response);
			return response;
		}

		/*
		 * Total Health Checkup Status Ag grid
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalHealthCheckupStatusAggrid(String district, String value1, String value2,String fromDate, String toDate) {
			logger.info("Method : getTotalHealthCheckupStatusAggrid starts");
			
			logger.info("value1"+value1);
			logger.info("value2"+value2);
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_total_healthcheckup_highrisk_aggrid")
						.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
						.setParameter("fromDate", fromDate).setParameter("toDate", toDate).getResultList();
				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalHealthCheckupStatusAggrid ends");
			return resp;
		}
		
		
		
		// count test details

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> getCountTestDetailsAfter(String district, String fromDate,
				String toDate) {
			logger.info("Method : getCountTestDetailsAfter starts");
			DMDashboardGraphicalModel req = new DMDashboardGraphicalModel();
			JsonResponse<DMDashboardGraphicalModel> resp = new JsonResponse<DMDashboardGraphicalModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_detailss_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate)
						.getResultList();
				for (Object m : x) {
					DMDashboardGraphicalModel countDetails = new DMDashboardGraphicalModel(m,null, null, null, null,
							null, null, null, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> response = new ResponseEntity<JsonResponse<DMDashboardGraphicalModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountTestDetailsAfter ends" + response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounttestedAfter(String district, String fromDate, String toDate) {
			logger.info("Method : getCounttestedAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_tested_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCounttestedAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountnormalAfter(String district, String fromDate, String toDate) {
			logger.info("Method : getCountnormalAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_normals_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m,null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountnormalAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountbothscreeningchckupAfter(String district, String fromDate, String toDate) {
			logger.info("Method : getCountbothscreeningchckupAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_bothscrngchkup_after")
						.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountbothscreeningchckupAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounthighriskAfter(String district, String fromDate, String toDate) {
			logger.info("Method : getCounthighriskAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_highrisk_after")
						.setParameter("district", district).setParameter("fromDate", fromDate).setParameter("toDate", toDate)
						.getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCounthighriskAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounttodayregdAfter(String district, String fromDate,String toDate) {
			logger.info("Method : getCounttodayregdAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_test_todayregd_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCounttodayregdAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountscreeningAfter(String district, String fromDate,String toDate) {
			logger.info("Method : getCountscreeningAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_screening_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountscreeningAfter ends" + response);
			return response;
		}

		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountchkupAfter(String district, String fromDate,String toDate) {
			logger.info("Method : getCountchkupAfter starts");
			DropDownModel req = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_count_checkup_after")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object m : x) {
					DropDownModel countDetails = new DropDownModel(m, null);
				
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getCountchkupAfter ends" + response);
			return response;
		}

}
