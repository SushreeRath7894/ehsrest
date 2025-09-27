package nirmalya.aatithya.restmodule.bloodbank.dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientBloodBankModel;

@Repository
public class BloodBankDashboardDao {
	Logger logger = LoggerFactory.getLogger(BloodBankDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	/**
	 * for getdashboard count
	 *
	 * @return
	 */	
	@SuppressWarnings("unchecked")
	public List<RestPatientBloodBankModel> getBloodBankCountDao(String id) {
		
		logger.info("Method : getBooking starts");
		List<RestPatientBloodBankModel> employmentList = new ArrayList<RestPatientBloodBankModel>();
		
	   	try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("bloodbank_dashboard_count")
					.setParameter("userid", id).getResultList();
			for (Object[] m : x) {
			
				RestPatientBloodBankModel dropDownModel = new RestPatientBloodBankModel(m[0],m[1],m[2],m[3],m[4],m[5],m[6],m[7]);
				employmentList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	   	System.out.println("employmentList" + employmentList);
	   	logger.info("Method : getBooking ends");

		return employmentList;
	}
	/**
	 * for requested patient list
	 *
	 * 
	 */	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestPatientBloodBankModel>> viewBloodRequestPatientsDao(String userid, String date) {
		// TODO Auto-generated method stub
		logger.info("Method : viewBloodRequestPatientsDao Dao starts");

		List<RestPatientBloodBankModel> getPatientList = new ArrayList<RestPatientBloodBankModel>();
		JsonResponse<List<RestPatientBloodBankModel>> resp = new JsonResponse<List<RestPatientBloodBankModel>>();
		System.out.println(userid+", "+date);
		try {	
			List<Object[]> x = em.createNamedStoredProcedureQuery("blood_bank_patient_lists")
																.setParameter("userid",userid)
																.setParameter("p_date",date).getResultList();		
			
			for (Object[] m : x) {	
				String bloodnote = m[7].toString();
				RestPatientBloodBankModel viewdemo = new RestPatientBloodBankModel(m[0],m[1],m[2],m[3],m[4], m[5], m[6], bloodnote);								
				getPatientList.add(viewdemo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("viewBloodRequestPatientsDao" + getPatientList);
		resp.setBody(getPatientList);
		logger.info("Method : viewBloodRequestPatientsDao  Dao ends");
		return resp;
	}
	/**
	 * to update blood bank request status
	 *
	 * 
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> saveBloodBankStatusDao(String orderid,String status, String bloodbankNote) {
		// TODO Auto-generated method stub
				logger.info("Method : saveBloodBankStatusDao  Dao starts");
				JsonResponse<Object> resp = new JsonResponse<Object>();
				try {	
					List<Object[]> x= em.createNamedStoredProcedureQuery("save_blood_bank_status")
							.setParameter("p_order", orderid)
							.setParameter("p_status", status)
							.setParameter("bloodbankNote", bloodbankNote)
							.getResultList();
					
				} catch (Exception e) {
					try {
						String[] err = serverDao.errorProcedureCall(e);
						resp.setCode(err[0]);
						resp.setMessage(err[1]);
					} catch (Exception e1) {
						e1.printStackTrace();
					}
					e.printStackTrace();
				}
				logger.info("Method : saveBloodBankStatusDao  Dao ends");
				return resp;
	}
	/**
	 * for Piechart list
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getDashBldBankPieChart(String id) {

		logger.info("Method : getDashBldBankPieChart starts---"+id);

		List<DropDownModel> piechartList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("bloodbank_dashboardpiechart_count")
					.setParameter("doctorid", id).getResultList();
			for (Object[] m : x) {
				Object booked = null;
				BigInteger t1 = (BigInteger) m[0];
				booked = t1.toString();

				Object requested = null;
				BigInteger t2 = (BigInteger) m[1];
				requested = t2.toString();

				Object treated = null;
				BigInteger t3 = (BigInteger) m[2];
				treated = t3.toString();

				DropDownModel dropDownModel = new DropDownModel(booked, requested, treated);
				piechartList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(piechartList);
		System.out.println("getDashBldBankPieChart"+resp);
		logger.info("Method : getDashBldBankPieChart ends");

		return resp;
	}
}
