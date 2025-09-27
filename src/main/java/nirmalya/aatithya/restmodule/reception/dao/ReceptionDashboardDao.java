package nirmalya.aatithya.restmodule.reception.dao;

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
import nirmalya.aatithya.restmodule.doctor.model.RestPatientDetailDoctorDashBoardModel;
import nirmalya.aatithya.restmodule.lab.dao.HealthScreeningRestDao;
import nirmalya.aatithya.restmodule.lab.model.HealthScreeningRestModel;
import nirmalya.aatithya.restmodule.reception.model.RestReceptionDashboardModel;

@Repository
public class ReceptionDashboardDao {

	Logger logger = LoggerFactory.getLogger(ReceptionDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	/**
	 * Dao Appointment
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public List<RestReceptionDashboardModel> receptionCount(String id) {

		logger.info("Method : receptionCount starts");
		List<RestReceptionDashboardModel> employmentList = new ArrayList<RestReceptionDashboardModel>();
		System.out.println(id);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("reception_appointment_count")
					.setParameter("doctorid", id).getResultList();
			for (Object[] m : x) {
				
				
				RestReceptionDashboardModel dropDownModel = new RestReceptionDashboardModel(m[0], m[1], m[2],
						null, null, null, null);
				employmentList.add(dropDownModel);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("receptionCount" + employmentList);
		logger.info("Method : receptionCount ends");

		return employmentList;
	}
	/**
	 * for action Type
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public List<DropDownModel> getactionType() {
		logger.info("Method : getactionType starts");

		List<DropDownModel> statusList = new ArrayList<DropDownModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("reception_action_list").getResultList();
			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0], m[1]);
				statusList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getactionType ends");

		return statusList;
	}

	/**
	 * for get Dashboard Table Date
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")

	public JsonResponse<List<RestReceptionDashboardModel>> getTomorrowDate(String userid, String date) {
		System.out.println("datedatedate" + date);
		logger.info("Method : getTomorrowDate starts");

		List<RestReceptionDashboardModel> dateList = new ArrayList<RestReceptionDashboardModel>();
		JsonResponse<List<RestReceptionDashboardModel>> resp = new JsonResponse<List<RestReceptionDashboardModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("reception_dashboard_table")
					.setParameter("userid", userid).setParameter("date", date).getResultList();
			for (Object[] m : x) {
				
				Object fromtime = null;
				if (m[6] != null) {
					fromtime = m[6].toString();
				}
				Object totime = null;
				if (m[7] != null) {
					totime = m[7].toString();
				}

				RestReceptionDashboardModel dropDownModel = new RestReceptionDashboardModel(m[0],
						m[1], m[2], m[3], m[4],m[5], fromtime, totime, m[8].toString());
				dateList.add(dropDownModel);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(dateList);
		System.out.println("XZXSSSS"+dateList);
		logger.info("Method : getTomorrowDate ends");
		
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestReceptionDashboardModel>> getPatient(String id) {
		logger.info("Method : getPatient Dao starts");

		List<RestReceptionDashboardModel> getCountryList = new ArrayList<RestReceptionDashboardModel>();
		JsonResponse<List<RestReceptionDashboardModel>> resp = new JsonResponse<List<RestReceptionDashboardModel>>();
		
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("reception_patient_details_by_id")
					.setParameter("patientid", id).getResultList();

			for (Object[] m : x) {

				RestReceptionDashboardModel dropDownModel = new RestReceptionDashboardModel(m[0].toString(), m[1], m[2],m[3], m[4]);
				
				getCountryList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getCountryList);
		System.out.println("dropDownModel@@@@@@@@@@@@@@@@@"+resp);
		logger.info("Method : getPatient Dao ends");
		return resp;
	}

	public JsonResponse<Object> getpatientDetailsById(DropDownModel dropdownmodel) {
		logger.info("Method : getpatientDetailsById Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			
			 em.createNamedStoredProcedureQuery("reception_update_patient_details_by_id")
					.setParameter("p_status", dropdownmodel.getKey())
					.setParameter("note", dropdownmodel.getName())
					.setParameter("opdid", dropdownmodel.getCode()).execute();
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
		logger.info("Method : getpatientDetailsById Dao ends");
		return resp;
	}
	/**
	 * for Piechart list
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getReceptionPieCharts(String id) {

		logger.info("Method : getReceptionPieCharts starts");

		List<DropDownModel> piechartList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("reception_dashboardpiechart_count")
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
		System.out.println("getReceptionPieCharts"+resp);
		logger.info("Method : getReceptionPieCharts ends");

		return resp;
	}
}
