package nirmalya.aatithya.restmodule.bpo.dao;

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

import nirmalya.aatithya.restmodule.bpo.model.RestBpoDashboardModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.doctor.model.RestOpdMasterModel;
import nirmalya.aatithya.restmodule.lab.model.HealthScreeningRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestLabTestReportModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;
import nirmalya.aatithya.restmodule.util.Util;
@Repository
public class RestBpoDashboardDao {
	Logger logger = LoggerFactory.getLogger(RestBpoDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	// Dashboard  GetIdd list
	@SuppressWarnings("unchecked")
	public List<RestBpoDashboardModel> dpostateIdGet(String id) {
		logger.info("Method : dpostateIdGet Dao starts");
		List<RestBpoDashboardModel> dpostateIdGet = new ArrayList<RestBpoDashboardModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_dashboard_get_idd").setParameter("collectorid", id).getResultList();

			for (Object[] m : x) {

				RestBpoDashboardModel dropDownModel = new RestBpoDashboardModel(m[0].toString(), m[1], m[2],m[3],m[4],m[5],m[6],m[7],null,null,null);
				dpostateIdGet.add(dropDownModel);

			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("dpostateIdGet:-  "+e.getMessage());
		}
		logger.info("Method : dpostateIdGet Dao ends"+dpostateIdGet);

		return dpostateIdGet;
	}

	//count test details
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestBpoDashboardModel>> countTestDetailsDao(String district) {
		logger.info("Method : countTestDetailsDao starts");
		RestBpoDashboardModel req = new RestBpoDashboardModel();
		JsonResponse<RestBpoDashboardModel> resp = new JsonResponse<RestBpoDashboardModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_dashboard_count_test_details")
					.setParameter("district", district).getResultList();
			for (Object[] m : x) {
				RestBpoDashboardModel countDetails = new RestBpoDashboardModel(m[0], m[1], null, null, null, null,
						null, null,m[2],m[3],m[4]);			
				req=countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		} 

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestBpoDashboardModel>> response = new ResponseEntity<JsonResponse<RestBpoDashboardModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		
		logger.info("Method : countTestDetailsDao ends"+response)	;
		return response;
	}
			/*
			 * Bpo Ag grid
			 */
	public JsonResponse<List<RestBpoDashboardModel>> getBpoAggrid() {
		logger.info("Method : getBpoAggrid starts");
		List<RestBpoDashboardModel> patientdetails = new ArrayList<RestBpoDashboardModel>();
		
		JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();

		try {
			@SuppressWarnings("unchecked")
			List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_dashboard_aggrid_details").getResultList();

			for (Object[] m : x) {

				RestBpoDashboardModel reqEdit = new RestBpoDashboardModel(m[0].toString(), m[1],null,null,null);
				patientdetails.add(reqEdit);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
			
		
		resp.setBody(patientdetails);
		logger.info("Method : getBpoAggrid ends"+resp);

		return resp;
	}
	
	/*
	 * Total registration details
	 *
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestBpoDashboardModel>> getBpoAggrid(String district) {
		logger.info("Method : getBpoAggrid starts");
		List<RestBpoDashboardModel> req = new ArrayList<RestBpoDashboardModel>();						
		JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_dashboard_aggrid_details")
			.setParameter("district", district).getResultList();
			for (Object[] m : x) {			
				RestBpoDashboardModel reqemp = new RestBpoDashboardModel(m[0],m[1],m[2], m[3],m[4], m[5],m[6],null,null,null);
				
				req.add(reqemp);
			}
			resp.setBody(req);	
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getBpoAggrid ends");
		return resp;
	}
	
	// AutoSearch
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestBpoDashboardModel>> getOrganisationAutoSearch(String id) {
			logger.info("Method : getOrganisationAutoSearch starts"+id);
			List<RestBpoDashboardModel> orgNameList = new ArrayList<RestBpoDashboardModel>();
			JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_organisation_autosearch")
						.setParameter("searchValue", id).getResultList();
				for (Object[] m : x) {

					RestBpoDashboardModel dropDownModel = new RestBpoDashboardModel(m[0].toString(),m[1],null, null,null, null,null,null,null,null);
					orgNameList.add(dropDownModel);
				}
				resp.setBody(orgNameList);
			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : getOrganisationAutoSearch ends"+resp);
			return resp;
		}
		
		// add opdmaster details
		public JsonResponse<Object> saveAgGrid(RestBpoDashboardModel restBpoDashboardModel) {
			logger.info("Method : saveAgGrid starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				if (restBpoDashboardModel.getId() == null || restBpoDashboardModel.getId()=="") {
					
					em.createNamedStoredProcedureQuery("bpo_add_details")
					        .setParameter("p_getRegdno", restBpoDashboardModel.getRegdno())
							.setParameter("p_getPatName", restBpoDashboardModel.getUserId())
							.setParameter("p_getOwnName", restBpoDashboardModel.getOwnName())
							.setParameter("p_getPatMob", restBpoDashboardModel.getPatMob())
							.setParameter("p_getRevenueid", restBpoDashboardModel.getRevenueid())
							.setParameter("p_getDate", restBpoDashboardModel.getDate())
							.setParameter("p_getTime", restBpoDashboardModel.getTime())
							.setParameter("p_getRemarks", restBpoDashboardModel.getRemarks())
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

			logger.info("Method : saveAgGrid ends"+resp);
			return resp;
		}
		
		public JsonResponse<List<RestBpoDashboardModel>> getDashboardDetails(String id) {
			logger.info("Method : getDashboardDetails starts");
			List<RestBpoDashboardModel> patientdetails = new ArrayList<RestBpoDashboardModel>();
			
			JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();

			try {
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("bpo_dashboard_view")
						.setParameter("patientid", id).getResultList();

				for (Object[] m : x) {

					Object TODATE = null;
					if (m[3] != null) {
						TODATE = m[3].toString();
					}

					RestBpoDashboardModel reqEdit = new RestBpoDashboardModel(m[0], m[1], m[2], null,null);
					patientdetails.add(reqEdit);
				}
			
			} catch (Exception e) {
				e.printStackTrace();
			}
				
			
			resp.setBody(patientdetails);
			logger.info("Method : getDashboardDetails ends"+resp);

			return resp;
		}
		

		/*
		 * Total registration details
		 *
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestBpoDashboardModel>> getBpoDetails() {
			logger.info("Method : getBpoDetails starts");
			List<RestBpoDashboardModel> req = new ArrayList<RestBpoDashboardModel>();						
			JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("callcenter_view_details").getResultList();
				for (Object[] m : x) {			
					RestBpoDashboardModel reqemp = new RestBpoDashboardModel(m[0],m[1],m[2], m[3],m[4], m[5],m[6],m[7],m[8],m[9]);
					
					
					req.add(reqemp);
				}
				resp.setBody(req);	
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getBpoDetails ends");
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<RestBpoDashboardModel>> viewpatientinfoDao(String id) {
			logger.info("Method : editpatientnew starts");

			RestBpoDashboardModel req = new RestBpoDashboardModel();
			JsonResponse<RestBpoDashboardModel> resp = new JsonResponse<RestBpoDashboardModel>();

			try {

				// Integer id2 = Integer.parseInt(id);

				List<Object[]> x = em.createNamedStoredProcedureQuery("callcenter_patient_information")
						.setParameter("apptid", id).getResultList();

				for (Object[] m : x) {

					RestBpoDashboardModel reqemp = new RestBpoDashboardModel(m[0], m[1], m[2], m[3],m[4],null,null,null,null,null,null);
				
					req = reqemp;

				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<RestBpoDashboardModel>> response = new ResponseEntity<JsonResponse<RestBpoDashboardModel>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : editpatientnew ends");
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestBpoDashboardModel>> getPatientWiseView(String id) {
			logger.info("Method : getPatientWiseView starts");
			List<RestBpoDashboardModel> req = new ArrayList<RestBpoDashboardModel>();						
			JsonResponse<List<RestBpoDashboardModel>> resp = new JsonResponse<List<RestBpoDashboardModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("callcenter_patient_wise_view").setParameter("apptid", id).getResultList();
				for (Object[] m : x) {			
					RestBpoDashboardModel reqemp = new RestBpoDashboardModel(m[0],m[1],m[2], m[3],null, null,null,null,null,null);
					
					
					req.add(reqemp);
				}
				resp.setBody(req);	
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getPatientWiseView ends");
			return resp;
		}
}
