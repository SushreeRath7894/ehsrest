package nirmalya.aatithya.restmodule.pathologist.dao;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestTestReportDao;
@Repository
public class RestTestViewDetailsDao {
	

	Logger logger = LoggerFactory.getLogger(RestTestViewDetailsDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	
	public JsonResponse<Object> saveApproveDao( String userid,String id, String date) {
		logger.info("Method : DAO updateSmsStatusDao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		
//		
//		if(date !=null && date != "") {
//			date = DateFormatter.getStringDate(date);
//		}
		
		try {
			Object s = em.createNamedStoredProcedureQuery("pathologist_approve_test")
			.setParameter("userid", userid)
			.setParameter("patientid", id)
			.setParameter("testdate", date)
			.getSingleResult();
			System.out.println(" s : "+s.toString());
			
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

		logger.info("Method : DAO updateSmsStatusDao ends");
		return resp;
	}
}
