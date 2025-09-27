package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import nirmalya.aatithya.restmodule.api.dao.CheckDuplicateDao;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.controller.RestFitnessVediosController;
import nirmalya.aatithya.restmodule.patient.model.RestFitnessVediosModel;
import nirmalya.aatithya.restmodule.util.StringUtil;

@Repository
public class FitnessVediosDao {
	Logger logger = LoggerFactory.getLogger(FitnessVediosDao.class);
	
	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passEncoder;

	@Autowired
	CheckDuplicateDao checkDuplicateDao;


	public JsonResponse<List<RestFitnessVediosModel>> FitnessVediosViews() {
		logger.info("Method : fitnessVedioDataView Dao starts");

		List<RestFitnessVediosModel> getAllemployee = new ArrayList<RestFitnessVediosModel>();
		JsonResponse<List<RestFitnessVediosModel>> resp = new JsonResponse<List<RestFitnessVediosModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_fitness_vedio_data").getResultList();
			for (Object[] m : x) {
									
				RestFitnessVediosModel  viewdemo = new RestFitnessVediosModel(m[0], m[1], m[2]);
			System.out.println("fitnessVedioDataView in daoooo------------"+viewdemo);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
			resp.setCode("success");
			resp.setMessage("Data Feltched Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		resp.setBody(getAllemployee);
		System.out.println("fitnessVedioDataView  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : fitnessVedioDataView Dao ends");
		return resp;
	}


	public JsonResponse<Object> addFitnessVedios(RestFitnessVediosModel employee) {
		logger.info("Method : addFitnessVedios Dao starts"+employee);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			if (StringUtil.isNull(employee.getId())) {
				
				 List<Object[]> x = em.createNamedStoredProcedureQuery("fitness_vedio_add")
				  .setParameter("p_id", employee.getId())
				  .setParameter("p_title", employee.getTitle())
				  .setParameter("p_vedio", employee.getVediourl()).getResultList();
				
			}
			else {
				List<Object[]> x = em.createNamedStoredProcedureQuery("fitness_vedio_modify")
						.setParameter("p_id", employee.getId())
						  .setParameter("p_title", employee.getTitle())
						  .setParameter("p_vedio", employee.getVediourl()).getResultList();
			}

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : addFitnessVedios Dao ends"+resp);
		return resp;
	}


	public JsonResponse<RestFitnessVediosModel> FitnessVediosEdit(String id) {
		logger.info("Method : FitnessVediosEdit Dao starts");

		RestFitnessVediosModel getAllemployee = new RestFitnessVediosModel();
		JsonResponse<RestFitnessVediosModel> resp = new JsonResponse<RestFitnessVediosModel>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("fitness_vedio_edit")
					.setParameter("p_id", id).getResultList();
			for (Object[] m : x) {
									
				  getAllemployee = new RestFitnessVediosModel(m[0], m[1], m[2]);
			System.out.println("FitnessVediosEdit in daoooo------------"+getAllemployee);
			 								
		//getAllemployee.add(viewdemo);
				
				
			}
			resp.setCode("success");
			resp.setMessage("Data Feltched Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		resp.setBody(getAllemployee);
		System.out.println("FitnessVediosEdit  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : FitnessVediosEdit Dao ends");
		return resp;
	}

}
