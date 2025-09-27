package nirmalya.aatithya.restmodule.vlelab.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestTestReportDao;
import nirmalya.aatithya.restmodule.lab.model.RestTestReportModel;
import nirmalya.aatithya.restmodule.patient.model.RestLabTestReportModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientTestNameModel;

@Repository
public class RestVleLabTestReportDao {
	Logger logger = LoggerFactory.getLogger(RestVleLabTestReportDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	// View Test Report
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestTestReportModel>> viewLabTestReportDao(String id, Integer pageno) {
			logger.info("Method : viewLabTestReportDao starts"+id);
			List<RestTestReportModel> patientdetails = new ArrayList<RestTestReportModel>();

			JsonResponse<List<RestTestReportModel>> resp = new JsonResponse<List<RestTestReportModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_view_details_vlelab")
						.setParameter("labid", id).setParameter("pageno", pageno).getResultList();

				for (Object[] m : x) {

					/*
					 * String data = null; if (m[6] != null) { data = m[6].toString(); }
					 */
					RestTestReportModel reqEdit = new RestTestReportModel(m[0].toString(), m[1], m[2], m[3], m[4], m[5],
							m[6], m[7], null, null, null, null, null, m[8], m[9], m[10], m[11], m[12], m[13], m[14],
							m[15], m[16], m[17]);

					patientdetails.add(reqEdit);
					resp.setBody(patientdetails);
				}
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewLabTestReportDao ends"+resp);

			return resp;
		}
		/**************************************
		 * Rest start function for agGrid to get search patient list Dao
		 *****************************/
		public List<RestTestReportModel> veiwSearchPatientVlelab(String id, Integer pageno, String searchValue) {
			// TODO Auto-generated method stub
			logger.info("Method in Dao: veiwSearchPatientVlelab ends");
			List<RestTestReportModel> res = new ArrayList<RestTestReportModel>();
			try {
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_view_search_details_vlelab")
						.setParameter("labid", id).setParameter("pageno", pageno).setParameter("p_searchValue", searchValue)
						.getResultList();
				for (Object[] m : x) {
					
					/*
					 * RestTestReportModel reqEdit = new RestTestReportModel(m[0].toString(), m[1],
					 * m[2], m[3], m[4], m[5], m[6], m[7], null, null, null, null, null, m[8], m[9],
					 * m[10], m[11], m[12], m[13], m[14], m[15], m[16], m[17],m[18]);
					 */
					
					
					RestTestReportModel list = new RestTestReportModel(m[0].toString(), m[1], null, null, null, null, m[2],
							null, null, null, null, null, null, m[3], m[4], m[5], m[6], null, null, null,m[7],m[8],m[9]);
					res.add(list);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method in Dao: veiwSearchPatientVlelab ends");
			return res;
		}
		
		
		/**
		 * DAO Function for add comment model models
		 *
		 */

		public JsonResponse<Object> updateSmsStatusVlelab(String id, String date, String status) {
			logger.info("Method : DAO updateSmsStatusVlelab starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();

			if (date != null && date != "") {
				date = DateFormatter.getStringDate(date);
			}

			try {
				em.createNamedStoredProcedureQuery("lab_update_sms_status_vlelab").setParameter("patientid", id)
						.setParameter("testdate", date).setParameter("status", status).execute();

			} catch (Exception e) {
				try {
					String[] err = serverDao.errorProcedureCall(e);
					System.out.println(err);
					resp.setCode(err[0]);
					resp.setMessage(err[1]);

				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}

			logger.info("Method : DAO updateSmsStatusVlelab ends");
			return resp;
		}
		
		//get nadi date
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> getnadidateListDao(String id) {

			logger.info("Method : getnadidateList Dao starts");
			List<DropDownModel> nadidateLis = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("patient_test_nadi_date").setParameter("piid", id)
						.getResultList();
				for (Object[] m : x) {
					DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString());
					nadidateLis.add(dropDownModel);
					resp.setBody(nadidateLis);
				}
					if (nadidateLis.size() > 0) {
						resp.setCode("success");
						resp.setMessage("Data fetched successfully");
					} else {
						resp.setCode("failed");
						resp.setMessage("Data not found");
					}
			} catch (Exception e) {
				e.printStackTrace();

			
			}

			logger.info("Method : getnadidateList Dao ends"+resp);
			return resp;
		}

}
