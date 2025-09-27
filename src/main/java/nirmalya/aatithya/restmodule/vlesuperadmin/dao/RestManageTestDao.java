package nirmalya.aatithya.restmodule.vlesuperadmin.dao;

import java.util.ArrayList;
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
import nirmalya.aatithya.restmodule.lab.dao.RestLabManageTestDao;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.patient.model.RestImmunizationModel;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestSchemeToVleAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class RestManageTestDao {
	Logger logger = LoggerFactory.getLogger(RestManageTestDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;


	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleListModel>> getAllTestnameListView() {
		logger.info("Method : getAllTestnameListView Dao starts");

		List<RestVleListModel> getAllemployee = new ArrayList<RestVleListModel>();
		JsonResponse<List<RestVleListModel>> resp = new JsonResponse<List<RestVleListModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_name_list_scheme").getResultList();
			for (Object[] m : x) {
				
				RestVleListModel viewdemo = new RestVleListModel(null,m[0],m[1],m[2],m[3],m[4],null,null,null,null,null,null,null,null);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllTestnameListView Dao ends"+resp);
		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestManageTestModel>> getAllTestnameListsViewDao() {
		logger.info("Method : getAllTestnameListsView Dao starts");

		List<RestManageTestModel> getAllemployee = new ArrayList<RestManageTestModel>();
		JsonResponse<List<RestManageTestModel>> resp = new JsonResponse<List<RestManageTestModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_test_name_lists").getResultList();
			for (Object[] m : x) {
				
				RestManageTestModel viewdemo = new RestManageTestModel(m[0],m[1],m[2],m[3]);
			 								
		getAllemployee.add(viewdemo);
					
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllTestnameListsView Dao ends"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestManageTestModel>> addTestList(RestManageTestModel restManageTestModel) {
		logger.info("Method : addLabTest starts");
		RestManageTestModel pur = new RestManageTestModel();
		JsonResponse<RestManageTestModel> resp = new JsonResponse<RestManageTestModel>();
		
		try {
			if (StringUtil.isNull(restManageTestModel.getTestId())) {

				em.createNamedStoredProcedureQuery("vle_test_add")
				.setParameter("p_grpname", restManageTestModel.getGroupName())
				.setParameter("p_testname", restManageTestModel.getTestName())
				.setParameter("p_tsestprc", restManageTestModel.getGroupPrice())
				.setParameter("p_type", restManageTestModel.getType())
				.execute();

			}
			else {
				
				em.createNamedStoredProcedureQuery("vle_test_modify")
				.setParameter("p_slNo", restManageTestModel.getTestId())
				.setParameter("p_grpname", restManageTestModel.getSchemeName())
				.setParameter("p_testname", restManageTestModel.getSchemeType())
				.setParameter("p_tsestprc", restManageTestModel.getSchemePrice())
				.execute();
				
			}

		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);
				
				System.out.println("DAO"+pur);

				resp.setBody(pur);


			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestManageTestModel>> response = new ResponseEntity<JsonResponse<RestManageTestModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : addLabTest ends");
		return response;
	}
	
	
	
	
	// Package list
		@SuppressWarnings("unchecked")
		public List<DropDownModel> getSchemeList() {
			logger.info("Method : getSchemeList Dao starts");

			List<DropDownModel> getSchemeList = new ArrayList<DropDownModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("user_scheme_list").getResultList();

				for (Object[] m : x) {

					DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), null);
					getSchemeList.add(dropDownModel);
				}

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("getSchemeList: " + e.getMessage());
			}
			logger.info("Method : getSchemeList Dao ends" + getSchemeList);

			return getSchemeList;
		}
		

		/*
		 * For Scheme to Vle List View
		 */
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestManageTestModel>> getSchemeLists() {
			logger.info("Method : getSchemeLists Dao starts");

			List<RestManageTestModel> getAllemployee = new ArrayList<RestManageTestModel>();
			JsonResponse<List<RestManageTestModel>> resp = new JsonResponse<List<RestManageTestModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_test_list_view").getResultList();
				for (Object[] m : x) {
					
					RestManageTestModel viewdemo = new RestManageTestModel(null, m[0], null, m[1], m[2], m[3], m[4],
							m[5], m[6], m[7],m[8]);
				 		
			getAllemployee.add(viewdemo);
					
					
				}
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("getSchemeLists" + e.getMessage());
			}
			resp.setBody(getAllemployee);
			logger.info("Method : getSchemeLists Dao ends"+resp);
			return resp;
		}
}
