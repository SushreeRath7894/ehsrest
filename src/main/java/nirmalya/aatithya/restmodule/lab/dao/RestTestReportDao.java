package nirmalya.aatithya.restmodule.lab.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.GenerateTestReportParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.model.RestTestReportModel;

@Repository
public class RestTestReportDao {

	Logger logger = LoggerFactory.getLogger(RestTestReportDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	// Test Group
	@SuppressWarnings("unchecked")
	public List<DropDownModel> testGroupNameTypeLists() {
		logger.info("Method : testGroupNameTypeLists Dao starts");

		List<DropDownModel> getTestGroupNameLists = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_report_groupname").getResultList();

			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(null, m[1]);
				getTestGroupNameLists.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : testGroupNameTypeLists Dao ends");

		return getTestGroupNameLists;
	}

	// Test Group For Machine Type
	@SuppressWarnings("unchecked")
	public List<DropDownModel> testGroupNameMachineTypeLists() {
		logger.info("Method : testGroupNameMachineTypeLists Dao starts");

		List<DropDownModel> getTestGroupNameLists = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_report_groupname_machinetype")
					.getResultList();

			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(null, m[1]);
				getTestGroupNameLists.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : testGroupNameMachineTypeLists Dao ends");

		return getTestGroupNameLists;
	}

	// Machine Type Lists
	@SuppressWarnings("unchecked")
	public List<DropDownModel> machineTypeListDao() {
		logger.info("Method : machineTypeList Dao starts");

		List<DropDownModel> getTestGroupNameLists = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("user_machinetype_lists").getResultList();

			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				getTestGroupNameLists.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : machineTypeList Dao ends");

		return getTestGroupNameLists;
	}

	/*
	 * Test Report Details
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestReportModel>> getReportTypeDao(String id, String mType) {
		logger.info("Method : getReportTypeDao starts");

		List<RestTestReportModel> patientdetails = new ArrayList<RestTestReportModel>();

		JsonResponse<List<RestTestReportModel>> resp = new JsonResponse<List<RestTestReportModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_report_by_grpName")
					.setParameter("grpId", id).setParameter("mType", mType).getResultList();
			for (Object[] m : x) {
				RestTestReportModel reqEdit = new RestTestReportModel(null, null, null, null, null, null, null, null,
						m[0], m[1], m[2], m[3], m[4], null, null, null, null, null, null, null,null,null,null);
				patientdetails.add(reqEdit);
				resp.setBody(patientdetails);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getReportTypeDao ends");
		return resp;
	}
	// save Test Report

	public JsonResponse<List<RestTestReportModel>> addLabTestReportDao(List<RestTestReportModel> testReport) {
		logger.info("Method : addLabTestReportDao starts");

		JsonResponse<List<RestTestReportModel>> resp = new JsonResponse<List<RestTestReportModel>>();
		List<RestTestReportModel> listData = new ArrayList<RestTestReportModel>();

		try {

			String value = GenerateTestReportParameter.getAddTestReportParam(testReport);
			em.createNamedStoredProcedureQuery("user_test_report_add_report").setParameter("p_testSubQuery", value)
					.setParameter("p_id", testReport.get(0).getPatientId()).execute();

		} catch (Exception e) {
			resp.setCode("Failed");
			resp.setMessage(e.getLocalizedMessage());
			e.printStackTrace();

		}

		resp.setBody(listData);

		logger.info("Method : addLabTestReportDao ends");
		return resp;
	}

	// View Test Report
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestTestReportModel>> viewLabTestReportDao(String id, Integer pageno) {
		logger.info("Method : viewLabTestReportDao starts");
		List<RestTestReportModel> patientdetails = new ArrayList<RestTestReportModel>();

		JsonResponse<List<RestTestReportModel>> resp = new JsonResponse<List<RestTestReportModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_view_details")
					.setParameter("labid", id).setParameter("pageno", pageno).getResultList();

			for (Object[] m : x) {

				/*
				 * String data = null; if (m[6] != null) { data = m[6].toString(); }
				 */
				RestTestReportModel reqEdit = new RestTestReportModel(m[0].toString(), m[1], m[2], m[3], m[4], m[5],
						m[6], m[7], null, null, null, null, null, m[8], m[9], m[10], m[11], m[12], m[13], m[14],m[15], m[16], m[17]);

				/*
				 * Object patientId, Object patientName, Object age, Object gender, Object
				 * weight, Object height, Object mob, Object phc Object email,Object date,Object
				 * reportStatus, Object smsStatus,Object totalPageno
				 * 
				 */
				patientdetails.add(reqEdit);
				resp.setBody(patientdetails);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("2222123dfgwsdfsdf" + resp);
		logger.info("Method : viewLabTestReportDao ends");

		return resp;
	}

	// View Test Report
	/*
	 * @SuppressWarnings("unchecked") public JsonResponse<List<RestTestReportModel>>
	 * viewLabTestReportApproveDao(String id,Integer pageno) {
	 * logger.info("Method : viewLabTestReportApproveDao starts");
	 * List<RestTestReportModel> patientdetails = new
	 * ArrayList<RestTestReportModel>();
	 * 
	 * JsonResponse<List<RestTestReportModel>> resp = new
	 * JsonResponse<List<RestTestReportModel>>();
	 * 
	 * try { List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("user_patient_test_view_details_approve")
	 * .setParameter("labid", id).setParameter("pageno", pageno).getResultList();
	 * 
	 * for (Object[] m : x) {
	 * 
	 * 
	 * 
	 * String data = null; if (m[6] != null) { data = m[6].toString(); }
	 * 
	 * RestTestReportModel reqEdit = new RestTestReportModel(m[0].toString(),
	 * m[1],m[2], m[3], m[4], m[5], m[6],
	 * m[7],null,null,null,null,null,m[8],m[9],m[10], m[11],m[12],m[13],m[14]);
	 * 
	 * 
	 * 
	 * Object patientId, Object patientName, Object age, Object gender, Object
	 * weight, Object height, Object mob, Object phc Object email,Object date,Object
	 * reportStatus, Object smsStatus,Object totalPageno
	 * 
	 * 
	 * System.out.println("2222123sdfgbh"+reqEdit); patientdetails.add(reqEdit);
	 * resp.setBody(patientdetails);
	 * System.out.println("2222123dfgwsdfsdf"+patientdetails); }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * logger.info("Method : viewLabTestReportApproveDao ends");
	 * 
	 * return resp; }
	 */
	/**
	 * DAO Function for add comment model models
	 *
	 */

	public JsonResponse<Object> updateSmsStatusDao(String id, String date, String status) {
		logger.info("Method : DAO updateSmsStatusDao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		if (date != null && date != "") {
			date = DateFormatter.getStringDate(date);
		}

		try {
			em.createNamedStoredProcedureQuery("lab_update_sms_status").setParameter("patientid", id)
					.setParameter("testdate", date).setParameter("status", status).execute();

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

	/**************************************
	 * Rest start function for agGrid to get search patient list Dao
	 *****************************/
	public List<RestTestReportModel> veiwSearchPatientDao(String id, Integer pageno, String searchValue) {
		// TODO Auto-generated method stub
		logger.info("Method in Dao: veiwSearchPatientDao ends");
		List<RestTestReportModel> res = new ArrayList<RestTestReportModel>();
		try {
			@SuppressWarnings("unchecked")
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_test_view_search_details")
					.setParameter("labid", id).setParameter("pageno", pageno).setParameter("p_searchValue", searchValue)
					.getResultList();
			for (Object[] m : x) {
				RestTestReportModel list = new RestTestReportModel(m[0].toString(), m[1], m[2], m[3], m[4], m[5],
						m[6], m[7], null, null, null, null, null, m[8], m[9], m[10], m[11],null,null,null,m[12], m[13],m[14]);
				res.add(list);
			}
			/*Object patientId, Object patientName, Object age, Object gender, Object weight,
			Object height, Object mob, Object phc,
			Object email,Object date,Object reportStatus, Object smsStatus,Object totalPageno,Object approvedBy, Object approvedStatus,
			Object regDt*/
			
			/*m[0].toString(), m[1], null, null, null, null, m[2],
			null, null, null, null, null, null, m[3], m[4], m[5], m[6], null, null, null,m[7]*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method in Dao: veiwSearchPatientDao ends");
		return res;
	}

	/*
	 * machine type list wise group name
	 */

	// District list

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getMachineTypeListsDao(String id) {

		logger.info("Method : getMachineTypeListsDao starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_test_report_groupname_machinetype")
					.setParameter("machineId", id).getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString());
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getMachineTypeListsDao ends");
		return resp;
	}
}
