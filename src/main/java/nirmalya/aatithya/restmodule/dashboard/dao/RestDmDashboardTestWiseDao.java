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
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.dao.DmDashboardDao;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@Repository
public class RestDmDashboardTestWiseDao {
	Logger logger = LoggerFactory.getLogger(RestDmDashboardTestWiseDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	// Total Createnine
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCreatenine(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalCreatenine starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_createnine")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalCreatenine ends" + response);
		return response;
	}

	// Total Createnine Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getCreatenineDrilldown(String districtId,
			String value,String fromDate,String toDate) {
		logger.info("Method : getCreatenineDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_createnine_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getCreatenineDrilldown ends" + response);
		return response;
	}

	 //Total Createnine Ag grid
	@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getCreatenineAggrid(String district, String value1, String value2,String fromDate,String toDate) {
			logger.info("Method : getCreatenineAggrid starts");
			
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp1 = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x1 = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_createnine_aggrid")
						.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
						.setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
				for (Object[] m : x1) {
					RestCmDashboardModel reqemp1 = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp1);
					
				}
				resp1.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			logger.info("Method : getCreatenineAggrid ends"+resp1);
			return resp1;
		}

	// Total Urea
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalUrea(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalUrea starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_urea")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);
				logger.info("reqemp" + reqemp);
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
		logger.info("Method : getTotalUrea ends" + response);
		return response;
	}

	// Total Urea Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getUreaDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getUreaDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_urea_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getUreaDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Urea Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalUreaAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getTotalUreaAggrid starts");
		System.out.println("Value1"+value1);
		System.out.println("Value2"+value2);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_urea_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getTotalUreaAggrid ends"+resp);
		return resp;
	}
//uric acid
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalUricAcid(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalUricAcid starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_uricacid")
					.setParameter("district", districtId).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalUricAcid ends" + response);
		return response;
	}

	// Total Uric acid Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getUricacidDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getUricacidDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_uricacid_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getUricacidDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Uric acid Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getUricacidAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getUricacidAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_uricacid_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getUricacidAggrid ends");
		return resp;
	}

	// Total Bun
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBun(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalBun starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bun")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalBun ends" + response);
		return response;
	}

	// Total Bun Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBunDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getTotalBunDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bun_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalBunDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Bun Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBunAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getTotalBunAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bun_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getTotalBunAggrid ends");
		return resp;
	}

	// Total Egfr
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalEgfr(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalEgfr starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_egfr")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);
				logger.info("reqemp" + reqemp);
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
		logger.info("Method : getTotalEgfr ends" + response);
		return response;
	}

	// Total Egfr Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getEgfrDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getEgfrDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_egfr_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getEgfrDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Egfr Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getEgfrAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getEgfrAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_egfr_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getEgfrAggrid ends");
		return resp;
	}

	// Total Albumin
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlbumin(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalAlbumin starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_albumin")
					.setParameter("district", districtId).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalAlbumin ends" + response);
		return response;
	}

	// Total Albumin Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAlbuminDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getAlbuminDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_albumin_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getAlbuminDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Albumin Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getAlbuminAggrid(String district, String value1, String value2, String fromDate,String toDate) {
		logger.info("Method : getAlbuminAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_albumin_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getAlbuminAggrid ends");
		return resp;
	}

	// Total Alkaline
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlkaline(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalAlkaline starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alkaline")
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
		logger.info("Method : getTotalAlkaline ends" + response);
		return response;
	}
	// Total Total Alkaline Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalAlkalineDrilldown(
			String districtId, String value, String fromDate,String toDate) {
		logger.info("Method : getTotalAlkalineDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alkaline_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTotalAlkalineDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Total Alkaline Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTotalAlkalineAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getTotalAlkalineAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alkaline_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getTotalAlkalineAggrid ends");
		return resp;
	}

	// TotalIndirect Bilirubin
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalIndirectBilirubin(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalIndirectBilirubin starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_indirectbilirubin")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);
				logger.info("reqemp" + reqemp);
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
		logger.info("Method : getTotalIndirectBilirubin ends" + response);
		return response;
	}

	// Total getIndirectBilirubin Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getIndirectBilirubinDrilldown(
			String districtId, String value, String fromDate,String toDate) {
		logger.info("Method : getIndirectBilirubinDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_indirectbilirubin_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getIndirectBilirubinDrilldown ends" + response);
		return response;
	}

	/*
	 * Total getIndirectBilirubin Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getIndirectBilirubinAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getIndirectBilirubinAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_indirectbilirubin_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getIndirectBilirubinAggrid ends");
		return resp;
	}

	// Total DirectBilirubin
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalDirectBilirubin(String districtId,
			String fromDate, String toDate) {
		logger.info("Method : getTotalDirectBilirubin starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_directbilirubin")
					.setParameter("district", districtId).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalDirectBilirubin ends" + response);
		return response;
	}

	// Total DirectBilirubin Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDirectBilirubinDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getDirectBilirubinDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_directbilirubin_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getDirectBilirubinDrilldown ends" + response);
		return response;
	}

	/*
	 * Total DirectBilirubin Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getDirectBilirubinAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getDirectBilirubinAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_directbilirubin_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDirectBilirubinAggrid ends");
		return resp;
	}

	// Total Bmi
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBmi(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalBmi starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bmi")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalBmi ends" + response);
		return response;
	}

	// TotalBmi Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getBmiDrilldown(String districtId,
			String value, String fromDate,
			String toDate) {
		logger.info("Method : getBmiDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bmi_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getBmiDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Bmi Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getBmiAggrid(String district, String value1, String value2, String fromDate,
			String toDate) {
		logger.info("Method : getBmiAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bmi_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getBmiAggrid ends");
		return resp;
	}

	// Total Blood Pressure
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalbloodpressure(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalbloodpressure starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bloodpressure")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalbloodpressure ends" + response);
		return response;
	}

	// Total Blood Pressure Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getbloodpressureDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getbloodpressureDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bloodpressure_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getbloodpressureDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Blood Pressure Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getbloodpressureAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getbloodpressureAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bloodpressure_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getbloodpressureAggrid ends");
		return resp;
	}

	// Total Mchc
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMchc(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalMchc starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mchc")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalMchc ends" + response);
		return response;
	}

	// Total Mchc Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMchcDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getMchcDrilldown starts"+value);
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mchc_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getMchcDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Mchc Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMchcAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getMchcAggrid starts" +value1 +value2 +fromDate +toDate);
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mchc_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getMchcAggrid ends");
		return resp;
	}

	// Total Sugar
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalSugar(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalSugar starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sugar")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalSugar ends" + response);
		return response;
	}

	// Total Sugar Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getSugarDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sugar_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getSugarDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Sugar Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getSugarAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sugar_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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

	// Total Mch
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMch(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalMch starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mch")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalMch ends" + response);
		return response;
	}

	// Total Mch Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMchDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getMchDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mch_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getMchDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Mch Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMchAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getMchAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mch_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getMchAggrid ends");
		return resp;
	}

	// Total Mcv
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMcv(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalMcv starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mcv")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalMcv ends" + response);
		return response;
	}

	// Total Mcv Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMcvDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getMcvDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mcv_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getMcvDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Mcv Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMcvAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getMcvAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_mcv_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getMcvAggrid ends");
		return resp;
	}

	// Total Pcv
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPcv(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalPcv starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_pcv")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalPcv ends" + response);
		return response;
	}

	// Total Pcv Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPcvDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getPcvDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_pcv_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getPcvDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Pcv Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getPcvAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getPcvAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_pcv_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getPcvAggrid ends");
		return resp;
	}

	// Total Rbc
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalRbc(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalRbc starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_rbc")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalRbc ends" + response);
		return response;
	}

	// Total Rbc Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getRbcDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getRbcDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_rbc_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getRbcDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Rbc Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getRbcAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getRbcAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_rbc_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).setParameter("value2", value2)
					.getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getRbcAggrid ends");
		return resp;
	}

	// Total hemoglobin
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalHemoglobin(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalHemoglobin starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_hemoglobin")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalHemoglobin ends" + response);
		return response;
	}

	// Total Hemoglobin Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHemoglobinDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getHemoglobinDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_hemoglobin_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getHemoglobinDrilldown ends" + response);
		return response;
	}

	/*
	 * Total hemoglobin Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getHemoglobinAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getHemoglobinAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_hemoglobin_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getHemoglobinAggrid ends");
		return resp;
	}

	// Total phosphorus
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPhosphorus(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalPhosphorus starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_phosphorus")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalPhosphorus ends" + response);
		return response;
	}

	// Total phosphorus Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPhosphorusDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getPhosphorusDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_phosphorus_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getPhosphorusDrilldown ends" + response);
		return response;
	}

	/*
	 * Total phosphorus Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getPhosphorusAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getPhosphorusAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_phosphorus_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).setParameter("value2", value2)
					.getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getPhosphorusAggrid ends");
		return resp;
	}

	// Total magnesium
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMagnesium(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalMagnesium starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_magnesium")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalMagnesium ends" + response);
		return response;
	}

	// Total magnesium Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMagnesiumDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getMagnesiumDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_magnesium_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getMagnesiumDrilldown ends" + response);
		return response;
	}

	/*
	 * Total magnesium Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getMagnesiumAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getMagnesiumAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_magnesium_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getMagnesiumAggrid ends");
		return resp;
	}

	// Total calcium
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCalcium(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalCalcium starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_calcium")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalCalcium ends" + response);
		return response;
	}

	// Total calcium Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getCalciumDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getCalciumDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_calcium_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getCalciumDrilldown ends" + response);
		return response;
	}

	/*
	 * Total calcium Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getCalciumAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getCalciumAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_calcium_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getCalciumAggrid ends");
		return resp;
	}

	// Total chloride
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalChloride(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalChloride starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_chloride")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalChloride ends" + response);
		return response;
	}

	// Total chloride Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getChlorideDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getChlorideDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_chloride_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getChlorideDrilldown ends" + response);
		return response;
	}

	/*
	 * Total chloride Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getChlorideAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getChlorideAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_chloride_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getChlorideAggrid ends");
		return resp;
	}

	// Total potasium
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPotasium(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalPotasium starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_potasium")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalPotasium ends" + response);
		return response;
	}

	// Total potasium Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPotasiumDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getPotasiumDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_potasium_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getPotasiumDrilldown ends" + response);
		return response;
	}

	/*
	 * Total potasium Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getPotasiumAggrid(String district, String value1, String value2
			, String fromDate,String toDate) {
		logger.info("Method : getPotasiumAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_potasium_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getPotasiumAggrid ends");
		return resp;
	}

	// Total sodium
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalSodium(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalSodium starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sodium")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalSodium ends" + response);
		return response;
	}

	// Total sodium Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSodiumDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getSodiumDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sodium_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getSodiumDrilldown ends" + response);
		return response;
	}

	/*
	 * Total sodium Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getSodiumAggrid(String district, String value1, String value2, String fromDate,String toDate) {
		logger.info("Method : getSodiumAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_sodium_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getSodiumAggrid ends");
		return resp;
	}

	// Total vldl
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalVldl(String district, String fromDate,
			String toDate) {
		logger.info("Method : getTotalVldl starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_vldl")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalVldl ends" + response);
		return response;
	}

	// Total vldl Drill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getVldlDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getVldlDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_vldl_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getVldlDrilldown ends" + response);
		return response;
	}

	/*
	 * Total vldl Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getVldlAggrid(String district, String value1, String value2, String fromDate,String toDate) {
		logger.info("Method : getVldlAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_vldl_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getVldlAggrid ends");
		return resp;
	}

	// Total triglycerides
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalTriglycerides(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalTriglycerides starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_triglycerides")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalTriglycerides ends" + response);
		return response;
	}

	// Total TriglyceridesDrill down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTriglyceridesDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getTriglyceridesDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_triglycerides_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getTriglyceridesDrilldown ends" + response);
		return response;
	}

	/*
	 * Total triglycerides Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getTriglyceridesAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getTriglyceridesAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_triglycerides_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getTriglyceridesAggrid ends");
		return resp;
	}
	
	// Total Cholesterol
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCholesterol(String district,
				String fromDate, String toDate) {
			logger.info("Method : getTotalCholesterol starts");
			List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
			JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_cholesterol")
						.setParameter("district", district).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();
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
			logger.info("Method : getTotalCholesterol ends" + response);
			return response;
		}

		// Total Cholesterol down Dao
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCholesterolDrilldown(String districtId,
				String value, String fromDate,String toDate) {
			logger.info("Method : getTotalCholesterolDrilldown starts");
			List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
			JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_cholesterol_drilldown")
						.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();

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
			logger.info("Method : getTotalCholesterolDrilldown ends" + response);
			return response;
		}

		/*
		 * Total Cholesterol Ag grid
		 *
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalCholesterolAggrid(String district, String value1,
				String value2, String fromDate,String toDate) {
			logger.info("Method : getTotalCholesterolAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_cholesterol_aggrid")
						.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
						.setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalCholesterolAggrid ends");
			return resp;
		}
	
	// Total Globulin
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalGlobulin(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalGlobulin starts");
		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_globulin")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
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
		logger.info("Method : getTotalGlobulin ends" + response);
		return response;
	}

	// Total Globulin down Dao
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGlobulinDrilldown(String districtId,
			String value, String fromDate,String toDate) {
		logger.info("Method : getGlobulinDrilldown starts");
		List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
		JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_globulin_drilldown")
					.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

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
		logger.info("Method : getGlobulinDrilldown ends" + response);
		return response;
	}

	/*
	 * Total Globulin Ag grid
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestCmDashboardModel>> getGlobulinAggrid(String district, String value1,
			String value2, String fromDate,String toDate) {
		logger.info("Method : getGlobulinAggrid starts");
		List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

		JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_globulin_aggrid")
					.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
					.setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();

			for (Object[] m : x) {
				RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
				req.add(reqemp);
				resp.setBody(req);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getGlobulinAggrid ends");
		return resp;
	}

	// Total protein
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalProtein(String district,
			String fromDate, String toDate) {
		logger.info("Method : getTotalProtein starts");

		List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
		JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_protein")
					.setParameter("district", district).setParameter("fromDate", fromDate)
					.setParameter("toDate", toDate).getResultList();
			for (Object[] m : x) {
				DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
						null, m[1]);
				logger.info("reqemp" + reqemp);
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
		logger.info("Method : getTotalProtein ends" + response);
		return response;
	}

		// Total Protein Drill down Dao
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getProteinDrilldown(String districtId,
				String value, String fromDate,String toDate) {
			logger.info("Method : getProteinDrilldown starts");
			List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
			JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_protein_drilldown")
						.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();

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
			logger.info("Method : getProteinDrilldown ends" + response);
			return response;
		}

		/*
		 * Total Protein Ag grid
		 *
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getProteinAggrid(String district, String value1, String value2, String fromDate,String toDate) {
			logger.info("Method : getProteinAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_protein_aggrid")
						.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
						.setParameter("fromDate", fromDate)
						.setParameter("toDate", toDate).getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getProteinAggrid ends");
			return resp;
		}

	
		// Total Ag Ratio
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAgRatio(String district,
						String fromDate, String toDate) {
					logger.info("Method : getTotalAgRatio starts");
					List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
					JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_agratio")
								.setParameter("district", district).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();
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
					logger.info("Method : getTotalAgRatio ends" + response);
					
					return response;
				}

				// Total Ag Ratio Drill down Dao
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgRatioDrilldown(String districtId,
						String value, String fromDate,String toDate) {
					logger.info("Method : getAgRatioDrilldown starts");
					List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
					JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_agratio_drilldown")
								.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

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
					logger.info("Method : getAgRatioDrilldown ends" + response);
					return response;
				}

				/*
				 * Total Ag Ratio  Ag grid
				 *
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestCmDashboardModel>> getAgRatioAggrid(String district, String value1, String value2, String fromDate,String toDate) {
					logger.info("Method : getAgRatioAggrid starts");
					List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

					JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_agratio_aggrid")
								.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
								.setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

						for (Object[] m : x) {
							RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
							req.add(reqemp);
							resp.setBody(req);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : getAgRatioAggrid ends");
					return resp;
				}

			
	
	
	
				// Total Alt
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlt(String districtId,
						String fromDate, String toDate) {
					logger.info("Method : getTotalAlt starts");

					List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
					JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alt")
								.setParameter("district", districtId).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();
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
					logger.info("Method : getTotalAlt ends" + response);
					return response;
				}

				// Total Alt Drill down Dao
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAltDrilldown(String districtId,
						String value,String fromDate, String toDate) {
					logger.info("Method : getAltDrilldown starts");
					List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
					JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alt_drilldown")
								.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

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
					logger.info("Method : getAltDrilldown ends" + response);
					return response;
				}

				/*
				 * Total alt  Ag grid
				 *
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestCmDashboardModel>> getAltAggrid(String district, String value1, String value2,
						String fromDate, String toDate) {
					logger.info("Method : getAltAggrid starts");
					List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

					JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_alt_aggrid")
								.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
								.setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

						for (Object[] m : x) {
							RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
							req.add(reqemp);
							resp.setBody(req);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : getAltAggrid ends");
					return resp;
				}

				
				

				// Total Ast
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAst(String district,
						String fromDate, String toDate) {
					logger.info("Method : getTotalAst starts");

					List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
					JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
					logger.info("district" + district);
					logger.info("fromDate" + fromDate);
					logger.info("toDate" + toDate);
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_ast")
								.setParameter("district", district).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();
						for (Object[] m : x) {
							DMDashboardGraphicalModel reqemp = new DMDashboardGraphicalModel(null, null, null, m[0], null, null,
									null, m[1]);
							logger.info("reqemp" + reqemp);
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
					logger.info("Method : getTotalAst ends" + response);
					return response;
				}

				// Total Ast Drill down Dao
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAstDrilldown(String districtId,
						String value,String fromDate, String toDate) {
					logger.info("Method : getAstDrilldown starts");
					List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
					JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_ast_drilldown")
								.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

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
					logger.info("Method : getAstDrilldown ends" + response);
					return response;
				}

				/*
				 * Total ast  Ag grid
				 *
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestCmDashboardModel>> getAstAggrid(String district, String value1, String value2,String fromDate, String toDate) {
					logger.info("Method : getAstAggrid starts");
					List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

					JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_ast_aggrid")
								.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate)
								.getResultList();

						for (Object[] m : x) {
							RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
							req.add(reqemp);
							resp.setBody(req);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : getAstAggrid ends");
					return resp;
				}

				// Total Bilirubin
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBilirubin(String district,
						String fromDate, String toDate) {
					logger.info("Method : getTotalBilirubin starts");
					List<DMDashboardGraphicalModel> req = new ArrayList<DMDashboardGraphicalModel>();
					JsonResponse<List<DMDashboardGraphicalModel>> resp = new JsonResponse<List<DMDashboardGraphicalModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bilirubin")
								.setParameter("district", district).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();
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
					logger.info("Method : getTotalBilirubin ends" + response);
					return response;
				}
          //Total Bilirubin Drilldown
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getBilirubinDrilldown(String districtId,
						String value,String fromDate, String toDate) {
					logger.info("Method : getBilirubinDrilldown starts");
					List<CMDashboardGraphicalModel> req = new ArrayList<CMDashboardGraphicalModel>();
					JsonResponse<List<CMDashboardGraphicalModel>> resp = new JsonResponse<List<CMDashboardGraphicalModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bilirubin_drilldown")
								.setParameter("districtId", districtId).setParameter("value", value).setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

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
					logger.info("Method : getBilirubinDrilldown ends" + response);
					return response;
				}
           //Bilirubin Aggrid
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestCmDashboardModel>> getBilirubinAggrid(String district, String value1, String value2,String fromDate, String toDate) {
					logger.info("Method : getBilirubinAggrid starts");
					List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

					JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dm_dashboard_testwise_bilirubin_aggrid")
								.setParameter("district", district).setParameter("value1", value1).setParameter("value2", value2)
								.setParameter("fromDate", fromDate)
								.setParameter("toDate", toDate).getResultList();

						for (Object[] m : x) {
							RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
							req.add(reqemp);
							resp.setBody(req);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : getBilirubinAggrid ends");
					return resp;
				}
				
				
				
				
				
	
}
