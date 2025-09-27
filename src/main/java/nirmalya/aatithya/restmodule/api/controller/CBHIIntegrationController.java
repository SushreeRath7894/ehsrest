package nirmalya.aatithya.restmodule.api.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.dao.CBHIIntegrationDao;
import nirmalya.aatithya.restmodule.api.dao.SignUpLogInDao;
import nirmalya.aatithya.restmodule.api.model.CountryModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "cbhi/api")
@CrossOrigin("*")
public class CBHIIntegrationController {
	
	@Autowired
	CBHIIntegrationDao cBHIIntegrationDao;
	
	@Autowired
	SignUpLogInDao sigUpLogInDao;
	
	Logger logger = LoggerFactory.getLogger(CBHIIntegrationController.class);
	
	/** Return Access Token **/
	@PostMapping("/access-token")
	public Map<String,Object> accessToken(@RequestBody String data) {
		logger.info("Method : accessToken starts");
		
		logger.info("Method : accessToken ends");
		return cBHIIntegrationDao.accessToken(data);
	}

	/** DOCTOR/PHARMACIST/LAB TECHNICAIAN Registration **/
	@PostMapping("/health-care-worker-registration")
	public JsonResponse<Object> healthCareWorkerRegistration(@RequestBody String data) {
		logger.info("Method : healthCareWorkerRegistration starts");
		
		logger.info("Method : healthCareWorkerRegistration ends");
		return cBHIIntegrationDao.healthCareWorkerRegistrationDao(data);
	}
	
	/** Patient Registration **/
	@PostMapping("/patient-registration")
	public JsonResponse<Object> patientRegistration(@RequestBody String data) {
		logger.info("Method : patientRegistration starts");
		
		logger.info("Method : patientRegistration ends");
		return cBHIIntegrationDao.patientRegistration(data);
	}
	
	/** Add Time Slot of Doctor **/
	@PostMapping("/doctor-time-slot")
	public JsonResponse<Object> doctorTimeSlot(@RequestBody String data) {
		logger.info("Method : doctorTimeSlot starts");
		
		logger.info("Method : doctorTimeSlot ends");
		return cBHIIntegrationDao.doctorTimeSlot(data);
	}
	
	/** Doctor Accept/Reject Booked Appointment **/
	@PostMapping(value = "/change-booking-appointment-status")
	public JsonResponse<Object> changeBookingAppointmentStatus(@RequestBody String data) {
		logger.info("Method : changeBookingAppointmentStatus starts");

		logger.info("Method : changeBookingAppointmentStatus ends");
		return cBHIIntegrationDao.changeBookingAppointmentStatus(data);
	}
	 
	/**************************************************** ALL MASTER APIS ****************************************************/
	
	/** Fetch Country List **/
	@GetMapping(value = "/country")
	public ResponseEntity<JsonResponse<List<CountryModel>>> countryList() {
		logger.info("Method : countryList starts");

		logger.info("Method : countryList ends");
		return sigUpLogInDao.getCountryList();
	}

	/** Fetch User Title List **/
	@GetMapping(value = "/title")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> userTitleList() {
		logger.info("Method : userTitleList starts");

		logger.info("Method : userTitleList ends");
		return sigUpLogInDao.getUserTitleList();
	}

	/** Fetch Gender Type List **/
	@GetMapping(value = "/gender")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> genderList() {
		logger.info("Method : genderList starts");

		logger.info("Method : genderList ends");
		return sigUpLogInDao.getGenderList();
	}

	/** Fetch Blood Group List **/
	@GetMapping(value = "/blood-group")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> bloodGroupList() {
		logger.info("Method : bloodGroupList starts");

		logger.info("Method : bloodGroupList ends");
		return sigUpLogInDao.getBloodGroupList();
	}

	/** Fetch State List **/
	@GetMapping(value = "/state")
	public ResponseEntity<JsonResponse<List<CountryModel>>> stateList(@RequestParam Integer country) {
		logger.info("Method : stateList starts");

		logger.info("Method : stateList ends");
		return sigUpLogInDao.getStateList(country);
	}

	/** Fetch District List **/
	@GetMapping(value = "/district")
	public ResponseEntity<JsonResponse<List<CountryModel>>> districtList(@RequestParam Integer state) {
		logger.info("Method : districtList starts");

		logger.info("Method : districtList ends");
		return sigUpLogInDao.getDistrictList(state);
	}

	/** Fetch City List **/
	@GetMapping(value = "/city")
	public ResponseEntity<JsonResponse<List<CountryModel>>> cityList(@RequestParam Integer district) {
		logger.info("Method : cityList starts");

		logger.info("Method : cityList ends");
		return sigUpLogInDao.getCityList(district);
	}

	/** Fetch all organization List **/
	@GetMapping(value = "/organization")
	public ResponseEntity<JsonResponse<List<CountryModel>>> organizationList() {
		logger.info("Method : organizationList starts");

		logger.info("Method : organizationList ends");
		return sigUpLogInDao.organizationList();
	}

	/** Fetch Doctor SPECIALITY List **/
	@GetMapping(value = "/doctor-speciality")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> doctorSpecialityList() {
		logger.info("Method : specialityList starts");

		logger.info("Method : specialityList ends");
		return sigUpLogInDao.getDoctorSpecialityList();
	}
}
