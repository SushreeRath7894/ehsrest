
package nirmalya.aatithya.restmodule.api.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.dao.ShowEmrAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIPatientHistoryModel;
import nirmalya.aatithya.restmodule.api.model.InsuranceAPIModel;
import nirmalya.aatithya.restmodule.api.model.PatientFamilyDetailsModel;
import nirmalya.aatithya.restmodule.api.model.PatientImmunizationDetailsModel;
import nirmalya.aatithya.restmodule.api.model.PatientLifeStyleHistoryModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "api")
public class ShowEmrAPIController {
	@Autowired
	ShowEmrAPIDao showEmrAPIDao;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(ShowEmrAPIController.class);

	@GetMapping(value = "/get-smoking-details-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getSmokingList() {
		logger.info("Method : getSmokingList starts");

		logger.info("Method : getSmokingList ends");
		return showEmrAPIDao.getSmokingList();
	}

	@GetMapping(value = "/get-alchohol-details-api")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getAlcoholList() {
		logger.info("Method : getAlcoholList starts");

		logger.info("Method : getAlcoholList ends");
		return showEmrAPIDao.getAlcoholList();
	}

	@GetMapping(value = "/get-patient-diet-api")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getPatientDietList() {
		logger.info("Method : getPatientDietList starts");

		logger.info("Method : getPatientDietList ends");
		return showEmrAPIDao.getPatientDietList();
	}

	@GetMapping(value = "/get-patient-insurance-list-api")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getPatientInsuranceListApi(@RequestParam String userid) {
		logger.info("Method : getPatientInsuranceListApi starts");

		logger.info("Method : getPatientInsuranceListApi ends");
		return showEmrAPIDao.getPatientInsuranceListApi(userid);
	}

	@GetMapping(value = "/get-patient-insurance-details-api")
	public ResponseEntity<JsonResponse<InsuranceAPIModel>> getPatientInsuranceDetailsApi(@RequestParam String key) {
		logger.info("Method : getPatientInsuranceDetailsApi starts");

		logger.info("Method : getPatientInsuranceDetailsApi ends");
		return showEmrAPIDao.getPatientInsuranceDetailsApi(key);
	}

	@PostMapping(value = "/post-insurance-details", headers = "content-type=multipart/*", consumes = {
			"application/*" })
	public ResponseEntity<JsonResponse<Object>> postInsuranceDetails(InsuranceAPIModel data) {
		logger.info("Method : postInsuranceDetails starts");


		logger.info("Method : postInsuranceDetails ends");
		return showEmrAPIDao.postInsuranceDetails(data);
	}

	@PostMapping(value = "/post-patient-lifestyle-details")
	public ResponseEntity<JsonResponse<Object>> postPatientLifeStyle(@RequestBody PatientLifeStyleHistoryModel data) {
		logger.info("Method : postPatientLifeStyle starts");

		logger.info("Method : postPatientLifeStyle ends");
		return showEmrAPIDao.postPatientLifeStyle(data);
	}

	@GetMapping(value = "/get-patient-lifestyle-details")
	public ResponseEntity<JsonResponse<PatientLifeStyleHistoryModel>> getPatientLifeStyleList(
			@RequestParam String userid) {
		logger.info("Method : getPatientLifeStyleList starts");

		logger.info("Method : getPatientLifeStyleList ends");
		return showEmrAPIDao.getPatientLifeStyleList(userid);
	}

	@GetMapping(value = "/get-immunization-type-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getimmunizationType() {
		logger.info("Method : getimmunizationType starts");

		logger.info("Method : getimmunizationType ends");
		return showEmrAPIDao.getimmunizationType();
	}

	@PostMapping(value = "/post-patient-immunization-details")
	public ResponseEntity<JsonResponse<Object>> postPatientImmunizationDetails(
			@RequestBody PatientImmunizationDetailsModel data) {
		logger.info("Method : postPatientImmunizationDetails starts");

		logger.info("Method : postPatientImmunizationDetails ends");
		return showEmrAPIDao.postPatientImmunizationDetails(data);
	}

	@GetMapping(value = "/get-immunization-patient-details")
	public ResponseEntity<JsonResponse<List<PatientImmunizationDetailsModel>>> getPatientImmunizationDetails(
			@RequestParam String userid) {
		logger.info("Method : getPatientImmunizationDetails starts");

		logger.info("Method : getPatientImmunizationDetails ends");
		return showEmrAPIDao.getPatientImmunizationDetails(userid);
	}

	@GetMapping(value = "/get-update-immunization-status")
	public ResponseEntity<JsonResponse<PatientImmunizationDetailsModel>> getPatientImmunizationStatus(
			@RequestParam String slno, @RequestParam String status) {
		logger.info("Method : getPatientImmunizationStatus starts");

		logger.info("Method : getPatientImmunizationStatus ends");
		return showEmrAPIDao.getPatientImmunizationStatus(slno, status);
	}

	@GetMapping(value = "/get-patient-family-details")
	public ResponseEntity<JsonResponse<List<PatientFamilyDetailsModel>>> getPatientFamilyDetails(
			@RequestParam String userid) {
		logger.info("Method : getPatientFamilyDetails starts");

		logger.info("Method : getPatientFamilyDetails ends");
		return showEmrAPIDao.getPatientFamilyDetailsDao(userid);
	}

	@GetMapping(value = "/get-patient-medical-history")
	public ResponseEntity<JsonResponse<APIPatientHistoryModel>> getPatientMedicalHistory(@RequestParam String userid) {
		logger.info("Method : getPatientMedicalHistory starts");

		logger.info("Method : getPatientMedicalHistory ends");
		return showEmrAPIDao.getPatientMedicalHistoryDao(userid);
	}
	
	
	//*For Aditya Birla Insurance*//
	
	@GetMapping(value = "/get-insurance-title-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> gettitleList() {
		logger.info("Method : gettitleList starts");

		logger.info("Method : gettitleList ends");
		return showEmrAPIDao.gettitleList();
	}
	@GetMapping(value = "/get-insurance-relationCode-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getpincodeList() {
		logger.info("Method : getrelationCodeList starts");

		logger.info("Method : getrelationCodeList ends");
		return showEmrAPIDao.getrelationCodeList();
	}
	@GetMapping(value = "/get-insurance-maritalstatus-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getmaritalStatusList() {
		logger.info("Method : getmaritalStatusList starts");

		logger.info("Method : getmaritalStatusList ends");
		return showEmrAPIDao.getmaritalStatusList();
	}
	@GetMapping(value = "/get-insurance-ocupation-list")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getoccupationList() {
		logger.info("Method : getoccupationList starts");

		logger.info("Method : getoccupationList ends");
		return showEmrAPIDao.getoccupationList();
	}
}
