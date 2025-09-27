package nirmalya.aatithya.restmodule.adminorganization.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminCalenderModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorProfileModel;

@Repository
public class RestAdminCalenderDao {
	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(RestAdminCalenderDao.class);
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getDaychange(String id) {

		logger.info("Method : getDaychange starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_day_change").setParameter("date", id)
					.getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), m[2].toString());
				stateList.add(dropDownModel);
				System.out.println("stateList" + stateList);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDaychange ends");
		return resp;
	}
	/*
	 * Add Admin Calender
	 */
	public JsonResponse<Object> addAdminCalender(RestAdminCalenderModel restAdminCalenderModel) {
		logger.info("Method : addAdminCalender starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			if (restAdminCalenderModel.getAdminId() == null) {
				em.createNamedStoredProcedureQuery("admin_calender_add")
						.setParameter("p_getCountry", restAdminCalenderModel.getCountry())
						.setParameter("p_getState", restAdminCalenderModel.getState())
						.setParameter("p_getDist", restAdminCalenderModel.getDist())
						.setParameter("p_getCity", restAdminCalenderModel.getCity())
						.setParameter("p_getDate", restAdminCalenderModel.getDate())
						.setParameter("p_getChangeDay", restAdminCalenderModel.getChangeDay())
						.setParameter("p_getDocName", restAdminCalenderModel.getDocName())
						.setParameter("p_getFileupload", restAdminCalenderModel.getFileupload())
						.setParameter("p_getUserId", restAdminCalenderModel.getUserId())

						.execute();
			} else {
			
			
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
		logger.info("Method : addAdminCalender ends");
		return resp;
	}

}
