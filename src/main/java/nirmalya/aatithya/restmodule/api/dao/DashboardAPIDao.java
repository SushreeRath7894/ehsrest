package nirmalya.aatithya.restmodule.api.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.model.DashboardAPIModel;
import nirmalya.aatithya.restmodule.api.model.RestPatientTestNameModelAPI;
import nirmalya.aatithya.restmodule.api.model.RestPatientTestResultModelAPI;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@Repository
public class DashboardAPIDao {

	@Autowired
	EntityManager em;
	
	@Autowired
	EnvironmentVaribles env;
	
	Logger logger = LoggerFactory.getLogger(DashboardAPIDao.class);
	

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DashboardAPIModel>>> testDetailsListDao(String userid,String mob,String name) {
		logger.info("Method : testDetailsListDao starts");
		List<DashboardAPIModel> patienttestdetails = new ArrayList<DashboardAPIModel>();
		JsonResponse<List<DashboardAPIModel>> jsonResponse = new JsonResponse<List<DashboardAPIModel>>();

		try {
	
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_get_test_report_api")
					.setParameter("userid", userid)
					.setParameter("mob", mob)
					.setParameter("name", name).getResultList();

			for (Object[] m : x) {

				DashboardAPIModel reqEdit = new DashboardAPIModel(m[0], m[1], m[2]);
				patienttestdetails.add(reqEdit);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
			if (patienttestdetails.isEmpty()==false) {
				List<RestPatientTestNameModelAPI> testgroups = new ArrayList<RestPatientTestNameModelAPI>();
				String patientid = patienttestdetails.get(0).getPatientId();
				try {
	
					List<Object[]> x1 = em.createNamedStoredProcedureQuery("dashboard_patient_test_names_api")
							.setParameter("userid", patientid)
							.setParameter("mob", mob)
							.setParameter("name", name).getResultList();
					for (Object[] m : x1) {
	
						RestPatientTestNameModelAPI testGrp = new RestPatientTestNameModelAPI(m[0], m[1]);
						testgroups.add(testGrp);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				for (RestPatientTestNameModelAPI m : testgroups) {
					List<RestPatientTestResultModelAPI> testnames = new ArrayList<RestPatientTestResultModelAPI>();
					String groupname = m.getTestGroupName();
					try {
	
						List<Object[]> x2 = em.createNamedStoredProcedureQuery("dashboard_patient_test_results_api")
								.setParameter("groupname", groupname)
								.setParameter("userid", patientid)
								.setParameter("mob", mob)
								.setParameter("name", name).getResultList();
						for (Object[] n : x2) {
	
							RestPatientTestResultModelAPI result = new RestPatientTestResultModelAPI(n[0], n[1],n[2],n[3]);
							testnames.add(result);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					m.setTestlist(testnames);
				}
				patienttestdetails.get(0).setTestgroup(testgroups);
				jsonResponse.setBody(patienttestdetails);
			}else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}
				
			
		if (patienttestdetails.size() > 0) {
			jsonResponse.setCode("success");
			jsonResponse.setMessage("Data Fetched Successfully");
		} else {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage("Data not found");
		}
		ResponseEntity<JsonResponse<List<DashboardAPIModel>>> response = new ResponseEntity<JsonResponse<List<DashboardAPIModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println("DaOOOOO================"+response);
		logger.info("Method : testDetailsListDao ends");

		return response;
	}
}
