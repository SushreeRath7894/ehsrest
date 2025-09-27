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
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.adminorganization.dao.RestMacfosNewDao;
import nirmalya.aatithya.restmodule.adminorganization.model.RestMacfosnnnNewModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.GenerateGoodsReceiveNoteParam;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.procurment.model.InventoryGoodsReturnModel;
import nirmalya.aatithya.restmodule.procurment.model.InventoryProductModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@Repository
public class VleListDao {
	Logger logger = LoggerFactory.getLogger(VleListDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	/*
	 *vle list view
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleListModel>> getAllmackfocsViewDao() {
		logger.info("Method : getAllmackfocsView Dao starts");

		List<RestVleListModel> getAllemployee = new ArrayList<RestVleListModel>();
		JsonResponse<List<RestVleListModel>> resp = new JsonResponse<List<RestVleListModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_vle_lists").getResultList();
			for (Object[] m : x) {

				RestVleListModel viewdemo = new RestVleListModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8],
						m[9], m[10], m[11], m[12],m[13]);

				getAllemployee.add(viewdemo);
				logger.info("viewdemo" + viewdemo);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getAllemployee);
		logger.info("Method : getAllmackfocsView Dao ends" + resp);
		return resp;
	}

//vle approve
	@SuppressWarnings("unused")
	public JsonResponse<Object> updatevleApproveDao(String id, String status) {
		logger.info("Method : updatevleApprove Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		System.out.println("status" + status + "id" + id);
		try {

			if (status.equals("null") || status.equals(null) || status.equals("")) {
				logger.info("ghjnmkjnhbfgv");
				em.createNamedStoredProcedureQuery("vle_approve_update").setParameter("vleId", id)
						.setParameter("status", status).execute();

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

		logger.info("Method : updatevleApprove Dao ends");
		return resp;
	}
//vle reject
	@SuppressWarnings("unused")
	public JsonResponse<Object> updatevleRejectDao(String id, String status) {
		logger.info("Method : updatevleApprove Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		System.out.println("status" + status + "id" + id);
		try {

			if (status.equals("null") || status.equals(null) || status.equals("")) {
				logger.info("ghjnmkjnhbfgv");
				em.createNamedStoredProcedureQuery("vle_reject_update").setParameter("vleId", id)
						.setParameter("status", status).execute();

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

		logger.info("Method : updatevleApprove Dao ends");
		return resp;
	}

	/*
	 * @SuppressWarnings("unchecked") public
	 * ResponseEntity<JsonResponse<List<RestVleListModel>>> savetestnameDao(
	 * List<RestVleListModel> restVleListModel) {
	 * logger.info("Method : savetestnameDao starts");
	 * JsonResponse<List<RestVleListModel>> resp = new
	 * JsonResponse<List<RestVleListModel>>(); List<RestVleListModel> listData = new
	 * ArrayList<RestVleListModel>();
	 * 
	 * 
	 * 
	 * 
	 * 
	 * try {
	 * 
	 * String value = ManageTestGenerateParameter.getSaveTest(restVleListModel);
	 * logger.info("value = "+value); if
	 * (!StringUtil.isNull(restVleListModel.get(0).getVleName())){ //
	 * em.createNamedStoredProcedureQuery("update_test_name").setParameter("value",
	 * value) List<String> x =
	 * em.createNamedStoredProcedureQuery("update_testname_through_vleadmin").
	 * setParameter("value", value) .getResultList(); System.out.println(x.get(0));
	 * } else {
	 * 
	 * } } catch (Exception e) { try { String[] err =
	 * serverDao.errorProcedureCall(e); resp.setCode(err[0]);
	 * resp.setMessage(err[1]); } catch (Exception e1) { e1.printStackTrace(); }
	 * e.printStackTrace(); }
	 * 
	 * 
	 * resp.setBody(listData); ResponseEntity<JsonResponse<List<RestVleListModel>>>
	 * response = new ResponseEntity<JsonResponse<List<RestVleListModel>>>( resp,
	 * HttpStatus.CREATED);
	 * 
	 * logger.info("Method : savetestnameDao ends"); return response; }
	 */
}
