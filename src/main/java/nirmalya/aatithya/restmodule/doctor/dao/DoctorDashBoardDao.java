package nirmalya.aatithya.restmodule.doctor.dao;

import java.math.BigInteger;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.CommonUsed;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorDashboardCountModel;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorDashboardPatientModel;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorShareApponitmaentModel;
import nirmalya.aatithya.restmodule.doctor.model.RestPatientDetailDoctorDashBoardModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientConsultantRestModel;

@Repository
public class DoctorDashBoardDao {
	Logger logger = LoggerFactory.getLogger(DoctorDashBoardDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;

	/**
	 * for getdashboardBooking count
	 *
	 */
/*	@SuppressWarnings("unchecked")
	public List<RestDoctorDashboardCountModel> getdashboardBooking(String id) {

		logger.info("Method : getBooking starts");
		List<RestDoctorDashboardCountModel> employmentList = new ArrayList<RestDoctorDashboardCountModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_dashboardbooking_count")
					.setParameter("doctorid", id).getResultList();
			for (Object[] m : x) {
				Object appointment = null;
				BigInteger t1 = (BigInteger) m[0];
				appointment = t1.toString();

				Object pending = null;
				BigInteger t2 = (BigInteger) m[1];
				pending = t2.toString();

				Object booked = null;
				BigInteger t3 = (BigInteger) m[2];
				booked = t3.toString();

				Object rejected = null;
				BigInteger t4 = (BigInteger) m[3];
				rejected = t4.toString();

				RestDoctorDashboardCountModel dropDownModel = new RestDoctorDashboardCountModel(appointment, pending,
						booked, rejected);
				employmentList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getBooking ends");

		return employmentList;
	}*/

	/**
	 * for action Type
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public List<DropDownModel> getactionType() {
		logger.info("Method : getactionType starts");

		List<DropDownModel> actionList = new ArrayList<DropDownModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_action_list").getResultList();
			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0], m[1]);
				actionList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getactionType ends");

		return actionList;
	}

	/**
	 * for get Dashboard Table Date
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")

	public JsonResponse<List<RestDoctorDashboardPatientModel>> getTomorrowDate(String userid, String date) {
		System.out.println("datedatedate" + date);
		logger.info("Method : getTomorrowDate starts");

		List<RestDoctorDashboardPatientModel> dateList = new ArrayList<RestDoctorDashboardPatientModel>();
		JsonResponse<List<RestDoctorDashboardPatientModel>> resp = new JsonResponse<List<RestDoctorDashboardPatientModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_dashboard_table")
					.setParameter("userid", userid).setParameter("date", date).getResultList();
			for (Object[] m : x) {
				Object TIME = null;
				if (m[1] != null) {
					TIME = m[1].toString();
				}

				RestDoctorDashboardPatientModel dropDownModel = new RestDoctorDashboardPatientModel(m[0], TIME, m[2],
						m[3], m[4].toString(), m[5],m[6]);
				dateList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(dateList);
		logger.info("Method : getTomorrowDate ends");
		return resp;
	}

	/**
	 * for Piechart list
	 *
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getdashboardPiechart(String id) {

		logger.info("Method : getdashboardPiechart starts");

		List<DropDownModel> piechartList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_dashboardpiechart_count")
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
		logger.info("Method : getdashboardPiechart ends");

		return resp;
	}

	/*
	 * doctor dashboard update patient appointment
	 */
	public JsonResponse<Object> getpatientDetailsById(DropDownModel dropdownmodel) {
		logger.info("Method : getpatientDetailsById Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {

			em.createNamedStoredProcedureQuery("doctor_update_patient_details_by_id")
					.setParameter("p_status", dropdownmodel.getKey()).setParameter("note", dropdownmodel.getName())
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

	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestPatientDetailDoctorDashBoardModel>> getPatient(String id) {
		logger.info("Method : getPatient Dao starts");

		List<RestPatientDetailDoctorDashBoardModel> getCountryList = new ArrayList<RestPatientDetailDoctorDashBoardModel>();
		JsonResponse<List<RestPatientDetailDoctorDashBoardModel>> resp = new JsonResponse<List<RestPatientDetailDoctorDashBoardModel>>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_patient_details_by_id")
					.setParameter("patientid", id).getResultList();

			for (Object[] m : x) {

				RestPatientDetailDoctorDashBoardModel dropDownModel = new RestPatientDetailDoctorDashBoardModel(
						m[0].toString(), m[1], m[2], m[3], m[4]);
				getCountryList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getCountryList);
		logger.info("Method : getPatient Dao ends");
		return resp;
	}

	// Random no of otp
	public static String generateRandom(int length) {
		Random random = new Random();
		char[] digits = new char[length];
		digits[0] = (char) (random.nextInt(9) + '1');
		for (int i = 1; i < length; i++) {
			digits[i] = (char) (random.nextInt(10) + '0');
		}
		return new String(digits);
	}

	//// otp
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> getOTPForEmergencyAccessDao(DropDownModel data) {
		logger.info("Method : getOTPForEmergencyAccessDao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		System.out.println(data);
		Boolean validity = true;
		if (data.getKey() == null || data.getKey() == "") {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage("UHID Required");
			validity = false;
		}
		System.out.println(data.getKey() + "   " + data.getName() + "   " + data.getCode());
		if (validity) {
			try {
				if (data.getKey() != null && data.getKey() != "") {
					List<Object[]> x = em.createNamedStoredProcedureQuery("check_userid_exist")
							.setParameter("userid", data.getKey()).getResultList();

					if (x.size() > 0) {
						String otp = generateRandom(4);
						DropDownModel dd = new DropDownModel();
						dd.setKey(x.get(0)[0].toString());
						dd.setCode(otp);
						dd.setImage(x.get(0)[1].toString());

						jsonResponse.setBody(dd);
						jsonResponse.setCode("success");
						jsonResponse.setMessage("OTP sent successfully");

						String msg = "Dear user, Your OTP is "+ otp + ",Team eHealthSystem.";
						String encodemsg = URLEncoder.encode(msg, "UTF-8");
						if (data.getImage().equals("1")) {
							CommonUsed.sendSMS(data.getCode(), encodemsg);
						} else {
							CommonUsed.sendSMS(dd.getImage(), encodemsg);
						}

					} else {
						jsonResponse.setCode("failed");
						jsonResponse.setMessage(data.getName() + " is not exist");
					}

				} else {
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("UHID number required");
				}
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : getOTPForEmergencyAccessDao Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<DropDownModel> getDoctorUserAccountnt(String userid) {
		// System.out.println(userid);
		// TODO Auto-generated method stub
		logger.info("Method : getDoctorUserAccountnt Dao starts");
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_doctor_account").setParameter("doctorId", userid)
					.getResultList();
			for (Object[] m : x) {
				DropDownModel list = new DropDownModel(m[0].toString(), m[1]);
				resp.setBody(list);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getDoctorUserAccountnt Dao starts");

		return resp;
	}
	@SuppressWarnings({ "unchecked" })
	public JsonResponse<DropDownModel> addPatientConsultantDao(
			RestPatientConsultantRestModel patientConsultantRestModel, String userid) {
		logger.info("Method : Doctor addPatientConsultantDao starts");
		System.out.println(patientConsultantRestModel);
		JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_consultant_add_from_doctor")
					.setParameter("patientid", patientConsultantRestModel.getUserid())
					.setParameter("p_datefrom", patientConsultantRestModel.getFormDate())
					.setParameter("p_doctor", patientConsultantRestModel.getDoctor())
					.setParameter("p_type", patientConsultantRestModel.getAppointType()).getResultList();
			for (Object[] m : x) {
				DropDownModel o1 = new DropDownModel(m[0], null);
				resp.setBody(o1);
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
		// System.out.println("ADD DAO" + resp);
		logger.info("Method : Doctor addPatientConsultantDao ends");
		return resp;
	}

	// View Uhid No of Share Appointment

	@SuppressWarnings("unchecked")
	public List<DropDownModel> getuhidNoDao(String id) {
		logger.info("Method : getuhidNo Dao starts");

		List<DropDownModel> getCountryList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_uhidno_list").setParameter("userid", id)
					.getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				getCountryList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getuhidNo Dao ends");
		return getCountryList;
	}

	/*
	 * AutoSearch for Doctor/Reception List
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestDoctorShareApponitmaentModel>>> getFamilyListAutoSearchDao(String id) {
		logger.info("Method : getFamilyListAutoSearch Dao starts");
		List<RestDoctorShareApponitmaentModel> itemNameList = new ArrayList<RestDoctorShareApponitmaentModel>();
		JsonResponse<List<RestDoctorShareApponitmaentModel>> resp = new JsonResponse<List<RestDoctorShareApponitmaentModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_autoSearch_doctor_reception_list")
					.setParameter("searchValue", id).getResultList();

			for (Object[] m : x) {

				RestDoctorShareApponitmaentModel reqemp = new RestDoctorShareApponitmaentModel(null, null, m[0], m[1],
						null, null, null, null);
				itemNameList.add(reqemp);
			}
			resp.setBody(itemNameList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ResponseEntity<JsonResponse<List<RestDoctorShareApponitmaentModel>>> response = new ResponseEntity<JsonResponse<List<RestDoctorShareApponitmaentModel>>>(
				resp, HttpStatus.CREATED);
		logger.info("Method : getFamilyListAutoSearch Dao ends");
		return response;
	}
	// Save Share Appointment

	public JsonResponse<Object> shareAppointmentsaveDao(RestDoctorShareApponitmaentModel shareApponitmaentModel) {
		logger.info("Method : shareAppointmentsav eDao  starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		System.out.println("llkh" + shareApponitmaentModel.getUhidNoId());
		try {
			if (shareApponitmaentModel.getUserid() != null) {
				em.createNamedStoredProcedureQuery("post_share_appointment_api")
						.setParameter("drid", shareApponitmaentModel.getUserid())
						.setParameter("userid", shareApponitmaentModel.getUhidNo())
						.setParameter("refdrid", shareApponitmaentModel.getDoctorReceptionId())
						.setParameter("appno", shareApponitmaentModel.getUhidNoId())
						.setParameter("notes", shareApponitmaentModel.getDoctorReceptionNote()).execute();
			} else {
				em.createNamedStoredProcedureQuery("post_share_appointment_api_modify")
						.setParameter("p_pid", shareApponitmaentModel.getUserid())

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

		logger.info("Method : shareAppointmentsave Dao ends");
		return resp;
	}

	/*
	 * get dashboard count
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestDoctorDashboardCountModel>> getDashboardCount(String userid, String date) {
		logger.info("Method : getPatient Dao starts");

		List<RestDoctorDashboardCountModel> getCountList = new ArrayList<RestDoctorDashboardCountModel>();
		JsonResponse<List<RestDoctorDashboardCountModel>> resp = new JsonResponse<List<RestDoctorDashboardCountModel>>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_dashboardbooking_count")
					.setParameter("doctorid", userid)
					.setParameter("date", date).getResultList();

			for (Object[] m : x) {

				RestDoctorDashboardCountModel dropDownModel = new RestDoctorDashboardCountModel(m[0],m[1],m[2],m[3]);
				getCountList.add(dropDownModel);
			}
			System.out.println("@@@@@@@@@@@@@"+getCountList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(getCountList);
		logger.info("Method : getPatient Dao ends");
		return resp;
	}
}
