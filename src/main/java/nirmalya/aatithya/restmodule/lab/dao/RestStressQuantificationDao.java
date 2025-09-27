package nirmalya.aatithya.restmodule.lab.dao;

import java.util.Base64;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.dao.TestAppointmentDao;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorProfileModel;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.lab.model.RestStressQuantificationModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.DocumentUpload;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class RestStressQuantificationDao {

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	PasswordEncoder passEncoder;

	@Autowired
	EnvironmentVaribles env;
	

	@Autowired
	DocumentUpload documentUpload;

	Logger logger = LoggerFactory.getLogger(RestStressQuantificationDao.class);
	
	
	public JsonResponse<Object> addStressQuantifier(RestStressQuantificationModel dataa) {
		logger.info("Method : addStressQuantifier starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			if(!StringUtil.isNull(dataa.getPatientId())) {
				logger.info("sdfdsad"+!StringUtil.isNull(dataa.getPatientId()));
				logger.info("getPatientId"+dataa.getPatientId());
				em.createNamedStoredProcedureQuery("save_stress_test_report_datas")
				.setParameter("p_uid", dataa.getPatientId()).
				setParameter("p_file", dataa.getFile())
				.execute();
			}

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
		logger.info("Method : addStressQuantifier ends"+resp);
		return resp;
	}
	
	
	/*
	 * public ResponseEntity<JsonResponse<Object>>
	 * addStressQuantifier(RestStressQuantificationModel data) {
	 * logger.info("Method : addStressQuantifier Dao starts");
	 * 
	 * JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
	 * 
	 * Boolean validation = true; if (data.getuHIdNo() == null || data.getuHIdNo()
	 * == "") { validation = false; jsonResponse.setMessage("User id Required"); }
	 * 
	 * 
	 * try {
	 * 
	 * if (data.getuHIdNo() != null || data.getuHIdNo() != "") {
	 * 
	 * @SuppressWarnings("unchecked") List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("save_stress_test_report_datas")
	 * .setParameter("p_uid", data.getuHIdNo()). setParameter("p_file",
	 * data.getFile()) .getResultList();
	 * 
	 * 
	 * System.out.println(data);
	 * 
	 * }
	 * 
	 * 
	 * }
	 * 
	 * catch (Exception e) { jsonResponse.setCode("failed");
	 * jsonResponse.setMessage(e.getMessage()); e.printStackTrace(); }
	 * 
	 * 
	 * ResponseEntity<JsonResponse<Object>> response = new
	 * ResponseEntity<JsonResponse<Object>>(jsonResponse, HttpStatus.OK);
	 * 
	 * logger.info("Method : addStressQuantifier Dao ends"+response); return
	 * response;
	 * 
	 * }
	 */

}
