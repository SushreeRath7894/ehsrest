package nirmalya.aatithya.restmodule.pm.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.pm.dao.RestCountryDashboardDao;
import nirmalya.aatithya.restmodule.pm.model.RestHieDashboardModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@RestController
@RequestMapping("pm/")
public class RestCountryDashboardController {
	Logger logger = LoggerFactory.getLogger(RestCountryDashboardController.class);

	@Autowired

	RestCountryDashboardDao restCountryDashboardDao;
	
	// count test details
	@GetMapping(value = "rest-getCountCountryDashboards")
	public ResponseEntity<JsonResponse<RestHieDashboardModel>> getCountCountryDashboard(
			@RequestParam("country") String country, @RequestParam("date") String date,
			@RequestParam("type") String type) {
		logger.info("Method : getCountCountryDashboard starts");

		logger.info("Method :getCountCountryDashboard ends");
		return restCountryDashboardDao.getCountCountryDashboard(country, date, type);
	}
	
	// Total Medical Emergencies

		@GetMapping(value = "rest-getTotalMedicalEmergencys")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalMedicalEmergency(
				@RequestParam("country") String country, @RequestParam("date") String date,
				@RequestParam("type") String type) {
			logger.info("Method : getTotalMedicalEmergency starts");

			logger.info("Method :getTotalMedicalEmergency ends");
			return restCountryDashboardDao.getTotalMedicalEmergency(country, date, type);
		}
		//Total Accidental Cases
		@GetMapping(value = "rest-getTotalAccidentalCase")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAccidentalCases(@RequestParam("country") String country,@RequestParam("date") String date,@RequestParam("type") String type) {
			logger.info("Method : getTotalAccidentalCases starts");

			logger.info("Method :getTotalAccidentalCases ends");
			return restCountryDashboardDao.getTotalAccidentalCases(country,date,type);
		}
		
		//Total Ambulance Called
		@GetMapping(value = "rest-getTotalAmbulanceCalleds")
		public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAmbulanceCalled(
				@RequestParam("country") String country, @RequestParam("date") String date,
				@RequestParam("type") String type) {
			logger.info("Method : getTotalAmbulanceCalled starts");

			logger.info("Method :getTotalAmbulanceCalled ends");
			return restCountryDashboardDao.getTotalAmbulanceCalled(country, date, type);
		}
		
		// Total Organ Donated

				@GetMapping(value = "rest-getTotalOrganDonateds")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalOrganDonated(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalOrganDonated starts");

					logger.info("Method :getTotalOrganDonated ends");
					return restCountryDashboardDao.getTotalOrganDonated(country, date, type);
				}
				
				//Total Life Saved
				@GetMapping(value = "rest-getTotalLifeSaveds")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalLifeSaved(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalLifeSaved starts");

					logger.info("Method :getTotalLifeSaved ends");
					return restCountryDashboardDao.getTotalLifeSaved(country, date, type);
				}
				// Pathology Lab
				@GetMapping(value = "rest-getTotalBloodDonateds")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalBloodDonated(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalBloodDonated starts");

					logger.info("Method :getTotalBloodDonated ends");
					return restCountryDashboardDao.getTotalBloodDonated(country, date, type);
				}	
				
				@GetMapping(value = "rest-getTotalDeliveries")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDeliveries(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalDeliveries starts");

					logger.info("Method :getTotalDeliveries ends");
					return restCountryDashboardDao.getTotalDeliveries(country, date, type);
				}
				// Pathology Lab
				@GetMapping(value = "rest-getTotalDischarge")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDischarge(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalDischarge starts");

					logger.info("Method :getTotalDischarge ends");
					return restCountryDashboardDao.getTotalDischarge(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalDeath")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalDeath(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalDeath starts");

					logger.info("Method :getTotalDeath ends");
					return restCountryDashboardDao.getTotalDeath(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalAdmission")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAdmission(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalAdmission starts");

					logger.info("Method :getTotalAdmission ends");
					return restCountryDashboardDao.getTotalAdmission(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalHealthCardDistributed")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalHealthCardDistributed(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalHealthCardDistributed starts");

					logger.info("Method :getTotalHealthCardDistributed ends");
					return restCountryDashboardDao.getTotalHealthCardDistributed(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalWristDistributed")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalWristDistributed(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalWristDistributed starts");

					logger.info("Method :getTotalWristDistributed ends");
					return restCountryDashboardDao.getTotalWristDistributed(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalPatientByGender")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientByGender(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalPatientByGender starts");

					logger.info("Method :getTotalPatientByGender ends");
					return restCountryDashboardDao.getTotalPatientByGender(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalPatientHospital")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientHospital(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalPatientHospital starts");

					logger.info("Method :getTotalPatientHospital ends");
					return restCountryDashboardDao.getTotalPatientHospital(country, date, type);
				}	
				
				// Pathology Lab
				@GetMapping(value = "rest-getTotalPatientDivision")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientDivision(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalPatientDivision starts");

					logger.info("Method :getTotalPatientDivision ends");
					return restCountryDashboardDao.getTotalPatientDivision(country, date, type);
				}	
				
				//Patient by Bucket
				@GetMapping(value = "rest-getTotalPatientBucket")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalPatientBucket(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalPatientBucket starts");

					logger.info("Method :getTotalPatientBucket ends");
					return restCountryDashboardDao.getTotalPatientBucket(country, date, type);
				}	
				
				//Avg waiting time by Division
				@GetMapping(value = "rest-getTotalAvgWaitDivision")
				public ResponseEntity<JsonResponse<List<RestHieDashboardModel>>> getTotalAvgWaitDivision(
						@RequestParam("country") String country, @RequestParam("date") String date,
						@RequestParam("type") String type) {
					logger.info("Method : getTotalAvgWaitDivision starts");

					logger.info("Method :getTotalAvgWaitDivision ends");
					return restCountryDashboardDao.getTotalAvgWaitDivision(country, date, type);
				}	
				
				/*
				 * Total Medical Emergencies
				 */

				@GetMapping(value = "rest-getTotalMedicalEmergency-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalMedicalEmergency(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalMedicalEmergency starts");

					logger.info("Method :getTotalMedicalEmergency ends");
					return restCountryDashboardDao.getTotalMedicalEmergencyAggrid(country, value);
				}
				
				/*
				 * Total Accidental Cases
				 */

				@GetMapping(value = "rest-getTotalAccidental-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalAccidental(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalAccidental starts");

					logger.info("Method :getTotalAccidental ends");
					return restCountryDashboardDao.getTotalAccidentalAggrid(country, value);
				}
				
				/*
				 * Total Ambulance Called
				 */

				@GetMapping(value = "rest-getTotalAmbulance-aggrids")
				public JsonResponse<List<RestCmDashboardModel>> getTotalAmbulance(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalAmbulance starts");

					logger.info("Method :getTotalAmbulance ends");
					return restCountryDashboardDao.getTotalAmbulanceAggrid(country, value);
				}
				
				/*
				 * Total Organ Donated
				 */

				@GetMapping(value = "rest-getTotalOrgan-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalOrgan(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalOrgan starts");

					logger.info("Method :getTotalOrgan ends");
					return restCountryDashboardDao.getTotalOrganAggrid(country, value);
				}
				
				/*
				 * Total Life Saved
				 */

				@GetMapping(value = "rest-getTotalLifeSave-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalLifeSave(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalLifeSave starts");

					logger.info("Method :getTotalLifeSave ends");
					return restCountryDashboardDao.getTotalLifeSaveAggrid(country, value);
				}
				
				/*
				 * Total Blood Donated
				 */

				@GetMapping(value = "rest-getTotalBloodDonate-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalBloodDonate(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalBloodDonate starts");

					logger.info("Method :getTotalBloodDonate ends");
					return restCountryDashboardDao.getTotalBloodDonateAggrid(country, value);
				}
				
				/*
				 * Total Deliveries
				 */

				@GetMapping(value = "rest-getTotalDeliveries-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalDeliveries(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalDeliveries starts");

					logger.info("Method :getTotalDeliveries ends");
					return restCountryDashboardDao.getTotalDeliveriesAggrid(country, value);
				}
				
				/*
				 * Total Discharge
				 */

				@GetMapping(value = "rest-getTotalDischarge-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalDischarge(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalDischarge starts");

					logger.info("Method :getTotalDischarge ends");
					return restCountryDashboardDao.getTotalDischargeAggrid(country, value);
				}
				
				/*
				 *Total Admissions
				 */

				@GetMapping(value = "rest-getTotalAdmission-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalAdmission(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalAdmission starts");

					logger.info("Method :getTotalAdmission ends");
					return restCountryDashboardDao.getTotalAdmissionAggrid(country, value);
				}
				
				/*
				 * Total Deaths
				 */

				@GetMapping(value = "rest-getTotalDeath-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalDeath(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalDeath starts");

					logger.info("Method :getTotalDeath ends");
					return restCountryDashboardDao.getTotalDeathAggrid(country, value);
				}
				
				/*
				 * Total Insurance Service Provider
				 */

				/*
				 * @GetMapping(value = "rest-getTotalInsuranceProvider-aggrid") public
				 * JsonResponse<List<RestCmDashboardModel>>
				 * getTotalInsuranceProvide(@RequestParam String country,
				 * 
				 * @RequestParam String value) {
				 * logger.info("Method : getTotalInsuranceProvider starts");
				 * 
				 * logger.info("Method :getTotalInsuranceProvider ends"); return
				 * restCountryDashboardDao.getTotalInsuranceProvideAggrid(country, value); }
				 */
				
				/*
				 * Total Wrist Band Distributed
				 */

				@GetMapping(value = "rest-getTotalWristBand-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalWristBand(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalWristBand starts");

					logger.info("Method :getTotalWristBand ends");
					return restCountryDashboardDao.getTotalWristBandAggrid(country, value);
				}
				
				/*
				 * Patient by Gender
				 */

				@GetMapping(value = "rest-getTotalPatientGender-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalPatientGender(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalPatientGender starts");

					logger.info("Method :getTotalPatientGender ends");
					return restCountryDashboardDao.getTotalPatientGenderAggrid(country, value);
				}
				
				/*
				 * Patient by Hospital
				 */

				@GetMapping(value = "rest-getTotalPhospital-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalPhospital(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalPhospital starts");

					logger.info("Method :getTotalPhospital ends");
					return restCountryDashboardDao.getTotalPhospitalAggrid(country, value);
				}
				
				/*
				 * Patient by Division
				 */

				@GetMapping(value = "rest-getTotalPatientDivision-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalPatientDivision(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalPatientDivision starts");

					logger.info("Method :getTotalPatientDivision ends");
					return restCountryDashboardDao.getTotalPatientDivisionAggrid(country, value);
				}
				
				/*
				 * Patient by Bucket
				 */

				@GetMapping(value = "rest-getTotalPatientBucket-aggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalPatientBucket(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalPatientBucket starts");

					logger.info("Method :getTotalPatientBucket ends");
					return restCountryDashboardDao.getTotalPatientBucketAggrid(country, value);
				}
				
				/*
				 * Avg waiting time by Division
				 */

				@GetMapping(value = "rest-getTotalAvgWaitingAggrid")
				public JsonResponse<List<RestCmDashboardModel>> getTotalAvgWaitingAggrid(@RequestParam String country,
						@RequestParam String value) {
					logger.info("Method : getTotalAvgWaitingAggrid starts");

					logger.info("Method :getTotalAvgWaitingAggrid ends");
					return restCountryDashboardDao.getTotalAvgWaitingAggrid(country, value);
				}
}
