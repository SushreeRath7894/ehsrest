package nirmalya.aatithya.restmodule.vleadmin.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.GenerateVleEquipmentAssignParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.common.utils.LabTestGenerateParameter;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleEquipmentAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class VleEquipmentAssignDao {
	Logger logger = LoggerFactory.getLogger(VleEquipmentAssignDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
//Add equipment to test
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestVleEquipmentAssignModel>>> addequipmentAssignDao(
			List<RestVleEquipmentAssignModel> restVleEquipmentAssignModel) {
		logger.info("Method : addequipmentAssign Dao starts");
		JsonResponse<List<RestVleEquipmentAssignModel>> resp = new JsonResponse<List<RestVleEquipmentAssignModel>>();
		List<RestVleEquipmentAssignModel> listData = new ArrayList<RestVleEquipmentAssignModel>();
		try {
			String value = GenerateVleEquipmentAssignParameter.getEquipmentAddParam(restVleEquipmentAssignModel);
			if (restVleEquipmentAssignModel.get(0).getId() == null) {
				em.createNamedStoredProcedureQuery("vle_equipment_add").setParameter("value", value).execute();
			} else {
			}
		} catch (Exception e) {
			e.printStackTrace();
			try {
				String[] err = serverDao.errorProcedureCall(e);
				resp.setCode(err[0]);
				resp.setMessage(err[1]);
			} catch (Exception e1) {
				e1.printStackTrace();
				logger.error("getlab: " + e.getMessage());
			}
		}
		resp.setBody(listData);
		ResponseEntity<JsonResponse<List<RestVleEquipmentAssignModel>>> response = new ResponseEntity<JsonResponse<List<RestVleEquipmentAssignModel>>>(
				resp, HttpStatus.CREATED);
		logger.info("Method : addequipmentAssign Dao ends");
		return response;
	}
//view testList
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleEquipmentAssignModel>> getAllTestnameEquipment() {
		logger.info("Method : getAllTestnameEquipment Dao starts");

		List<RestVleEquipmentAssignModel> getAllemployee = new ArrayList<RestVleEquipmentAssignModel>();
		JsonResponse<List<RestVleEquipmentAssignModel>> resp = new JsonResponse<List<RestVleEquipmentAssignModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("equipment_test_name_lists").getResultList();
			for (Object[] m : x) {
				
				RestVleEquipmentAssignModel viewdemo = new RestVleEquipmentAssignModel(null, null, null, null,
						m[0], m[1],m[2], m[3]);
				
										
		getAllemployee.add(viewdemo);
					
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllTestnameEquipment Dao ends"+resp);
		return resp;
	}
//view equipment list	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleEquipmentAssignModel>> getMachineListAssign() {
		logger.info("Method : getMachineListAssign Dao starts");

		List<RestVleEquipmentAssignModel> getAllemployee = new ArrayList<RestVleEquipmentAssignModel>();
		JsonResponse<List<RestVleEquipmentAssignModel>> resp = new JsonResponse<List<RestVleEquipmentAssignModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_vle_assign_list").getResultList();
			for (Object[] m : x) {
				
				RestVleEquipmentAssignModel viewdemo = new RestVleEquipmentAssignModel(m[0], m[1], m[2], null,
						null, null,null, null);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getMachineListAssign Dao ends"+resp);
		return resp;
	}
	

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleEquipmentAssignModel>> getMachineAssignedListDao() {
		logger.info("Method : getMachineAssignedList Dao starts");

		List<RestVleEquipmentAssignModel> getAllemployee = new ArrayList<RestVleEquipmentAssignModel>();
		JsonResponse<List<RestVleEquipmentAssignModel>> resp = new JsonResponse<List<RestVleEquipmentAssignModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_equipment_assigned_list").getResultList();
			for (Object[] m : x) {
				
				RestVleEquipmentAssignModel viewdemo = new RestVleEquipmentAssignModel(m[0], m[1], m[2]);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getMachineAssignedList Dao ends"+resp);
		return resp;
	}
	
}
