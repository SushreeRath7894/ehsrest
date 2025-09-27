package nirmalya.aatithya.restmodule.api.dao;

import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import nirmalya.aatithya.restmodule.api.model.MeetingModel;
import nirmalya.aatithya.restmodule.common.CommonUsed;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.security.config.JwtTokenUtil;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.ApiRoleDetails;
import nirmalya.aatithya.restmodule.util.GenerateRandomValue;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class CBHIIntegrationDao {

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passEncoder;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	Logger logger = LoggerFactory.getLogger(CBHIIntegrationDao.class);

	@SuppressWarnings("unchecked")
	public Map<String, Object> accessToken(String data) {
		logger.info("Method : accessToken starts");

		Map<String, Object> map = new HashMap<>();

		JSONObject json = new JSONObject(data);

		Boolean valid = true;
		if (json.isEmpty()) {
			valid = false;
			map.put("status", "failed");
			map.put("message", ApiResponseMessage.USER_DETAILS_EMPTY);
		} else if (json.isNull("username") || json.get("username").toString().equals("")) {
			valid = false;
			map.put("status", "failed");
			map.put("message", ApiResponseMessage.USERNAME_REQUIRED);
		} else if (json.isNull("password") || json.get("password").toString().equals("")) {
			valid = false;
			map.put("status", "failed");
			map.put("message", ApiResponseMessage.PASSWORD_REQUIRED);
		}

		try {
			if (valid) {
				List<Object[]> x = em.createNamedStoredProcedureQuery("get_user_det_for_access_token")
						.setParameter("p_username", json.get("username").toString()).getResultList();
				if (x.size() > 0) {
					String password = (String) x.get(0)[2];
					if (passEncoder.matches(json.get("password").toString(), password)) {
						map.put("access_token",
								"Bearer " + jwtTokenUtil.generateTokenNew(json.get("username").toString()));
					} else {
						map.put("status", "failed");
						map.put("message", ApiResponseMessage.INVALID_PASSWORD);
					}
				} else {
					map.put("status", "failed");
					map.put("message", ApiResponseMessage.USERNAME_NOT_FOUND);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			map.put("status", "failed");
			map.put("message", ApiResponseMessage.UNKNOWN_EXCEPTION);
		}

		logger.info("Method : accessToken ends");
		return map;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> healthCareWorkerRegistrationDao(String data) {
		logger.info("Method : healthCareWorkerRegistrationDao starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		JSONObject json = new JSONObject(data);

		Boolean valid = true;
		if (json.isEmpty()) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.HEALTH_WORKER_DETAILS_IS_EMPTY);
		} else if (json.isNull("organization_id") || json.get("organization_id").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.ORGANIZATION_REQUIRED);
		} else if (json.isNull("title") || json.get("title").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.TITLE_REQUIRED);
		} else if (json.isNull("name") || json.get("name").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.HEALTH_WORKER_NAME_REQUIRED);
		} else if (json.isNull("gender") || json.get("gender").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.GENDER_REQUIRED);
		} else if (json.isNull("dob") || json.get("dob").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DOB_REQUIRED);
		} else if (json.isNull("mobile") || json.get("mobile").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.MOBILE_REQUIRED);
		} else if (json.isNull("email") || json.get("email").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.EMAIL_REQUIRED);
		} else if (json.isNull("password") || json.get("password").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PASSWORD_REQUIRED);
		} else if (json.isNull("address") || json.get("address").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.ADDRESS_REQUIRED);
		} else if (json.isNull("country") || json.get("country").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.COUNTRY_REQUIRED);
		} else if (json.isNull("state") || json.get("state").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.STATE_REQUIRED);
		} else if (json.isNull("district") || json.get("district").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DISTRICT_REQUIRED);
		} else if (json.isNull("city") || json.get("city").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.CITY_REQUIRED);
		} else if (json.isNull("pincode") || json.get("pincode").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PINCODE_REQUIRED);
		} else if (json.isNull("health_worker") || json.get("health_worker").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.HEALTH_WORKER_REQUIRED);
		}

		String speciality = null;
		if (!json.isNull("speciality")) {
			speciality = json.get("speciality").toString();
		}

		String experience = null;
		if (!json.isNull("experience")) {
			experience = json.get("experience").toString();
		}
		
		String cb_staffid = null;
		if (!json.isNull("cb_staffId")) {
			cb_staffid = json.get("cb_staffId").toString();
		}

		String user_id = null;
		String encoded_password = null;
		Integer value = null;
		if (valid) {
			if (!StringUtil.isNull(json.get("name").toString())) {
				String noSpaceStr = json.get("name").toString().replaceAll("\\s", "");
				String substr = noSpaceStr.substring(0, 3);
				substr = substr.toUpperCase();
				String random = GenerateRandomValue.generateRandom(5);
				user_id = substr.concat(random);
			}

			if (!StringUtil.isNull(json.get("password").toString())) {
				encoded_password = passEncoder.encode(json.get("password").toString());
			}

			Class<?> clazz = ApiRoleDetails.class;
			Field field = null;
			try {
				field = clazz.getField(json.get("health_worker").toString());
			} catch (NoSuchFieldException e) {
				e.printStackTrace();
				valid = false;
				Util.setJsonResponse(resp, null, ResponseStatus.failed,
						ApiResponseMessage.VALID_HEALTH_WORKER_REQUIRED);
			} catch (SecurityException e) {
				e.printStackTrace();
				valid = false;
				Util.setJsonResponse(resp, null, ResponseStatus.failed,
						ApiResponseMessage.VALID_HEALTH_WORKER_REQUIRED);
			}

			if (!StringUtil.isNull(field)) {
				try {
					value = field.getInt(null);
				} catch (IllegalArgumentException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				}
			}
			if (json.get("pincode").toString().length() != 6) {
				valid = false;
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PINCODE_SIX_DIGIT);
			}

			boolean isValidFormat = DateFormatter.isValidFormat("yyyy-MM-dd", json.get("dob").toString());

			if (valid) {
				if (!isValidFormat) {
					valid = false;
					Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.VALID_DATE_FORMAT);
				}
			}
		}

		try {
			if (valid) {
				List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_registration_mobile_cbhi")
						.setParameter("organizationid", json.get("organization_id").toString())
						.setParameter("titleid", json.get("title").toString())
						.setParameter("docname", json.get("name").toString()).setParameter("educationid", null)
						.setParameter("speciality", speciality).setParameter("dob", json.get("dob").toString())
						.setParameter("gender", json.get("gender").toString())
						.setParameter("address", json.get("address").toString())
						.setParameter("countryid", json.get("country").toString()).setParameter("bloodgroup", null)
						.setParameter("stateid", json.get("state").toString())
						.setParameter("districtid", json.get("district").toString())
						.setParameter("cityid", json.get("city").toString())
						.setParameter("pin", json.get("pincode").toString()).setParameter("homephone", null)
						.setParameter("officephone", null).setParameter("mobno", json.get("mobile").toString())
						.setParameter("email", json.get("email").toString()).setParameter("alteremail", null)
						.setParameter("userid", user_id).setParameter("password", encoded_password)
						.setParameter("profileImage", null)
						.setParameter("role", value != null ? value.toString() : null)
						.setParameter("experience", experience)
						.setParameter("cb_staffid", cb_staffid)
						.getResultList();

				if (x.size() > 0) {
					Map<String, Object> map = new HashMap<>();
					map.put("user_id", x.get(0));
					map.put("name", json.get("name").toString());

					String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is "
							+ x.get(0) + " and Password is" + json.get("password").toString() + " \r\n"
							+ "By Team eHEalthSystem";

					String encodemsg = URLEncoder.encode(msg, "UTF-8");
					CommonUsed.sendSMS(json.get("mobile").toString(), encodemsg);

					resp.setBody(map);
					resp.setCode("success");
					resp.setMessage(ApiResponseMessage.HEALTH_WORKER_SAVED_SUCCESSFULLY);
				} else {
					resp.setCode("failed");
					resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}

		logger.info("Method : healthCareWorkerRegistrationDao ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> patientRegistration(String data) {
		logger.info("Method : patientRegistration starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		JSONObject json = new JSONObject(data);

		Boolean valid = true;
		if (json.isEmpty()) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PATIENT_DETAILS_IS_EMPTY);
		} else if (json.isNull("title") || json.get("title").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.TITLE_REQUIRED);
		} else if (json.isNull("first_name") || json.get("first_name").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.FIRST_NAME_REQUIRED);
		} else if (json.isNull("last_name") || json.get("last_name").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.LAST_NAME_REQUIRED);
		} else if (json.isNull("gender") || json.get("gender").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.GENDER_REQUIRED);
		} else if (json.isNull("dob") || json.get("dob").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DOB_REQUIRED);
		} else if (json.isNull("mobile") || json.get("mobile").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.MOBILE_REQUIRED);
//		} else if (json.isNull("email") || json.get("email").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.EMAIL_REQUIRED);
		} else if (json.isNull("password") || json.get("password").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PASSWORD_REQUIRED);
//		} else if (json.isNull("address") || json.get("address").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.ADDRESS_REQUIRED);
		} else if (json.isNull("country") || json.get("country").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.COUNTRY_REQUIRED);
//		} else if (json.isNull("country_code") || json.get("country_code").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.COUNTRY_CODE_REQUIRED);
		} else if (json.isNull("state") || json.get("state").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.STATE_REQUIRED);
//		} else if (json.isNull("state_code") || json.get("state_code").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.STATE_CODE_REQUIRED);
		} else if (json.isNull("district") || json.get("district").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DISTRICT_REQUIRED);
//		} else if (json.isNull("city") || json.get("city").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.CITY_REQUIRED);
		} else if (json.isNull("aadhaar") || json.get("aadhaar").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.AADHAAR_REQUIRED);
		}
//		else if (json.isNull("pincode") || json.get("pincode").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.PINCODE_REQUIRED);
//		} else if (json.isNull("health_worker") || json.get("health_worker").toString().equals("")) {
//			valid = false;
//			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.HEALTH_WORKER_REQUIRED);
//		}

		String user_id = null;
		String age_years = null;
		String name = null;
		String qrcodename = null;
		String encoded_password = null;
		String pId = null;
		Integer age = 0;
		if (valid) {
			if (!StringUtil.isNull(json.get("first_name").toString())) {
				String noSpaceStr = json.get("first_name").toString().replaceAll("\\s", "");
				String substr = noSpaceStr.substring(0, 3);
				substr = substr.toUpperCase();
				String random = GenerateRandomValue.generateRandom(5);
				user_id = substr.concat(random);
			}

			if (!StringUtil.isNull(json.get("password").toString())) {
				encoded_password = passEncoder.encode(json.get("password").toString());
			}

			String ccode = "";
			String scode = "";
			if (!StringUtil.isNull(json.get("country"))) {
				ccode = (String) json.get("country");
				ccode = ccode.substring(0, 2);
				if (!StringUtil.isNull(json.get("state"))) {
					scode = (String) json.get("state");
				} else {
					scode = "99";
				}
			} else {
				ccode = "99";
				scode = "99";
			}

			String random = GenerateRandomValue.generateRandom(12);
			pId = ccode.concat(scode).concat(random);

			qrcodename = "QR" + pId + ".png";

			age_years = json.get("dob").toString().split("-")[0];
			name = json.get("first_name").toString() + " " + json.get("last_name").toString();

			boolean isValidFormat = DateFormatter.isValidFormat("yyyy-MM-dd", json.get("dob").toString());

			if (!isValidFormat) {
				valid = false;
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.VALID_DATE_FORMAT);
			}
			if (valid)
				age = DateFormatter.calculateAge(json.get("dob").toString());
		}

		try {
			if (valid) {
				List<Object[]> x = em.createNamedStoredProcedureQuery("userSelfRegistrationAPICBHI")
						.setParameter("regid", pId).setParameter("userid", user_id)
						.setParameter("patname", json.get("first_name").toString())
						.setParameter("patlname", json.get("last_name").toString())
						.setParameter("patmobile", json.get("mobile").toString()).setParameter("profileimage", null)
						.setParameter("patage", age.toString()).setParameter("ageyears", age_years)
						.setParameter("patdob", json.get("dob").toString())
						.setParameter("patgender", json.get("gender").toString())
						.setParameter("state", json.get("state")).setParameter("country", json.get("country"))
						.setParameter("password", encoded_password).setParameter("enteredby", pId)
						.setParameter("ttl", json.get("title").toString())
						.setParameter("dist", json.get("district").toString())//
						.setParameter("city", null).setParameter("qrcode", qrcodename)
						.setParameter("abhauthmethod", null)
						.setParameter("abhahealthid", json.get("abha_id").toString()).setParameter("abhaname", name)
						.setParameter("abhagender", json.get("gender").toString())
						.setParameter("abhadob", json.get("dob").toString())
						.setParameter("abhastate", json.get("state"))
						.setParameter("abhadist", json.get("district").toString())
						.setParameter("abhamobile", json.get("mobile").toString()).setParameter("abhaprofimg", null)
						.setParameter("healthId", json.get("health_id").toString())
						.setParameter("aadhaarNo", json.get("aadhaar").toString())
						.setParameter("platform", "HMIS")
						.setParameter("cb_userId", json.get("cb_userId").toString())
						.getResultList();

				if (x.size() > 0) {
					Map<String, Object> map = new HashMap<>();
					map.put("user_id", pId);
					map.put("name", name);

					String msg = "Welcome to eHealthSystem. You are registered successfully! Your user id is " + pId
							+ " and Password is" + json.get("password").toString() + " \r\n" + "By Team eHEalthSystem";

					String encodemsg = URLEncoder.encode(msg, "UTF-8");
					CommonUsed.sendSMS(json.get("mobile").toString(), encodemsg);

					resp.setBody(map);
					resp.setCode("success");
					resp.setMessage(ApiResponseMessage.PATIENT_SAVED_SUCCESSFULLY);
				} else {
					resp.setCode("failed");
					resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}
		System.out.println(resp);
		logger.info("Method : patientRegistration ends");
		return resp;
	}

	@SuppressWarnings({ "unchecked" })
	public JsonResponse<Object> doctorTimeSlot(String data) {
		logger.info("Method : doctorTimeSlot starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		JSONObject json = new JSONObject(data);

		Boolean valid = true;
		if (json.isEmpty()) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.OBJECT_DETAILS_NOT_FOUND);
		} else if (json.isNull("dr_id") || json.get("dr_id").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DOCTOR_ID_REQUIRED);
		} else if (json.isNull("date") || json.get("date").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATE_REQUIRED);
		} else if (json.isNull("from_time") || json.get("from_time").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.FROM_TIME_REQUIRED);
		} else if (json.isNull("to_time") || json.get("to_time").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.TO_TIME_REQUIRED);
		}

		if (valid) {
			boolean isValidFormat = DateFormatter.isValidFormat("yyyy-MM-dd", json.get("date").toString());

			if (!isValidFormat) {
				valid = false;
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.VALID_DATE_FORMAT);
			} else {
				LocalDate currentDate = LocalDate.now();
				String[] arr = json.get("date").toString().split("-");
				LocalDate otherDate = LocalDate.of(Integer.parseInt(arr[0]), Integer.parseInt(arr[1]),
						Integer.parseInt(arr[2]));
				if (otherDate.isBefore(currentDate)) {
					valid = false;
					Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATE_GREATER_THAN_EQUAL);
				}
			}
		}

		try {
			if (valid) {
				List<Object[]> x = em.createNamedStoredProcedureQuery("doctor_opd_details_add")
						.setParameter("d_id", json.get("dr_id").toString())
						.setParameter("d_opddate", json.get("date").toString())
						.setParameter("d_opdfromtime", json.get("from_time").toString())
						.setParameter("d_opdtotime", json.get("to_time").toString()).setParameter("d_opdremarks", null)
						.getResultList();

				if (x.size() > 0) {
					resp.setCode("success");
					resp.setMessage(ApiResponseMessage.TIME_SLOT_ADDED_SUCCESSFULLY);
				} else {
					resp.setCode("failed");
					resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}
		logger.info("Method : doctorTimeSlot ends");
		return resp;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	public JsonResponse<Object> changeBookingAppointmentStatus(String data) {
		logger.info("Method : changeBookingAppointmentStatus DAO starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		JSONObject json = new JSONObject(data);
		Boolean valid = true;

		String consulttype = null;
		String appid = null;
		String appstatus = null;

		if (json.isEmpty()) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.OBJECT_DETAILS_NOT_FOUND);
		} else if (json.isNull("appointment_id") || json.get("appointment_id").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.APP_ID_REQUIRED);
		} else if (json.isNull("appointment_status") || json.get("appointment_status").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.APP_STATUS_REQUIRED);
		} else if (json.isNull("consult_type") || json.get("consult_type").toString().equals("")) {
			valid = false;
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.CONSULT_TYPE_REQUIRED);
		}

		if (valid) {
			
			consulttype = json.get("consult_type").toString();
			appid = json.get("appointment_id").toString();
			appstatus = json.get("appointment_status").toString();
			
			if (consulttype.contentEquals("0")) {
				try {

					List<Object[]> x = em.createNamedStoredProcedureQuery("changeUserAppointmentStatus")
							.setParameter("appid", appid).setParameter("appstatus", appstatus)
							.setParameter("starturl", "").setParameter("joinurl", "").setParameter("responsebody", "")
							.getResultList();

					Map<String, Object> map = new HashMap<>();
					map.put("appointment_id", appid);

					resp.setBody(map);
					resp.setCode("success");
					resp.setMessage("Status Changed Successfully");
				} catch (Exception e) {
					e.printStackTrace();
					resp.setCode("failed");
					resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
				}
			} else if (consulttype.contentEquals("1")) {
				String doctorname = "";
				String doctormail = "";
				String patientmail = "";

				try {

					List<Object[]> x = em.createNamedStoredProcedureQuery("get_doctor_patient_email_list")
							.setParameter("appid", appid).getResultList();
					for (Object[] m : x) {
						DropDownModel dropdownModel = new DropDownModel(m[0], m[1], m[2]);
						doctorname = dropdownModel.getKey();
						doctormail = dropdownModel.getName();
						patientmail = dropdownModel.getCode();
					}

				} catch (Exception e) {
					e.printStackTrace();
					resp.setCode("failed");
					resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
				}

				MeetingModel meetingModel = new MeetingModel();

				meetingModel.setAgenda("Test Meeting");
				meetingModel.setDuration("60");
				meetingModel.setPre_schedule("false");
				meetingModel.setStart_time("2022-03-24T11:50:55Z");
				meetingModel.setTimezone("America/Los_Angeles");
				meetingModel.setTopic("My Meeting");
				meetingModel.setType("2");
				meetingModel.setPassword("");

				JSONObject settings = new JSONObject();
				List<JSONObject> authentication_exception = new ArrayList<JSONObject>();
				JSONObject authexcObj = new JSONObject();
				authexcObj.put("email", doctormail);
				authexcObj.put("name", doctorname);
				authentication_exception.add(authexcObj);

				settings.put("auto_recording", "cloud");
				settings.put("join_before_host", true);
				settings.put("authentication_exception", authentication_exception);

				List<JSONObject> meeting_invitees = new ArrayList<JSONObject>();
				String[] inviteeArr = { doctormail, patientmail };
				List<String> invitees = Arrays.asList(inviteeArr);
				for (int i = 0; i < invitees.size(); i++) {
					JSONObject invitee = new JSONObject();
					invitee.put("email", invitees.get(i));
					meeting_invitees.add(invitee);
				}
				settings.put("meeting_invitees", meeting_invitees);
				meetingModel.setSettings(settings);

				try {
					com.mashape.unirest.http.HttpResponse<String> response = com.mashape.unirest.http.Unirest
							.post(env.getMeetingUrl()).header("accept", "application/json")
							.header("Content-Type", "application/json").body(meetingModel.toString()).asString();

					JSONObject responseObj = new JSONObject(response.getBody());
					String startUrl = responseObj.getString("start_url");
					String joinUrl = responseObj.getString("join_url");
					String responseBody = response.getBody().toString();

					try {

						List<Object[]> x = em.createNamedStoredProcedureQuery("changeUserAppointmentStatus")
								.setParameter("appid", appid).setParameter("appstatus", appstatus)
								.setParameter("starturl", startUrl).setParameter("joinurl", joinUrl)
								.setParameter("responsebody", responseBody).getResultList();

						Map<String, Object> map = new HashMap<>();

						map.put("appointment_id", appid);
						map.put("start_url", startUrl);
						map.put("join_url", joinUrl);

						resp.setBody(map);
						resp.setCode("success");
						resp.setMessage("Status Changed Successfully");
					} catch (Exception e) {
						e.printStackTrace();
						resp.setCode("failed");
						resp.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
					}

				} catch (Exception e) {
					e.printStackTrace();
					logger.info(e.getMessage());
				}
			}
		}

		logger.info("Method : changeBookingAppointmentStatus DAO ends");
		return resp;
	}
}
