package nirmalya.aatithya.restmodule.ehsadmin.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.GenerateEquipmentConfigurationParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.common.utils.LabTestGenerateParameter;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.ehsadmin.model.RestEquipmentConfigurationModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class RestEquipmentConfigurationDao {
	Logger logger = LoggerFactory.getLogger(RestEquipmentConfigurationDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	// Vle list
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getvleList() {
		logger.info("Method : getvleList Dao starts");

		List<DropDownModel> getvleList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_list").getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1], null);
				getvleList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getvleList Dao ends");
		return getvleList;
	}

	// Scheme list

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getSchemeList(String id) {

		logger.info("Method : getSchemeList starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_list").setParameter("vleId", id)
					.getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), null);
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getSchemeList ends");
		return resp;
	}

	// Package list

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getPackageList(String id,String vleIds) {

		logger.info("Method : getPackageList starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("package_list")
					.setParameter("schemeId", id)
					.setParameter("vleIds", vleIds)
					.getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), null);
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getPackageList ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestEquipmentConfigurationModel>> viewTestEquipment(String id,String vleIds) {

		logger.info("Method : viewTestEquipment starts");
		List<RestEquipmentConfigurationModel> stateList = new ArrayList<RestEquipmentConfigurationModel>();
		JsonResponse<List<RestEquipmentConfigurationModel>> resp = new JsonResponse<List<RestEquipmentConfigurationModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("equipment_test_list")
					.setParameter("packageId", id)
					.setParameter("vleIds", vleIds)
					.getResultList();
			for (Object[] m : x) {
				RestEquipmentConfigurationModel dropDownModel = new RestEquipmentConfigurationModel(null, m[0], m[1],
						m[2], m[3], null, null);
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewTestEquipment ends" + resp);
		return resp;
	}

	// Vle list
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getVendorList() {
		logger.info("Method : getVendorList Dao starts");

		List<DropDownModel> getvleList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vendor_list").getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1], null);
				getvleList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getVendorList Dao ends");
		return getvleList;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestEquipmentConfigurationModel>>> addEquipment(
			List<RestEquipmentConfigurationModel> restEquipmentConfigurationModel) {
		logger.info("Method : addEquipment starts");
		JsonResponse<List<RestEquipmentConfigurationModel>> resp = new JsonResponse<List<RestEquipmentConfigurationModel>>();
		List<RestEquipmentConfigurationModel> listData = new ArrayList<RestEquipmentConfigurationModel>();
		try {
			String value = GenerateEquipmentConfigurationParameter.getEquipmentParam(restEquipmentConfigurationModel);
			logger.info("value = " + value);
			if (StringUtil.isNull(restEquipmentConfigurationModel.get(0).getEquipmentId())) {
				List<String> x = em.createNamedStoredProcedureQuery("equipment_add").setParameter("value", value)
						.getResultList();
				System.out.println(x.get(0));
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
			}
		}
		resp.setBody(listData);
		ResponseEntity<JsonResponse<List<RestEquipmentConfigurationModel>>> response = new ResponseEntity<JsonResponse<List<RestEquipmentConfigurationModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : addEquipment ends");
		return response;
	}
	
	/*
	 * For Equipment Configuration View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestEquipmentConfigurationModel>> getViewEquipmentConfiguration() {
		logger.info("Method : getViewEquipmentConfiguration Dao starts");

		List<RestEquipmentConfigurationModel> getAllemployee = new ArrayList<RestEquipmentConfigurationModel>();
		JsonResponse<List<RestEquipmentConfigurationModel>> resp = new JsonResponse<List<RestEquipmentConfigurationModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("equipment_configuration_list").getResultList();
			for (Object[] m : x) {
				
				RestEquipmentConfigurationModel viewdemo = new RestEquipmentConfigurationModel(m[0], m[1], m[2], m[3]);
		getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getViewEquipmentConfiguration Dao ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestEquipmentConfigurationModel>> viewEquipmentWiseTestList(String packageId) {
		logger.info("Method : viewEquipmentWiseTestList starts");
		List<RestEquipmentConfigurationModel> patientdetails = new ArrayList<RestEquipmentConfigurationModel>();

		JsonResponse<List<RestEquipmentConfigurationModel>> resp = new JsonResponse<List<RestEquipmentConfigurationModel>>();

	
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vendor_wise_test_details").setParameter("packageId", packageId).getResultList();

			for (Object[] m : x) {
				try {

					RestEquipmentConfigurationModel reqEdit = new RestEquipmentConfigurationModel(null, null,m[0], null,
							m[1], null, null);

					patientdetails.add(reqEdit);
					resp.setBody(patientdetails);
				} catch (Exception e1) {
					e1.printStackTrace();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewEquipmentWiseTestList ends"+resp);
		return resp;
	}
	
	//drop down alacart test
	

	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestEquipmentConfigurationModel>> restgetAlacartTestListDao(String id,String vleIds) {

		logger.info("Method : viewTestEquipment starts");
		List<RestEquipmentConfigurationModel> stateList = new ArrayList<RestEquipmentConfigurationModel>();
		JsonResponse<List<RestEquipmentConfigurationModel>> resp = new JsonResponse<List<RestEquipmentConfigurationModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_alacart_list")
					.setParameter("p_id", id)
					.setParameter("vleIds", vleIds)
					.getResultList();
			for (Object[] m : x) {
				RestEquipmentConfigurationModel dropDownModel = new RestEquipmentConfigurationModel(m[0], m[1],m[2]);
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewTestEquipment ends" + resp);
		return resp;
	}

	
}
