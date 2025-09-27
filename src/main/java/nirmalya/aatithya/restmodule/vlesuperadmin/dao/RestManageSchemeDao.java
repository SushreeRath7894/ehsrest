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
import nirmalya.aatithya.restmodule.common.utils.GeneratePackageParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestTestListModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class RestManageSchemeDao {
	Logger logger = LoggerFactory.getLogger(RestManageSchemeDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;

	/*
	 * Post mapping for Add Package
	 */

	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> addStakeholder(
			RestManageTestToVleModel restManageTestToVleModel) {
		logger.info("Method : addStakeholder starts");

		JsonResponse<RestManageTestToVleModel> resp = new JsonResponse<RestManageTestToVleModel>();

		try {
			if (StringUtil.isNull(restManageTestToVleModel.getStakeholderId())) {

				em.createNamedStoredProcedureQuery("stakeholder_add")

						.setParameter("p_getStkholderName", restManageTestToVleModel.getStkholderName())
						.setParameter("p_getStkholderAdress", restManageTestToVleModel.getStkholderAdress())
						.setParameter("p_getStkholderMobNo", restManageTestToVleModel.getStkholderMobNo())
						.setParameter("p_getStkholderDesignation", restManageTestToVleModel.getStkholderDesignation())
						.setParameter("p_getStkholderEmail", restManageTestToVleModel.getStkholderEmail())
						.setParameter("p_getPercentage", restManageTestToVleModel.getPercentage()).execute();

			} else {
				em.createNamedStoredProcedureQuery("stakeholder_modify")
						.setParameter("p_stakeholderId", restManageTestToVleModel.getStakeholderId())
						.setParameter("p_getStkholderName", restManageTestToVleModel.getStkholderName())
						.setParameter("p_getStkholderAdress", restManageTestToVleModel.getStkholderAdress())
						.setParameter("p_getStkholderMobNo", restManageTestToVleModel.getStkholderMobNo())
						.setParameter("p_getStkholderDesignation", restManageTestToVleModel.getStkholderDesignation())
						.setParameter("p_getStkholderEmail", restManageTestToVleModel.getStkholderEmail())
						.setParameter("p_getPercentage", restManageTestToVleModel.getPercentage())

						.execute();

			}

		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestManageTestToVleModel>> response = new ResponseEntity<JsonResponse<RestManageTestToVleModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : addStakeholder ends");
		return response;
	}

	/*
	 * For Package View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestListModel>> getStakeHolderView() {
		logger.info("Method : getStakeHolderView Dao starts");
		List<RestTestListModel> getAllemployee = new ArrayList<RestTestListModel>();
		JsonResponse<List<RestTestListModel>> resp = new JsonResponse<List<RestTestListModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("stakeholder_list").getResultList();
			for (Object[] m : x) {

				RestTestListModel viewdemo = new RestTestListModel(m[0], m[1], m[2], null, null, null, null, null,
						null);
				getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getStakeHolderView: " + e.getMessage());
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getStakeHolderView Dao ends");
		return resp;
	}

	/*
	 * Edit Macfos Organization
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> getStakeholderEdit(String stakeholderId) {

		logger.info("Method : getStakeholderEdit Dao starts");
		RestManageTestToVleModel purchaseOrder = new RestManageTestToVleModel();
		JsonResponse<RestManageTestToVleModel> resp = new JsonResponse<RestManageTestToVleModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("stakeholder_edit")
					.setParameter("p_stakeholderId", stakeholderId).getResultList();
			for (Object[] m : x) {
				RestManageTestToVleModel so = new RestManageTestToVleModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
						null, null, null, null, null, null, null, null);

				purchaseOrder = so;
			}

			resp.setBody(purchaseOrder);

		} catch (Exception e) {
			e.printStackTrace();
		}
		// resp.setBody(purchaseOrder);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestManageTestToVleModel>> response = new ResponseEntity<JsonResponse<RestManageTestToVleModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getStakeholderEdit Dao ends");

		return response;

	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addSchemeToVle(RestManageTestToVleModel regdModel) {

		logger.info("Method : addSchemeToVle starts" + regdModel);

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String stakeholderlist = "";

		if (regdModel.getStakelist() != null) {
			if (regdModel.getStakelist().size() > 0) {
				for (RestTestListModel m : regdModel.getStakelist()) {
					String schemeTestId = regdModel.getSchemeId();
					stakeholderlist = stakeholderlist + "(\'" + schemeTestId + "\',\'" + m.getStakeholderId() + "\',\'"
							+ m.getPercentage() + "\'),";

				}
				stakeholderlist = stakeholderlist.substring(0, stakeholderlist.length() - 1);

			}

			else {
				stakeholderlist = "";
			}

		}

		String testList = "";
		String percent = "%";
		if (regdModel.getTestList() != null) {
			if (regdModel.getTestList().size() > 0) {

				for (RestTestListModel m : regdModel.getTestList()) {
					String schemeTestId = regdModel.getSchemeId();
					testList = testList + "(\'" + schemeTestId + "\',\'" + m.getGroupId() + "\',\'"
							+ m.getEhsGenericName() + "\',\'" + m.getGroupId() + "\',\'" + m.getTestId() + "\',\'"
							+ m.getTestNameehs() + "\',\'" + m.getTestPrice() + "\' ),";

				}
				testList = testList.substring(0, testList.length() - 1);

			}

			else {
				testList = "";
			}

		}
		try {
			if (regdModel.getSchemeId() != null) {

				List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_add")
						.setParameter("p_schemeId", regdModel.getSchemeId())
						.setParameter("p_schemeName", regdModel.getSchemeName())
						.setParameter("p_schemeType", regdModel.getSchemeType())
						.setParameter("p_status", regdModel.getStatus())
						.setParameter("p_country", regdModel.getCountrySid())
						.setParameter("p_state", regdModel.getStateSid()).setParameter("p_dist", regdModel.getDistId())
						.setParameter("p_minDeposit", regdModel.getMinDeposit())
						.setParameter("p_minBalance", regdModel.getMinBalance().concat(percent))
						.setParameter("p_percentageWarning", regdModel.getPercentageWarning().concat(percent))
						.setParameter("p_maximumdiscount", regdModel.getMinimumDiscount().concat(percent))
						.setParameter("stakeholderlist", stakeholderlist).setParameter("testList", testList)
						.getResultList();

			} else {

			}

		} catch (Exception e) {
			logger.info("addSchemeToVle: " + e);
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : addSchemeToVle ends" + resp);
		return resp;
	}

// modifyy

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> modifyAssignVle(RestManageTestToVleModel regdModel) {

		logger.info("Method : modifyAssignVle starts" + regdModel);

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String stakeholderlist = "";

		if (regdModel.getStakelist() != null) {
			if (regdModel.getStakelist().size() > 0) {
				for (RestTestListModel m : regdModel.getStakelist()) {
					String schemeTestId = regdModel.getSchemeId();
					stakeholderlist = stakeholderlist + "(\'" + schemeTestId + "\',\'" + m.getStakeholderId() + "\',\'"
							+ m.getPercentage() + "\'),";

				}
				stakeholderlist = stakeholderlist.substring(0, stakeholderlist.length() - 1);

			}

			else {
				stakeholderlist = "";
			}

		}

		String testList = "";

		if (regdModel.getTestList() != null) {
			if (regdModel.getTestList().size() > 0) {

				for (RestTestListModel m : regdModel.getTestList()) {
					String schemeTestId = regdModel.getSchemeId();
					testList = testList + "(\'" + schemeTestId + "\',\'" + m.getGroupId() + "\',\'"
							+ m.getEhsGenericName() + "\',\'" + m.getGroupId() + "\',\'" + m.getTestId() + "\',\'"
							+ m.getTestNameehs() + "\',\'" + m.getTestPrice() + "\' ),";

				}
				testList = testList.substring(0, testList.length() - 1);

			}

			else {
				testList = "";
			}

		}

		String packageList = "";
		String percent = "%";
		if (regdModel.getPackageList() != null) {
			if (regdModel.getPackageList().size() > 0) {

				for (RestTestListModel m : regdModel.getPackageList()) {
					String schemeTestId = regdModel.getSchemeId();
					packageList = packageList + "(\'" + schemeTestId + "\',\'" + m.getVleId() + "\',\'" + m.getGroupId()
							+ "\',\'" + m.getTestPrice() + "\',\'" + m.getTestNameehs() + "\'),";

				}
				packageList = packageList.substring(0, packageList.length() - 1);
				System.out.println("PACKAGE" + packageList);
			}

			else {
				packageList = "";
			}

		}
		try {
			if (regdModel.getSchemeId() != null) {
				System.out.println("MODIFYY");
				logger.info("modify data   " + regdModel);

				List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_modify")
						.setParameter("p_schemeId", regdModel.getSchemeId())
						.setParameter("p_schemeName", regdModel.getSchemeName())
						.setParameter("p_schemeType", regdModel.getSchemeType())
						.setParameter("p_status", regdModel.getStatus())
						.setParameter("p_country", regdModel.getCountrySid())
						.setParameter("p_state", regdModel.getStateSid()).setParameter("p_dist", regdModel.getDistId())
						.setParameter("p_minDeposit", regdModel.getMinDeposit())
						.setParameter("p_minBalance", regdModel.getMinBalance().concat(percent))
						.setParameter("p_percentageWarning", regdModel.getPercentageWarning().concat(percent))
						.setParameter("p_maximumdiscount", regdModel.getMinimumDiscount().concat(percent))
						.setParameter("stakeholderlist", stakeholderlist).setParameter("testList", testList)
						.setParameter("packageList", packageList).getResultList();

			} else {

			}

		} catch (Exception e) {
			logger.info("modifyAssignVle: " + e);
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : modifyAssignVle ends" + resp);
		return resp;
	}

	/*
	 * Post mapping for Add Package
	 */

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> viewPackageAddVle(RestManageTestToVleModel restLabManageTestModel) {
		logger.info("Method : viewPackageAdd starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			if (StringUtil.isNull(restLabManageTestModel.getPckgId())) {
				List<Object[]> x = em.createNamedStoredProcedureQuery("vle_package_add")
						.setParameter("p_getTestName", restLabManageTestModel.getPackageName())
						.setParameter("p_getPackagePrice", restLabManageTestModel.getPckgPrice())
						.setParameter("p_getTestDiscount", restLabManageTestModel.getPackageDiscount())
						.setParameter("p_getLabId", restLabManageTestModel.getVleId()).getResultList();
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

	/*
	 * For Package View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestListModel>> viewPackageListssVle(String selectedRowsString) {
		logger.info("Method : viewPackageListssVle Dao starts" + selectedRowsString);
		List<RestTestListModel> getAllemployee = new ArrayList<RestTestListModel>();
		JsonResponse<List<RestTestListModel>> resp = new JsonResponse<List<RestTestListModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_packagelist_view")
					.setParameter("selectedRowsString", selectedRowsString).getResultList();
			for (Object[] m : x) {

				/*
				 * RestTestListModel viewdemo = new
				 * RestTestListModel(m[0].toString(),m[1].toString(),m[2].toString(),
				 * null,null);
				 */

				RestTestListModel viewdemo = new RestTestListModel(null, null, null, m[0].toString(), m[1].toString(),
						null, null, null, m[2].toString());
				getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPackageListssVle: " + e.getMessage());
		}
		resp.setBody(getAllemployee);
		logger.info("Method : viewPackageListssVle Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestManageTestToVleModel>>> addTestLists(
			List<RestManageTestToVleModel> restManageTestModel) {
		logger.info("Method : addTestLists starts" + restManageTestModel);
		JsonResponse<List<RestManageTestToVleModel>> resp = new JsonResponse<List<RestManageTestToVleModel>>();
		List<RestManageTestToVleModel> listData = new ArrayList<RestManageTestToVleModel>();
		try {
			String value = GeneratePackageParameter.getPackage(restManageTestModel);
			logger.info("value = " + value);
			if (restManageTestModel.get(0).getPckgId() != null) {
				List<String> x = em.createNamedStoredProcedureQuery("package_add_for_scheme")
						.setParameter("value", value).getResultList();
				System.out.println("PKG" + x.get(0));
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
		ResponseEntity<JsonResponse<List<RestManageTestToVleModel>>> response = new ResponseEntity<JsonResponse<List<RestManageTestToVleModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : addTestLists ends");
		return response;
	}

	/*
	 * For Package View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestManageTestToVleModel>> viewSelectTestList() {
		logger.info("Method : viewSelectTestList Dao starts");
		List<RestManageTestToVleModel> getAllemployee = new ArrayList<RestManageTestToVleModel>();
		JsonResponse<List<RestManageTestToVleModel>> resp = new JsonResponse<List<RestManageTestToVleModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_select_test_view").getResultList();
			for (Object[] m : x) {

				RestManageTestToVleModel viewdemo = new RestManageTestToVleModel(m[0].toString(), m[1], m[2].toString(),
						m[3].toString(), m[4]);
				getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewSelectTestList: " + e.getMessage());
		}
		resp.setBody(getAllemployee);
		logger.info("Method : viewSelectTestList Dao ends");
		return resp;
	}

	/*
	 * For Patient Insurance View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestManageTestToVleModel>> getAllSchemeView() {
		logger.info("Method : getAllSchemeView Dao starts");

		List<RestManageTestToVleModel> getAllemployee = new ArrayList<RestManageTestToVleModel>();
		JsonResponse<List<RestManageTestToVleModel>> resp = new JsonResponse<List<RestManageTestToVleModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_view").getResultList();
			for (Object[] m : x) {

				RestManageTestToVleModel viewdemo = new RestManageTestToVleModel(m[0], m[1], m[2], m[3], m[4], m[5]);
				getAllemployee.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllSchemeView Dao ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestManageTestToVleModel>> getMakePakcage(String selectedRowsString) {

		logger.info("Method : getMakePakcage Dao starts" + selectedRowsString);
		RestManageTestToVleModel purchaseOrder = new RestManageTestToVleModel();
		JsonResponse<RestManageTestToVleModel> resp = new JsonResponse<RestManageTestToVleModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_details_edit")
					.setParameter("p_ords", selectedRowsString).getResultList();
			for (Object[] m : x) {
				RestManageTestToVleModel so = new RestManageTestToVleModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
						m[7], m[8], m[9], m[10], m[11], m[12], m[13], m[14]);

				purchaseOrder = so;
			}

			resp.setBody(purchaseOrder);

		} catch (Exception e) {
			e.printStackTrace();
		}
		// resp.setBody(purchaseOrder);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestManageTestToVleModel>> response = new ResponseEntity<JsonResponse<RestManageTestToVleModel>>(
				resp, responseHeaders, HttpStatus.CREATED);

		logger.info("Method : getMakePakcage Dao ends" + response);
		System.out.println("EDITT+++++++" + response);

		return response;

	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestListModel>> viewTestEdit(String selectedRowsString) {
		logger.info("Method : viewTestEdit starts");
		List<RestTestListModel> patientdetails = new ArrayList<RestTestListModel>();

		JsonResponse<List<RestTestListModel>> resp = new JsonResponse<List<RestTestListModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_test_edit_list")
					.setParameter("selectedRowsString", selectedRowsString).getResultList();

			for (Object[] m : x) {
				try {

					/*
					 * RestVleListModel reqEdit = new RestVleListModel(null, m[0], m[1], null, null,
					 * m[2], m[3], null, null, null,null, null);
					 */

					RestTestListModel reqEdit = new RestTestListModel(null, null, null, m[0], m[1], m[2], m[3], m[4],
							m[5]);

					/*
					 * (Object stakeholderId, Object stkholderName, Object percentage, Object vleId,
					 * Object groupId, Object testId, Object ehsGenericName, Object testNameehs,
					 * Object testPrice)
					 */

					patientdetails.add(reqEdit);
					resp.setBody(patientdetails);
				} catch (Exception e1) {
					e1.printStackTrace();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewTestEdit ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestManageTestToVleModel>> viewStakeholderEdit(String selectedRowsString) {
		logger.info("Method : viewStakeholderEdit starts");
		List<RestManageTestToVleModel> patientdetails = new ArrayList<RestManageTestToVleModel>();

		JsonResponse<List<RestManageTestToVleModel>> resp = new JsonResponse<List<RestManageTestToVleModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_stakeholder_edit_list")
					.setParameter("selectedRowsString", selectedRowsString).getResultList();

			for (Object[] m : x) {
				try {

					RestManageTestToVleModel reqEdit = new RestManageTestToVleModel(m[0], m[1], null, null, null, null,
							m[2], null, null, null, null, null, null, null, null);

					patientdetails.add(reqEdit);
					resp.setBody(patientdetails);
				} catch (Exception e1) {
					e1.printStackTrace();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewStakeholderEdit ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleListModel>> viewTestAfterPackage(String pckgId) {
		logger.info("Method : viewTestAfterPackage starts" + pckgId);
		List<RestVleListModel> patientdetails = new ArrayList<RestVleListModel>();

		JsonResponse<List<RestVleListModel>> resp = new JsonResponse<List<RestVleListModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("scheme_test_after_package")
					.setParameter("pckgId", pckgId).getResultList();

			for (Object[] m : x) {
				try {

					RestVleListModel reqEdit = new RestVleListModel(null, m[0], m[1], null, null, m[2], null, null,
							null, null, null, null);

					patientdetails.add(reqEdit);
					resp.setBody(patientdetails);
				} catch (Exception e1) {
					e1.printStackTrace();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewTestAfterPackage ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestListModel>> getAllTestnameListViews() {
		logger.info("Method : getAllTestnameListViews Dao starts");

		List<RestTestListModel> getAllemployee = new ArrayList<RestTestListModel>();
		JsonResponse<List<RestTestListModel>> resp = new JsonResponse<List<RestTestListModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_name_list_scheme").getResultList();
			for (Object[] m : x) {

				RestTestListModel viewdemo = new RestTestListModel(null, null, null, m[0], m[1], m[2], m[3], m[4],
						m[5]);

				getAllemployee.add(viewdemo);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllTestnameListViews Dao ends" + resp);
		return resp;
	}

	// Save

	public ResponseEntity<JsonResponse<Object>> saveProjactDetails(RestTestListModel model) {

		logger.info("Method : saveProjactDetails starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		logger.info("model===" + model);
		try {

			if (model.getProjectId() != null || model.getProjectId() != "") {
				em.createNamedStoredProcedureQuery("projectdetails_add")

						.setParameter("p_getProjectId", model.getProjectId())
						.setParameter("p_getProjectName", model.getProjectName())
						.setParameter("p_getGroupId", model.getGroupId()).setParameter("p_getVleId", model.getVleId())
						.setParameter("p_getPackagePrice", model.getTestPricePackage())
						.setParameter("p_getEGname", model.getEhsGenericName())
						.setParameter("p_getTestName", model.getTestNameehs()).setParameter("p_type", model.getType())
						.setParameter("p_testPrice", model.getTestPrice())
						.setParameter("p_schemeId", model.getSchemeId()).execute();

				resp.setCode("success");
				resp.setMessage("Information save scuccessfully");

			}
		} catch

		(Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode("failed");
				resp.setMessage("Something went wrong");

			} catch (Exception e1) {
				e1.printStackTrace();
				resp.setCode("failed");
				resp.setMessage("Something went wrong");
			}

		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(resp,
				HttpStatus.CREATED);
		logger.info("response===" + response);
		logger.info("Method : saveProjactDetails ends");

		return response;
	}

	// Smoking list dropdown
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestTestListModel>>> getPackageAndTestList(String projectId,String searchValue) {
		logger.info("Method : getPackageAndTestList Dao starts");

		List<RestTestListModel> orgList = new ArrayList<RestTestListModel>();
		JsonResponse<List<RestTestListModel>> jsonResponse = new JsonResponse<List<RestTestListModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_getPackageAndTestList_dropdown")
					.setParameter("projectId", projectId)
					.setParameter("searchValue", searchValue).
					getResultList();
			for (Object[] m : x) {
				RestTestListModel dropDownModel = new RestTestListModel(m[0].toString(), m[1],m[2],m[3],m[4],m[5],m[6],m[7],m[8],m[9]);
				orgList.add(dropDownModel);
			}
			jsonResponse.setBody(orgList);
			jsonResponse.setCode("success");
			jsonResponse.setMessage("Data Fetched Successfully");
		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<RestTestListModel>>> response = new ResponseEntity<JsonResponse<List<RestTestListModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : getPackageAndTestList Dao ends");

		return response;
	}
}
