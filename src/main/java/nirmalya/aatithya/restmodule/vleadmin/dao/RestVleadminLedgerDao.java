package nirmalya.aatithya.restmodule.vleadmin.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vle.dao.RestLedgerDao;
import nirmalya.aatithya.restmodule.vlelab.model.RestLedgerModel;

@Repository
public class RestVleadminLedgerDao {
	Logger logger = LoggerFactory.getLogger(RestVleadminLedgerDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLedgerModel>> getAllLedger(String id) {

		logger.info("Method : getAllLedger Dao starts");
		List<RestLedgerModel> ledger = new ArrayList<RestLedgerModel>();
		JsonResponse<List<RestLedgerModel>> resp = new JsonResponse<List<RestLedgerModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vleadmin_ledger_list").setParameter("p_enteredby", id)
					.getResultList();
			for (Object[] m : x) {
				RestLedgerModel so = new RestLedgerModel(m[0], m[1], m[2], m[3], m[4], m[5],m[6],m[7],m[8],m[9],m[10],m[11],m[12]);
			
				
				ledger.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(ledger);
		System.out.println("respppp"+resp);
		logger.info("Method : getAllLedger Dao ends"+resp);

		return resp;

	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLedgerModel>> getledgerDetailsAdmin(String id,String patientId) {

		logger.info("Method : getledgerDetailsAdmin Dao starts"+patientId);
		List<RestLedgerModel> ledger = new ArrayList<RestLedgerModel>();
		JsonResponse<List<RestLedgerModel>> resp = new JsonResponse<List<RestLedgerModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vleadmin_ledger_list_vle")
					.setParameter("p_enteredby", id)
					.setParameter("p_patientId", patientId)
					.getResultList();
			for (Object[] m : x) {
				RestLedgerModel so = new RestLedgerModel(m[0], m[1], m[2], m[3], m[4], m[5]);
			
				
				ledger.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(ledger);
		
		logger.info("Method : getledgerDetailsAdmin Dao ends"+resp);

		return resp;

	}
	
	//search for from data to data
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLedgerModel>> gettransactionvleadminlist(String fromDate, String toDate) {
		logger.info("Method : gettransactionvleadminlist Dao starts");
		List<RestLedgerModel> transdetails = new ArrayList<RestLedgerModel>();
		JsonResponse<List<RestLedgerModel>> resp = new JsonResponse<List<RestLedgerModel>>();
		try {
		
			List<Object[]> x = em.createNamedStoredProcedureQuery("vleadmin_ledger_list_details")
					.setParameter("fromDate", fromDate).setParameter("toDate", toDate)
					.getResultList();
			for (Object[] m : x) {

				RestLedgerModel data = new RestLedgerModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], m[9],
						m[10], m[11], m[12]);

				transdetails.add(data);
				
				
			}
	
			resp.setBody(transdetails);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.info("Method : gettransactionvleadminlist Dao ends"+resp);

		return resp;

	}
	

	
	
}
