package nirmalya.aatithya.restmodule.api.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.dao.MobileUserRestAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIAllergyModel;
import nirmalya.aatithya.restmodule.api.model.APIBioMedicalModel;
import nirmalya.aatithya.restmodule.api.model.APIEmergencyModel;
import nirmalya.aatithya.restmodule.api.model.APIMedicationModel;
import nirmalya.aatithya.restmodule.api.model.APIMedicineReminderModel;
import nirmalya.aatithya.restmodule.api.model.APIOrganDonationModel;
import nirmalya.aatithya.restmodule.api.model.APIPharmacyModel;
import nirmalya.aatithya.restmodule.api.model.APIVitalSignModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentListModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentModel;
import nirmalya.aatithya.restmodule.api.model.CountryModel;
import nirmalya.aatithya.restmodule.api.model.DoctorAppointmentModel;
import nirmalya.aatithya.restmodule.api.model.DoctorRatingModel;
import nirmalya.aatithya.restmodule.api.model.EmergencyContactAPIModel;
import nirmalya.aatithya.restmodule.api.model.GovtSchemeViewNewModel;
import nirmalya.aatithya.restmodule.api.model.HealthRecordModel;
import nirmalya.aatithya.restmodule.api.model.IsEContactFDoctorValidModel;
import nirmalya.aatithya.restmodule.api.model.OrderRequest;
import nirmalya.aatithya.restmodule.api.model.PatientFamilyDetailsModel;
import nirmalya.aatithya.restmodule.api.model.PostEmergencyAccessModel;
import nirmalya.aatithya.restmodule.api.model.SearchDetailsModel;
import nirmalya.aatithya.restmodule.api.model.SignUpModel;
import nirmalya.aatithya.restmodule.api.model.UserDetailsAPIModel;
import nirmalya.aatithya.restmodule.api.model.UserProfileAPIModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "api")
public class MobileUserRestAPIController {
	
	@Autowired
	MobileUserRestAPIDao mobileUserRestApiDao;

	Logger logger = LoggerFactory.getLogger(MobileUserRestAPIController.class);
	
	/** User Self Registration **//*
	@PostMapping(value = "/user-self-registration")
	public ResponseEntity<JsonResponse<Object>> userSelfRegistrationApi(@RequestBody SignUpModel data) {
		logger.info("Method : userSelfRegistrationApi starts");
		
		logger.info("Method : userSelfRegistrationApi ends");
		return mobileUserRestApiDao.userSelfRegistrationApi(data);
	}
	*/
	/* User Self Registration */
	@PostMapping(value = "/user-self-registration")
	public ResponseEntity<JsonResponse<Object>> userSelfRegistrationApi(@RequestBody Map<String,Object> data) {
		logger.info("Method : userSelfRegistrationApi starts");
		
		data.get("fName");
		
		logger.info("Method : userSelfRegistrationApi ends");
		return mobileUserRestApiDao.userSelfRegistrationApi(data);
	}
	
	/** Update User Profile **/
	@PostMapping(value = "/update-user-profile")
	public ResponseEntity<JsonResponse<Object>> updateUserProfileAPI(@RequestBody UserProfileAPIModel data) {
		logger.info("Method : updateUserProfileAPI starts");
		
		logger.info("Method : updateUserProfileAPI ends");
		return mobileUserRestApiDao.updateUserProfileAPI(data);
	}
	
	@PostMapping(value = "/update-user-profile-image")
	public ResponseEntity<JsonResponse<Object>> updateUserProfileImageAPI(@RequestBody UserProfileAPIModel data) {
		logger.info("Method : updateUserProfileImageAPI starts");
		
		logger.info("Method : updateUserProfileImageAPI ends");
		return mobileUserRestApiDao.updateUserProfileImageAPI(data);
	}
	
	/** User Dashboard **/
	@GetMapping(value = "/user-dashboard")
	public ResponseEntity<JsonResponse<IsEContactFDoctorValidModel>> userDashboard(@RequestParam String userid) {
		logger.info("Method : getPatientDetailsRestApi starts");
		
		logger.info("Method : getPatientDetailsRestApi ends");
		return mobileUserRestApiDao.userDashboard(userid);
	}
	
	@GetMapping(value = "/doctor-available-by-date")
	public ResponseEntity<Object> doctorAvailableByDate(@RequestParam String doctor,@RequestParam String date) {
		logger.info("Method : doctorAvailableByDate starts");
		
		System.out.println(doctor+"   "+date);
		
		logger.info("Method : doctorAvailableByDate ends");
		return mobileUserRestApiDao.doctorAvailableByDate(doctor,date);
	}
//	@GetMapping(value = "/doctor-available-by-date")
//	public ResponseEntity<JsonResponse<Object>> doctorAvailableByDate(@RequestParam String doctor,@RequestParam String date) {
//		logger.info("Method : doctorAvailableByDate starts");
//		
//		logger.info("Method : doctorAvailableByDate ends");
//		return mobileUserRestApiDao.doctorAvailableByDate(doctor,date);
//	}
	
	@GetMapping(value = "/doctor-available-by-time")
	public ResponseEntity<JsonResponse<Object>> doctorAvailableByTime(@RequestParam String doctor,@RequestParam String date,@RequestParam String time) {
		logger.info("Method : doctorAvailableByTime starts");
		
		logger.info("Method : doctorAvailableByTime ends");
		return mobileUserRestApiDao.doctorAvailableByTime(doctor,date,time);
	}
	
	@PostMapping(value = "/post-doctor-appointment")
	public ResponseEntity<JsonResponse<Object>> postDoctorAppointment(@RequestBody DoctorAppointmentModel data) {
		logger.info("Method : postDoctorAppointment starts");
		
		logger.info("Method : postDoctorAppointment ends");
		return mobileUserRestApiDao.postDoctorAppointment(data);
	}
	
//	@GetMapping(value = "/get-user-appointment-list")
//	public ResponseEntity<JsonResponse<List<AppointmentListModel>>> userAppointmentList(@RequestParam String userid) {
//		logger.info("Method : userAppointmentList starts");
//		
//		System.out.println(userid);
//		
//		logger.info("Method : userAppointmentList ends");
//		return mobileUserRestApiDao.getUserAppointmentList(userid);
//	}
	@GetMapping(value = "/get-user-appointment-list")
	public ResponseEntity<JsonResponse<List<AppointmentListModel>>> userAppointmentList(@RequestParam String userid,@RequestParam String status,@RequestParam String date) {
		logger.info("Method : userAppointmentList starts");
		
		logger.info("Method : userAppointmentList ends");
		return mobileUserRestApiDao.getUserAppointmentList(userid,status,date);
	}
	
	/** Appointment List By Date & User - Health Screening - User **/
	@GetMapping(value = "/view-user-screentest-appointment-list")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> userScreenTestAppointmentList(@RequestParam String userid, @RequestParam String appontdt) {
		logger.info("Method : userScreenTestAppointmentList starts");
		
		logger.info("Method : userScreenTestAppointmentList ends");
		return mobileUserRestApiDao.getUserScreenTestAppointmentList(userid,appontdt);
	}
	
	/** Appointment List By Date & User - Health CheckUp - User **/
	@GetMapping(value = "/view-user-checkup-appointment-list")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> userCheckUpAppointmentList(@RequestParam String userid, @RequestParam String appontdt) {
		logger.info("Method : userCheckUpAppointmentList starts");
		
		logger.info("Method : userCheckUpAppointmentList ends");
		return mobileUserRestApiDao.getUserCheckUpAppointmentList(userid,appontdt);
	}
	
	@GetMapping(value = "/view-user-vital-sign-details")
	public ResponseEntity<JsonResponse<List<APIVitalSignModel>>> userVitalSignDetails(@RequestParam String userid) {
		logger.info("Method : userVitalSignDetails starts");
		
		logger.info("Method : userVitalSignDetails ends");
		return mobileUserRestApiDao.getUserVitalSignDetails(userid);
	}
	
	@GetMapping(value = "/view-user-emergency-details-api")
	public ResponseEntity<Object> getEmergencyDetails(@RequestParam String userid) {
		logger.info("Method : getEmergencyDetails starts");
		
		logger.info("Method : getEmergencyDetails ends");
		return mobileUserRestApiDao.getEmergencyDetails(userid);
	}
	
	/*
	 * @GetMapping(value = "/sms-to-emergency-contact-users") public
	 * ResponseEntity<Object> smsToEmergencyContactUsers(@RequestParam String
	 * userid,@RequestParam String mapurl,@RequestParam String longi,@RequestParam
	 * String lati) { logger.info("Method : smsToEmergencyContactUsers starts");
	 * 
	 * logger.info("Method : smsToEmergencyContactUsers ends"); return
	 * mobileUserRestApiDao.smsToEmergencyContactUsers(userid,mapurl,longi,lati); }
	 */
	
	@PostMapping(value = "/sms-to-emergency-contact-users")
	public ResponseEntity<Object> smsToEmergencyContactUsers(@RequestBody PostEmergencyAccessModel data) {
		logger.info("Method : smsToEmergencyContactUsers starts");
		
		logger.info("Method : smsToEmergencyContactUsers ends");
		return mobileUserRestApiDao.smsToEmergencyContactUsers(data.getUserid(),data.getMapurl());
	}
	
	@PostMapping(value = "/post-emergency-contact-api")
	public ResponseEntity<Object> postEmergencyContactApi(@RequestBody EmergencyContactAPIModel data) {
		logger.info("Method : postEmergencyContactApi starts");
		
		logger.info("Method : postEmergencyContactApi ends");
		return mobileUserRestApiDao.postEmergencyContactApi(data);
	}
	
	@PostMapping(value = "/post-family-doctor-api")
	public ResponseEntity<Object> postFamilyDoctorApi(@RequestBody APIEmergencyModel data) {
		logger.info("Method : postFamilyDoctorApi starts");
		
		logger.info("Method : postFamilyDoctorApi ends");
		return mobileUserRestApiDao.postFamilyDoctorApi(data);
	}
	
	@PostMapping(value = "/post-family-details-api")
	public ResponseEntity<Object> postFamilyDetailsApi(@RequestBody PatientFamilyDetailsModel data) {
		logger.info("Method : postFamilyDetailsApi starts");
		
		logger.info("Method : postFamilyDetailsApi ends");
		return mobileUserRestApiDao.postFamilyDetailsApi(data);
	}
	
	@GetMapping(value = "/get-ehealth-user")
	public ResponseEntity<JsonResponse<DropDownModel>> getEhealthUser(@RequestParam String search) {
		logger.info("Method : getEhealthUser starts");
		
		logger.info("Method : getEhealthUser ends");
		return mobileUserRestApiDao.getEhealthUser(search);
	}
	
	@PostMapping(value = "/update-vital-signs")
	public ResponseEntity<Object> updateVitalSigns(@RequestBody List<CountryModel> data) {
		logger.info("Method : updateVitalSigns starts");
		
		logger.info("Method : updateVitalSigns ends");
		return mobileUserRestApiDao.updateVitalSigns(data);
	}
	
	@PostMapping(value = "/post-user-emergency-message")
	public ResponseEntity<Object> postUserEmergencyMessage(@RequestBody EmergencyContactAPIModel data) {
		logger.info("Method : postUserEmergencyMessage starts");
		
		logger.info("Method : postUserEmergencyMessage ends");
		return mobileUserRestApiDao.postUserEmergencyMessage(data);
	}
	
	@GetMapping(value = "/view-user-medicine-details-by-appno")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> viewUserMedicineDetailsByAppNo(@RequestParam String appno) {
		logger.info("Method : viewUserMedicineDetailsByAppNo starts");
		
		logger.info("Method : viewUserMedicineDetailsByAppNo ends");
		return mobileUserRestApiDao.getUserMedicineDetailsByAppNo(appno);
	}
	
	@PostMapping(value = "/find-health-provider-details")
	public ResponseEntity<JsonResponse<List<SearchDetailsModel>>> findHealthProviderDetails(@RequestBody SearchDetailsModel data) {
		logger.info("Method : findHealthProviderDetails starts");
		
		System.out.println(data.getLongi()+"/"+data.getLati()+"/"+data.getAddr()+"/"+data.getCity()+"/"+data.getHealthpro()+"/"+data.getType());
		
		
		System.out.println("city"+data.getCity());
		
		logger.info("Method : findHealthProviderDetails ends");
		return mobileUserRestApiDao.findHealthProviderDetails(data.getLongi(),data.getLati(),data.getAddr(),data.getCity(),data.getHealthpro(),data.getType());
	}
	
	@GetMapping(value = "/delete-medicine-by-app-no")
	public ResponseEntity<Object> deleteMedicineByAppNo(@RequestParam String appno,@RequestParam String srlone,@RequestParam String srltwo) {
		logger.info("Method : deleteMedicineByAppNo starts");
		
		logger.info("Method : deleteMedicineByAppNo ends");
		return mobileUserRestApiDao.deleteMedicineByAppNo(appno,srlone,srltwo);
	}
	
	@PostMapping(value = "/get-pharmacy-list-by-location")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> pharmacyListByLocation(@RequestBody SearchDetailsModel data) {
		logger.info("Method : pharmacyListByLocation starts");
		
		logger.info("Method : pharmacyListByLocation ends");
		return mobileUserRestApiDao.getPharmacyListByLocation(data);
	}
	
	@PostMapping(value = "/get-lab-list-by-location")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> labListByLocation(@RequestBody SearchDetailsModel data) {
		logger.info("Method : labListByLocation starts");
		
		logger.info("Method : labListByLocation ends");
		return mobileUserRestApiDao.getLabListByLocation(data);
	}
	
	@PostMapping(value = "/post-pharmacy-request-api")
	public ResponseEntity<Object> postPharmacyRequestApi(@RequestBody APIPharmacyModel data) {
		logger.info("Method : postEmergencyContactApi starts");
		
		logger.info("Method : postEmergencyContactApi ends");
		return mobileUserRestApiDao.postPharmacyRequestApi(data);
	}
	
	@PostMapping(value = "/post-lab-request-api")
	public ResponseEntity<Object> postLabRequestApi(@RequestBody APIPharmacyModel data) {
		logger.info("Method : postLabRequestApi starts");
		
		logger.info("Method : postLabRequestApi ends");
		return mobileUserRestApiDao.postLabRequestApi(data);
	}
	
	@GetMapping(value = "/view-user-allergy-list-api")
	public ResponseEntity<JsonResponse<List<APIAllergyModel>>> viewUserAllergyListApi(@RequestParam String userid) {
		logger.info("Method : viewUserAllergyListApi starts");
		 
		logger.info("Method : viewUserAllergyListApi ends");
		return mobileUserRestApiDao.viewUserAllergyListApi(userid);
	} 
	
	@GetMapping(value = "/view-user-biomedical-implant-list-api")
	public ResponseEntity<JsonResponse<List<APIBioMedicalModel>>> viewUserBioMedicalImplantListApi(@RequestParam String userid) {
		logger.info("Method : viewUserBioMedicalImplantListApi starts");
		
		logger.info("Method : viewUserBioMedicalImplantListApi ends");
		return mobileUserRestApiDao.viewUserBioMedicalImplantListApi(userid);
	}
	@PostMapping(value = "/post-allergies-api")
	public ResponseEntity<Object> postAllergiesApi(@RequestBody APIAllergyModel data) {
		logger.info("Method : postEmergencyContactApi starts");
		
		logger.info("Method : postEmergencyContactApi ends");
		return mobileUserRestApiDao.postAllergiesApiDao(data);
	}
	
	@PostMapping(value = "/post-biomedical-implants-api")
	public ResponseEntity<Object> postBioMedicalImplantsApi(@RequestBody APIBioMedicalModel data) {
		logger.info("Method : postBioMedicalImplantsApi starts");
		
		logger.info("Method : postBioMedicalImplantsApi ends");
		return mobileUserRestApiDao.postBioMedicalImplantsApi(data);
	}
	
	@PostMapping(value = "/get-pathology-list-by-location")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> pathologyListByLocation(@RequestBody SearchDetailsModel data) {
		logger.info("Method : pathologyListByLocation starts");
		
		logger.info("Method : pathologyListByLocation ends");
		return mobileUserRestApiDao.getPathologyListByLocation(data);
	}
	
	@GetMapping(value = "/view-user-test-details-by-appno")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> viewUserTestDetailsByAppNo(@RequestParam String appno) {
		logger.info("Method : viewUserTestDetailsByAppNo starts");
		
		logger.info("Method : viewUserTestDetailsByAppNo ends");
		return mobileUserRestApiDao.getUserTestDetailsByAppNo(appno);
	}
	
	@GetMapping(value= "/view-user-medical-prescription")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> viewUserPrescriptionDetails(@RequestParam String userid) {
		logger.info("Method : viewUserPrescriptionDetails starts");
		
		logger.info("Method : viewUserPrescriptionDetails ends");
		return mobileUserRestApiDao.viewUserPrescriptionDetails(userid);
	}
	
	@GetMapping(value= "/view-user-test-prescription")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> viewUserTestDetails(@RequestParam String userid) {
		logger.info("Method : viewUserTestDetails starts");
		
		logger.info("Method : viewUserTestDetails ends");
		return mobileUserRestApiDao.viewUserTestDetails(userid);
	}
	
	@PostMapping(value = "/post-organ-donor-details")
	public ResponseEntity<JsonResponse<Object>> addOrganDonorDetails(@RequestBody APIOrganDonationModel data) {
		logger.info("Method : addOrganDonorDetails starts");
		
		logger.info("Method : addOrganDonorDetails ends");
		return mobileUserRestApiDao.addOrganDonorDetails(data);
	}

	@GetMapping(value= "/view-user-donated-organ-list")
	public ResponseEntity<JsonResponse<APIOrganDonationModel>> viewUserDonatedOrganList(@RequestParam String userid) {
		logger.info("Method : viewUserDonatedOrganList starts");
		
		logger.info("Method : viewUserDonatedOrganList ends");
		return mobileUserRestApiDao.viewUserDonatedOrganList(userid);
	}
	
	@GetMapping(value = "/get-user-current-medicine-list-api")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> getUserCurrentMedicineList(@RequestParam String userid) {
		logger.info("Method : getUserCurrentMedicineList starts");
		
		logger.info("Method : getUserCurrentMedicineList ends");
		return mobileUserRestApiDao.getUserCurrentMedicineList(userid);
	}
	
	@GetMapping(value= "/view-government-scheme-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> viewGovernmentSchemeList(@RequestParam String country,@RequestParam String state) {
		logger.info("Method : viewGovernmentSchemeList starts");
		
		logger.info("Method : viewGovernmentSchemeList ends");
		return mobileUserRestApiDao.viewGovernmentSchemeList(country,state);
	}
	
	@DeleteMapping(value = "/delete-from-list-api")
	public ResponseEntity<Object> deleteListAPI(@RequestParam String id,@RequestParam String type) {
		logger.info("Method : deleteListAPI starts");
		
		logger.info("Method : deleteListAPI ends");
		return mobileUserRestApiDao.deleteListAPI(id,type);
	}
	
	@PostMapping(value = "/post-doctor-rating-api")
	public ResponseEntity<Object> postDoctorRatingAPI(@RequestBody DoctorRatingModel data) {
		logger.info("Method : postDoctorRatingAPI starts");
		
		logger.info("Method : postDoctorRatingAPI ends");
		return mobileUserRestApiDao.postDoctorRatingAPI(data);
	}
	
	@PostMapping(value = "/post-medicine-reminder-details")
	public ResponseEntity<JsonResponse<APIMedicineReminderModel>> postMedicineReminderDetails(@RequestBody APIMedicineReminderModel data) {
		logger.info("Method : postMedicineReminderDetails starts");
		
		logger.info("Method : postMedicineReminderDetails ends");
		return mobileUserRestApiDao.postMedicineReminderDetails(data);
	}
	
	@PostMapping(value = "/post-user-health-record-api")
	public ResponseEntity<Object> postUserHealthRecordAPI(@RequestBody HealthRecordModel data) {
		logger.info("Method : postUserHealthRecordAPI starts");
		
		logger.info("Method : postUserHealthRecordAPI ends");
		return mobileUserRestApiDao.postUserHealthRecordAPI(data);
	}
	
	@GetMapping(value = "/get-user-some-details-api")
	public JsonResponse<UserDetailsAPIModel> getUserSomeDetailsAPI(@RequestParam String userid) {
		logger.info("Method : getUserSomeDetailsAPI starts");
		
		logger.info("Method : getUserSomeDetailsAPI ends");
		return mobileUserRestApiDao.getUserSomeDetailsAPI(userid);
	}
	
	@GetMapping(value = "/get-mother-count-list")
	public ResponseEntity<JsonResponse<DropDownModel>> getMotherCountList() {
		logger.info("Method : getMotherCountList starts");

		logger.info("Method : getMotherCountList ends");
		return mobileUserRestApiDao.getMotherCountListDao();
	}
	@GetMapping(value = "/get-patient-aadhaar-exists")
	public Map<String, Boolean> getPatientAadhaarExists(
			@RequestParam String aadhhar) {
		logger.info("Method : getPatientAllMedicineRequestList starts");

		logger.info("Method : getPatientAllMedicineRequestList ends");
		return mobileUserRestApiDao.getPatientAadhaarExistsApi(aadhhar);
	}
	@GetMapping(value = "/get-patient-all-lab-request-list")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> getPatientAllLabRequestList(
			@RequestParam String userid, @RequestParam String page) {
		logger.info("Method : getPatientAllLabRequestList starts");

		logger.info("Method : getPatientAllLabRequestList ends");
		return mobileUserRestApiDao.getPatientAllLabRequestList(userid, page);
	}
	
	@GetMapping(value = "/get-patient-all-medicine-request-list")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> getPatientAllMedicineRequestList(
			@RequestParam String userid, @RequestParam String page) {
		logger.info("Method : getPatientAllMedicineRequestList starts");

		logger.info("Method : getPatientAllMedicineRequestList ends");
		return mobileUserRestApiDao.getPatientAllMedicineRequestList(userid, page);
	}
	
	@GetMapping(value = "/view-pharmacy-list-api")
	public ResponseEntity<JsonResponse<DropDownModel>> viewPharmacyListApi() {
		logger.info("Method : viewPharmacyListApi starts");
		 
		logger.info("Method : viewPharmacyListApi ends");
		return mobileUserRestApiDao.viewPharmacyListApi();
	} 
	@GetMapping(value = "/view-lab-list-api")
	public ResponseEntity<JsonResponse<DropDownModel>> viewLabListApi() {
		logger.info("Method : viewLabListApi starts");
		 
		logger.info("Method : viewLabListApi ends");
		return mobileUserRestApiDao.viewLabListApi();
	} 
	
	@GetMapping(value = "/view-patient-medicine-dose-details-api")
	public ResponseEntity<JsonResponse<List<APIMedicationModel>>> viewPatientMedicineDoseDetails(@RequestParam String userid,@RequestParam String mdate) {
		logger.info("Method : viewPatientMedicineDoseDetails starts");
		
		logger.info("Method : viewPatientMedicineDoseDetails ends");
		return mobileUserRestApiDao.viewPatientMedicineDoseDetails(userid,mdate);
	}
	
	@PostMapping(value = "/post-thyrocare-order-details")
	public ResponseEntity<JsonResponse<Object>> postThyrocareOrderDetails(@RequestBody OrderRequest data) {
		logger.info("Method : postThyrocareOrderDetails starts");

		logger.info("Method : postThyrocareOrderDetails ends");
		return mobileUserRestApiDao.postThyrocareOrderDetails(data);
	}
	
	@GetMapping(value = "/get-user-thyroOrderlist-list")
	public JsonResponse<Object> getUserThyroOrderList(@RequestParam String userid) {
		logger.info("Method : getUserThyroOrderList starts");
		 
		logger.info("Method : getUserThyroOrderList ends");
		return mobileUserRestApiDao.getUserThyroOrderList(userid);
	}
	
	@GetMapping(value = "/update-user-thyroCancel-List")
	public JsonResponse<Object> updateuserthyroCancellist(@RequestParam String userid, @RequestParam String orderid) {
		logger.info("Method : updateuserthyroCancellist starts");
		 
		logger.info("Method : updateuserthyroCancellist ends");
		return mobileUserRestApiDao.updateuserthyroCancelList(userid,orderid);
	}
	@GetMapping(value = "/stemcell-data-view")
	public JsonResponse<List<DropDownModel>> stemcellDataView() {
		logger.info("Method : stemcellDataView starts");
		 
		logger.info("Method : stemcellDataView ends");
		return mobileUserRestApiDao.stemcellDataView();
	}
	
	@GetMapping(value = "/view-new-govt-schemes")
	public JsonResponse<List<GovtSchemeViewNewModel>> govtSchemesDataView(String type) {
		logger.info("Method : govtSchemesDataView starts");
		 
		logger.info("Method : govtSchemesDataView ends");
		return mobileUserRestApiDao.govtSchemesDataView(type);
	}
	@GetMapping(value = "/govt-scheme-type-dropdown")
	public JsonResponse<List<DropDownModel>> govtSchemeType() {
		logger.info("Method : govtSchemeType starts");
		 
		logger.info("Method : govtSchemeType ends");
		return mobileUserRestApiDao.govtSchemeType();
	}
	
	@GetMapping(value = "/health-days-data-view")
	public JsonResponse<List<DropDownModel>> healthDaysDataView() {
		logger.info("Method : healthDaysDataView starts");
		 
		logger.info("Method : healthDaysDataView ends");
		return mobileUserRestApiDao.healthDaysDataView();
	}
	@GetMapping(value = "/view-fitness-vedio-data")
	public JsonResponse<List<DropDownModel>> fitnessVedioDataView() {
		logger.info("Method : fitnessVedioDataView starts");
		 
		logger.info("Method : fitnessVedioDataView ends");
		return mobileUserRestApiDao.fitnessVedioDataView();
	}
	
	@GetMapping(value = "/view-medipedia-pdf-data")
	public JsonResponse<List<DropDownModel>> medpediaPdfDataView() {
		logger.info("Method : medpediaPdfDataView starts");
		 
		logger.info("Method : medpediaPdfDataView ends");
		return mobileUserRestApiDao.medpediaPdfDataView();
	}
	
	@GetMapping(value = "/myalbum-type-dropdown")
	public JsonResponse<List<DropDownModel>> myalbumType() {
		logger.info("Method : myalbum starts");
		 
		logger.info("Method : myalbum ends");
		return mobileUserRestApiDao.myalbumType();
	}
	@GetMapping(value = "/get-screening-test-report-digitally")
	public JsonResponse<Object> getScreeningTestReportDigitally(@RequestParam String patient_id, @RequestParam String screening_date) {
		logger.info("Method : getScreeningTestReportDigitally starts");
		
		logger.info("Method : getScreeningTestReportDigitally ends");
		return mobileUserRestApiDao.getScreeningTestReportDigitally(patient_id,screening_date);
	}
	
	@PostMapping(value = "/save-payment-details-web-regd")
	public JsonResponse<Object> savePaymentDetails(@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : savePaymentDetails starts");
		logger.info("Method : savePaymentDetails starts");
		return mobileUserRestApiDao.savePaymentDetailsDao(dropDownModel);
	}
	
	
	/**************************************
	 * start function for save test transaction details
	 *****************************/
	@PostMapping(value = "/rest-save-payment-status")
	public JsonResponse<SignUpModel> savePaymentStatus(@RequestBody Map<String,Object> map) {
		logger.info("Method : savePaymentStatus starts");
		logger.info("Method : savePaymentStatus starts");
		return mobileUserRestApiDao.savePaymentStatusDao(map);
	}
	
}
