package nirmalya.aatithya.restmodule.pm.dao;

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
import nirmalya.aatithya.restmodule.pm.model.RestHieDashboardModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@Repository
public class RestCountryDashboardDao {
	Logger logger = LoggerFactory.getLogger(RestCountryDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	//count test details
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestHieDashboardModel>> getCountCountryDashboard(String country,String date,String type) {
		logger.info("Method : getCountCountryDashboard starts");

		RestHieDashboardModel req = new RestHieDashboardModel();
		JsonResponse<RestHieDashboardModel> resp = new JsonResponse<RestHieDashboardModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("country_dashboard_view_count")
					.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
			for (Object[] m : x) {
				RestHieDashboardModel countDetails = new RestHieDashboardModel(m[0],m[1],m[2],m[3],m[4],m[5],m[6],m[7]);
				
				req=countDetails;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		} 

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");
		ResponseEntity<JsonResponse<RestHieDashboardModel>> response = new ResponseEntity<JsonResponse<RestHieDashboardModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getCountCountryDashboard ends"+response);
		return response;
	}
	
	// Total Medical Emergencies
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalMedicalEmergency(String country,
			String date, String type) {
		logger.info("Method : getTotalMedicalEmergency starts");

		List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
		JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_medical_emergencies")
					.setParameter("country", country).setParameter("date", date).setParameter("type", type)
					.getResultList();
			for (Object[] m : x) {

				RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0], m[1],null);

				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getTotalMedicalEmergency ends"+response);
		return response;
	}
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAccidentalCases(String country,String date,String type) {
		logger.info("Method : getTotalAccidentalCases starts");

		List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
		JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_accidental_case")
					.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
			for (Object[] m : x) {
				
				RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
				
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		} 

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getTotalAccidentalCases ends"+response);
		return response;
	} 
	
	//Diagnostic Lab
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAmbulanceCalled(String country,String date,String type) {
		logger.info("Method : getTotalAmbulanceCalled starts");

		List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
		JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_ambulance_called")
					.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
			for (Object[] m : x) {
				
				RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
				
				req.add(reqemp);
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : getTotalAmbulanceCalled ends"+response);
		return response;
	}
	
	// Total Organ Donated
	
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalOrganDonated(String country,
				String date, String type) {
			logger.info("Method : getTotalOrganDonated starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_organ_donated")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type)
						.getResultList();
				for (Object[] m : x) {

					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0], m[1],null);

					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalOrganDonated ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalLifeSaved(String country,String date,String type) {
			logger.info("Method : getTotalLifeSaved starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalLifeSaved ends"+response);
			return response;
		}
		//Pathology Lab
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalBloodDonated(String country,String date,String type) {
			logger.info("Method : getTotalBloodDonated starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_blood_donated")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalBloodDonated ends"+response);
			return response;
		}
		
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDeliveries(String country,String date,String type) {
			logger.info("Method : getTotalDeliveries starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_deliveries")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],null);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalDeliveries ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDischarge(String country,String date,String type) {
			logger.info("Method : getTotalDischarge starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalDischarge ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDeath(String country,String date,String type) {
			logger.info("Method : getTotalDeath starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalDeath ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAdmission(String country,String date,String type) {
			logger.info("Method : getTotalAdmission starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_admission")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],null);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalAdmission ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalHealthCardDistributed(String country,String date,String type) {
			logger.info("Method : getTotalHealthCardDistributed starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalHealthCardDistributed ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalWristDistributed(String country,String date,String type) {
			logger.info("Method : getTotalWristDistributed starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalWristDistributed ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientByGender(String country,String date,String type) {
			logger.info("Method : getTotalLifeSaved starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_patient_by_gender")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalPatientByGender ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientHospital(String country,String date,String type) {
			logger.info("Method : getTotalPatientHospital starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_patient_by_hospital")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalPatientHospital ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientDivision(String country,String date,String type) {
			logger.info("Method : getTotalPatientDivision starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_patient_by_division")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalPatientDivision ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientBucket(String country,String date,String type) {
			logger.info("Method : getTotalPatientBucket starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_total_life_saved")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalPatientBucket ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAvgWaitDivision(String country,String date,String type) {
			logger.info("Method : getTotalAvgWaitDivision starts");

			List<RestHieDashboardModel> req = new ArrayList<RestHieDashboardModel>();
			JsonResponse<List<RestHieDashboardModel>> resp = new JsonResponse<List<RestHieDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("mys_dashboard_avg_waiting_time_division")
						.setParameter("country", country).setParameter("date", date).setParameter("type", type).getResultList();
				for (Object[] m : x) {
					
					RestHieDashboardModel reqemp = new RestHieDashboardModel(m[0],m[1],m[2]);
					
					req.add(reqemp);
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> response = new ResponseEntity<JsonResponse<List<RestHieDashboardModel>>>(
					resp, responseHeaders, HttpStatus.CREATED);
			logger.info("Method : getTotalAvgWaitDivision ends"+response);
			return response;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalInsuranceProvider(String country, String value) {
			logger.info("Method : getTotalInsuranceProvider starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalInsuranceProvider ends"+resp);
			return resp;
		}
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalMedicalEmergencyAggrid(String country, String value) {
			logger.info("Method : getTotalMedicalEmergencyAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalMedicalEmergencyAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalAccidentalAggrid(String country, String value) {
			logger.info("Method : getTotalAccidentalAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalAccidentalAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalAmbulanceAggrid(String country, String value) {
			logger.info("Method : getTotalAmbulanceAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalAmbulanceAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalOrganAggrid(String country, String value) {
			logger.info("Method : getTotalOrganAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalOrganAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalLifeSaveAggrid(String country, String value) {
			logger.info("Method : getTotalLifeSaveAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalLifeSaveAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalBloodDonateAggrid(String country, String value) {
			logger.info("Method : getTotalBloodDonateAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalBloodDonateAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalDeliveriesAggrid(String country, String value) {
			logger.info("Method : getTotalDeliveriesAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalDeliveriesAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalDischargeAggrid(String country, String value) {
			logger.info("Method : getTotalDischargeAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalDischargeAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalAdmissionAggrid(String country, String value) {
			logger.info("Method : getTotalAdmissionAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalAdmissionAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalDeathAggrid(String country, String value) {
			logger.info("Method : getTotalDeathAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalDeathAggrid ends"+resp);
			return resp;
		}
		
		/*
		 * @SuppressWarnings("unchecked") public
		 * JsonResponse<List<RestCmDashboardModel>>
		 * getTotalInsuranceProvideAggrid(String country, String value) {
		 * logger.info("Method : getTotalInsuranceProvider starts");
		 * List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();
		 * 
		 * JsonResponse<List<RestCmDashboardModel>> resp = new
		 * JsonResponse<List<RestCmDashboardModel>>();
		 * 
		 * try { List<Object[]> x =
		 * em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
		 * .setParameter("country", country).setParameter("value", value)
		 * .getResultList();
		 * 
		 * for (Object[] m : x) { RestCmDashboardModel reqemp = new
		 * RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]); req.add(reqemp);
		 * resp.setBody(req); }
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 * logger.info("Method : getTotalInsuranceProvider ends"+resp); return resp; }
		 */
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalWristBandAggrid(String country, String value) {
			logger.info("Method : getTotalWristBandAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalWristBandAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalPatientGenderAggrid(String country, String value) {
			logger.info("Method : getTotalPatientGenderAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalPatientGenderAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalPhospitalAggrid(String country, String value) {
			logger.info("Method : getTotalPhospitalAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalPhospitalAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalPatientDivisionAggrid(String country, String value) {
			logger.info("Method : getTotalPatientDivisionAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalPatientDivisionAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalPatientBucketAggrid(String country, String value) {
			logger.info("Method : getTotalPatientBucketAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalPatientBucketAggrid ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestCmDashboardModel>> getTotalAvgWaitingAggrid(String country, String value) {
			logger.info("Method : getTotalAvgWaitingAggrid starts");
			List<RestCmDashboardModel> req = new ArrayList<RestCmDashboardModel>();

			JsonResponse<List<RestCmDashboardModel>> resp = new JsonResponse<List<RestCmDashboardModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("pm_dashboard_total_hospital_count")
						.setParameter("country", country).setParameter("value", value)
						.getResultList();

				for (Object[] m : x) {
					RestCmDashboardModel reqemp = new RestCmDashboardModel(null, m[0], m[1], m[2], null, m[3]);
					req.add(reqemp);
					resp.setBody(req);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getTotalAvgWaitingAggrid ends"+resp);
			return resp;
		}
}
