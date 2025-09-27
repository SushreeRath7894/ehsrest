package nirmalya.aatithya.restmodule.vle.dao;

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
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.dao.DmDashboardDao;
import nirmalya.aatithya.restmodule.vle.model.RestVleDashboardModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleBillingModel;
@Repository
public class RestVleDashboardDao {
	Logger logger = LoggerFactory.getLogger(DmDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	// count test details

		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<RestVleDashboardModel>> getVleCountDetails(String id) {
			logger.info("Method : getVleCountDetails starts");
			RestVleDashboardModel req = new RestVleDashboardModel();
			JsonResponse<RestVleDashboardModel> resp = new JsonResponse<RestVleDashboardModel>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("vle_dashboard_count_test_details")
						.setParameter("id", id)
						.getResultList();
				for (Object[] m : x) {
					RestVleDashboardModel countDetails = new RestVleDashboardModel(m[0], m[1], m[2], m[3], m[4],m[5]);
					req = countDetails;
				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<RestVleDashboardModel>> response = new ResponseEntity<JsonResponse<RestVleDashboardModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getVleCountDetails ends" + response);
			return response;
		}
		

		/*
		 * Get Amount Vle
		 * 
		 * 
		 */
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<RestVleDashboardModel>> getSchemeAmountVle(String id) {

			logger.info("Method : getSchemeAmountVle Dao starts");
			RestVleDashboardModel schemeAmount = new RestVleDashboardModel();
			JsonResponse<RestVleDashboardModel> resp = new JsonResponse<RestVleDashboardModel>();
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("vle_scheme_amount_rechrage").setParameter("id", id)
						.getResultList();
				for (Object m : x) {
					RestVleDashboardModel res = new RestVleDashboardModel(m, null,null,null,null,null);

					schemeAmount = res;
				}

				resp.setBody(schemeAmount);

			} catch (Exception e) {
				e.printStackTrace();
			}
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<RestVleDashboardModel>> response = new ResponseEntity<JsonResponse<RestVleDashboardModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getSchemeAmountVle Dao ends");

			return response;

		}
		@SuppressWarnings("unchecked")
		public JsonResponse<Object> addRecharge(RestVleDashboardModel restVleDashboardModel) {

			logger.info("Method : addRecharge starts"+restVleDashboardModel);
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				if (restVleDashboardModel.getUserId() != null) {
					
					List<Object[]> x= em.createNamedStoredProcedureQuery("vle_recharge_add")
							.setParameter("p_userId", restVleDashboardModel.getUserId())
							.setParameter("p_schemeAmt", restVleDashboardModel.getSchemeAmt())
							.setParameter("p_cash", restVleDashboardModel.getCash())
							.setParameter("p_cardno", restVleDashboardModel.getCardno())
							.setParameter("p_month", restVleDashboardModel.getMonth())
							.setParameter("p_year", restVleDashboardModel.getYear())
							.setParameter("p_cvv", restVleDashboardModel.getCvv()).getResultList();
				
					} 
				else {
					
				}
				
			} catch (Exception e) {
				logger.info("addRecharge: " + e );
				try {
					String[] err = serverDao.errorProcedureCall(e);

					resp.setCode(err[0]);
					resp.setMessage(err[1]);

				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
			logger.info("Method : addRecharge ends"+resp);
			return resp;
		}
}
