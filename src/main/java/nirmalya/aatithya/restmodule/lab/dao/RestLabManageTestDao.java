package nirmalya.aatithya.restmodule.lab.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.common.utils.LabTestGenerateParameter;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.util.StringUtil;

@Repository
public class RestLabManageTestDao {
	Logger logger = LoggerFactory.getLogger(RestLabManageTestDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;

	// Package list
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getPackage() {
		logger.info("Method : getPackage Dao starts");

		List<DropDownModel> getPackage = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("user_group_list").getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), null);
				getPackage.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getPackage: " + e.getMessage());
		}
		logger.info("Method : getPackage Dao ends" + getPackage);

		return getPackage;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getTestList(String packagelist) {
		logger.info("Method : getTestList starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_testname_list")
					.setParameter("packagelist", packagelist).getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString());
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getTestList: " + e.getMessage());
		}
		logger.info("Method : getTestList ends" + resp);
		return resp;
	}


	
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestLabManageTestModel>>> addLabTest(List<RestLabManageTestModel> restQuotationNewModel) {
		logger.info("Method : addLabTest starts");
		JsonResponse<List<RestLabManageTestModel>> resp = new JsonResponse<List<RestLabManageTestModel>>();
		List<RestLabManageTestModel> listData = new ArrayList<RestLabManageTestModel>();
		try {
			String value = LabTestGenerateParameter.getLabParam(restQuotationNewModel);
		
				if (StringUtil.isNull(restQuotationNewModel.get(0).getTestId())){
				em.createNamedStoredProcedureQuery("lab_test_add").setParameter("value", value).execute();						
			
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
		ResponseEntity<JsonResponse<List<RestLabManageTestModel>>> response = new ResponseEntity<JsonResponse<List<RestLabManageTestModel>>>(
				resp, HttpStatus.CREATED);
		
		logger.info("Method : addLabTest ends");
		return response;
	}
	 
	/*
	 * For Package View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLabManageTestModel>> viewPackageList(String id) {
		logger.info("Method : viewPackageList Dao starts");
		List<RestLabManageTestModel> getAllemployee = new ArrayList<RestLabManageTestModel>();
		JsonResponse<List<RestLabManageTestModel>> resp = new JsonResponse<List<RestLabManageTestModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("lab_packagelist_view").setParameter("userid", id)
					.getResultList();
			for (Object[] m : x) {

				RestLabManageTestModel viewdemo = new RestLabManageTestModel(null,  null,null,
						m[0].toString(), null,null, m[1].toString(),  m[2].toString(),m[3].toString(),null,null,null,null,null);			
				getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPackageList: " + e.getMessage());
		}
		resp.setBody(getAllemployee);
		logger.info("Method : viewPackageList Dao ends");
		return resp;
	}

	/*
	 * Post mapping for Add Package
	 */
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> viewPackageAdd(RestLabManageTestModel restLabManageTestModel) {
		logger.info("Method : viewPackageAdd starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
				if (StringUtil.isNull(restLabManageTestModel.getPackageId())){
				List<Object[]> x = em.createNamedStoredProcedureQuery("lab_package_add")
						.setParameter("p_getTestName", restLabManageTestModel.getTestName())
						.setParameter("p_getPackagePrice", restLabManageTestModel.getPackagePrice())
						.setParameter("p_getTestDiscount", restLabManageTestModel.getTestDiscount())
						.setParameter("p_getLabId", restLabManageTestModel.getLabId()).getResultList();		
			}

		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);
				resp.setCode(err[0]);
				resp.setMessage(err[1]);
				logger.error(resp.getMessage());

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : viewPackageAdd ends");
		return resp;
	}
}
