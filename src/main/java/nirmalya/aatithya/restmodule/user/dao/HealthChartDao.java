package nirmalya.aatithya.restmodule.user.dao;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;

@Repository
public class HealthChartDao {

	Logger logger = LoggerFactory.getLogger(HealthChartDao.class);

	@Autowired
	EntityManager em;

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addManualTestReportData(Map<String,Object> map) {
		logger.info("Method : addManualTestReportData Dao starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("wp_add_manual_test_data")
					.setParameter("p_patient_id", map.get("patient_id"))
					.setParameter("p_screening_date", map.get("screening_date"))
					.setParameter("p_screening_time", map.get("screening_time"))
					.setParameter("p_test_group", map.get("test_group"))
					.setParameter("p_test_name", map.get("test_name"))
					.setParameter("p_test_value", map.get("value") != null ? Double.parseDouble(map.get("value").toString()) : null)
					.setParameter("p_flag", map.get("flag"))
					.getResultList();

			if(x.size() > 0) {
				if(Integer.parseInt((String) x.get(0)[0]) == 0) {
					resp.setCode("success");
					resp.setMessage("Test Data Saved Successfully");
				} else {
					resp.setCode("failed");
					resp.setMessage((String) x.get(0)[1]);
				}
			} else {
				resp.setCode("failed");
				resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
			}
			

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}
		
		logger.info("Method : addManualTestReportData Dao ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> getTestDataSet(Map<String,Object> map) {
		logger.info("Method : getTestDataSet Dao starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_test_data_set")
					.setParameter("p_patient_id", map.get("patient_id"))
					.setParameter("p_screening_from_date", map.get("screening_from_date"))
					.setParameter("p_screening_to_date", map.get("screening_to_date"))
					.setParameter("p_test_group", map.get("test_group"))
					.setParameter("p_test_name", map.get("test_name"))
					.setParameter("p_data_for", map.get("datafor"))
					.getResultList();
			
			if(x.size() > 0) {
				resp.setBody(x.get(0));
				resp.setCode("success");
				resp.setMessage("Data Fetched Successfully");
			} else {
				resp.setCode("failed");
				resp.setMessage(ApiResponseMessage.NO_DATA_FOUND);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}
		
		logger.info("Method : getTestDataSet Dao ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> getTestListForHealthChart(String uhid) {
		logger.info("Method : getTestListForHealthChart Dao starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_test_list_for_health_chart")
					.setParameter("p_patient_id", uhid)
					.getResultList();
			
			if(x.size() > 0) {
				resp.setBody(x);
				resp.setCode("success");
				resp.setMessage("Data Fetched Successfully");
			} else {
				resp.setCode("failed");
				resp.setMessage(ApiResponseMessage.NO_DATA_FOUND);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}
		
		logger.info("Method : getTestListForHealthChart Dao ends");
		return resp;
	}
}
