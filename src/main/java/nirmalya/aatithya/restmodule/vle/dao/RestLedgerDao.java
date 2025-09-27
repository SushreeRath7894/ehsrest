package nirmalya.aatithya.restmodule.vle.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vlelab.model.RestLedgerModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;

@Repository
public class RestLedgerDao {
	Logger logger = LoggerFactory.getLogger(RestLedgerDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLedgerModel>> getAllLedgerList(String id) {

		logger.info("Method : getAllLedgerList Dao starts");
		List<RestLedgerModel> ledger = new ArrayList<RestLedgerModel>();
		JsonResponse<List<RestLedgerModel>> resp = new JsonResponse<List<RestLedgerModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vle_ledger_patient_list").setParameter("p_enteredby", id)
					.getResultList();
			for (Object[] m : x) {
				RestLedgerModel so = new RestLedgerModel(m[0], m[1], m[2], m[3], m[4], m[5],m[6],m[7],m[8],m[9],m[10],m[11],m[12]);
			
				
				ledger.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(ledger);
		
		logger.info("Method : getAllLedgerList Dao ends"+resp);

		return resp;

	}
	
	//search for from data to data
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLedgerModel>> gettransactionlist(String fromDate, String toDate, String userId) {

		logger.info("Method : gettransactionlist Dao starts");
		List<RestLedgerModel> ledger = new ArrayList<RestLedgerModel>();
		JsonResponse<List<RestLedgerModel>> resp = new JsonResponse<List<RestLedgerModel>>();
		try {
		
			List<Object[]> x = em.createNamedStoredProcedureQuery("ledger_transaction_list_details")
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate).setParameter("userId", userId)
					.getResultList();
			for (Object[] m : x) {
				RestLedgerModel data = new RestLedgerModel(m[0], m[1], m[2], m[3], m[4], m[5],m[6],m[7],m[8],m[9],m[10],m[11],m[12]);
				
				ledger.add(data);
				
			}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(ledger);
		System.out.println("======>>>>>"+resp);
		logger.info("Method : gettransactionlist Dao ends"+resp);

		return resp;

	}
	
}
