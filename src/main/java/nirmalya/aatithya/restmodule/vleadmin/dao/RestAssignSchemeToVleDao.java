package nirmalya.aatithya.restmodule.vleadmin.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.GenerateAssignSchemeToVleParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.common.utils.LabTestGenerateParameter;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.vleadmin.model.RestSchemeToVleAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class RestAssignSchemeToVleDao {
	Logger logger = LoggerFactory.getLogger(RestAssignSchemeToVleDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestSchemeToVleAssignModel>>> addAssignVle(List<RestSchemeToVleAssignModel> restSchemeToVleAssignModel) {
		logger.info("Method : addAssignVle starts");
		JsonResponse<List<RestSchemeToVleAssignModel>> resp = new JsonResponse<List<RestSchemeToVleAssignModel>>();
		List<RestSchemeToVleAssignModel> listData = new ArrayList<RestSchemeToVleAssignModel>();
	
		try {
			String value = GenerateAssignSchemeToVleParameter.getVleAssign(restSchemeToVleAssignModel);
					if (restSchemeToVleAssignModel.get(0).getAssignId() == null || restSchemeToVleAssignModel.get(0).getAssignId() == "") {
						logger.info("value = "+restSchemeToVleAssignModel.get(0).getAssignId());
				List<String> x = em.createNamedStoredProcedureQuery("vle_to_scheme_add").setParameter("value", value)
				
				.getResultList();
			} 
		}
		catch (Exception e) {
			e.printStackTrace();
			logger.error("addAssignVle" + e.getMessage());
			try {
				String[] err = serverDao.errorProcedureCall(e);
				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
				logger.error("addAssignVle" + e.getMessage());
			}
		}
		resp.setBody(listData);
		ResponseEntity<JsonResponse<List<RestSchemeToVleAssignModel>>> response = new ResponseEntity<JsonResponse<List<RestSchemeToVleAssignModel>>>(
				resp, HttpStatus.CREATED);
		
		logger.info("Method : addAssignVle ends");
		return response;
	}
	
	/*
	 * For Scheme to Vle List View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestSchemeToVleAssignModel>> getSchemetoVleList() {
		logger.info("Method : getSchemetoVleList Dao starts");

		List<RestSchemeToVleAssignModel> getAllemployee = new ArrayList<RestSchemeToVleAssignModel>();
		JsonResponse<List<RestSchemeToVleAssignModel>> resp = new JsonResponse<List<RestSchemeToVleAssignModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_scheme_to_vle_list").getResultList();
			for (Object[] m : x) {
				
				RestSchemeToVleAssignModel viewdemo = new RestSchemeToVleAssignModel(null, m[0], m[1], m[2], null, m[3], m[4],
						null, null, m[5],null, m[6],m[7]);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getSchemetoVleList" + e.getMessage());
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getSchemetoVleList Dao ends");
		return resp;
	}
}
