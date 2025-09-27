package nirmalya.aatithya.restmodule.dashboard.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DashBoardPieChartModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.dao.RestCmDao;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.model.DmDashboardRestModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@RestController
@RequestMapping("user/")
public class RestCmController {

	Logger logger = LoggerFactory.getLogger(RestCmController.class);

	@Autowired

	RestCmDao cmDashboardDao;

	@GetMapping(value = "genderWise-patientnocm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardGenderWisePatientno(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : viewcmDashboardDailyRegistration starts");

		logger.info("Method :viewcmDashboardDailyRegistration ends");
		return cmDashboardDao.cmDashboardGenderWisePatientno(state, date, type);
	}

	@GetMapping(value = "areWise-patientnocm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardAreaWisePatientno(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : cmDashboardAreaWisePatientno starts");

		logger.info("Method :cmDashboardAreaWisePatientno ends");
		return cmDashboardDao.cmDashboardAreaWisePatientno(state, date, type);
	}

	@GetMapping(value = "ageWise-patientnocm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardAgeWisePatientno(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");

		logger.info("Method :cmDashboardAgeWisePatientno ends");
		return cmDashboardDao.cmDashboardAgeWisePatientno(state, date, type);
	}

	@GetMapping(value = "diseaseWise-patientnocm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardDiseaseMaleFemaleWisePatientno(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");

		logger.info("Method :cmDashboardAgeWisePatientno ends");
		return cmDashboardDao.cmDashboardDiseaseMaleFemaleWisePatientno(state, date, type);
	}

	@GetMapping(value = "riskWise-patientnocm")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardRiskWisePatientno(
			@RequestParam String stateId, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardRiskWisePatientno starts");

		logger.info("Method :cmDashboardRiskWisePatientno ends");
		return cmDashboardDao.cmDashboardRiskWisePatientno(stateId, date, type);
	}

	@GetMapping(value = "phcWise-patientnocm")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardPhcWisePatientno(
			@RequestParam String stateId, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardPhcWisePatientno starts");

		logger.info("Method :cmDashboardRiskWisePatientno ends");
		return cmDashboardDao.cmDashboardPhcWisePatientno(stateId, date, type);
	}

	/*
	 * @GetMapping(value = "dieaseWise-patientno") public
	 * ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>
	 * cmDashboardDieaseWisePatientno(@RequestParam String stateId,@RequestParam
	 * String date,@RequestParam String type) {
	 * logger.info("Method : cmDashboardDieaseWisePatientno starts");
	 * 
	 * logger.info("Method :cmDashboardDieaseWisePatientno ends"); return
	 * cmDashboardDao.cmDashboardDieaseWisePatientno(stateId,date,type); }
	 */
	@GetMapping(value = "percentageDieaseWise-patientnocm")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> cmDashboardpercentageDieaseWisePatientno(
			@RequestParam String stateId, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardpercentageDieaseWisePatientno starts");

		logger.info("Method :cmDashboardpercentageDieaseWisePatientno ends");
		return cmDashboardDao.cmDashboardpercentageDieaseWisePatientno(stateId, date, type);
	}

	// Total Health Checkup Status

	@GetMapping(value = "rest-totalHealthCheckupcm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> totalHealthCheckup(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : totalHealthCheckup starts");

		logger.info("Method :totalHealthCheckup ends");
		return cmDashboardDao.totalHealthCheckup(state, date, type);
	}

	// High Risk Data Location Wise

	@GetMapping(value = "rest-getHighRiskLocationWisecm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskLocationWise(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getHighRiskLocationWise starts");

		logger.info("Method :totalHealthCheckup ends");
		return cmDashboardDao.getHighRiskLocationWise(state, date, type);
	}

	// Rest Disese wise total patient no
	@GetMapping(value = "dieaseWise-patientnocm")
	public JsonResponse<List<CMDashboardGraphicalModel>> cmDashboardDieaseWisePatientno(@RequestParam String state,
			@RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardDieaseWisePatientno starts");

		logger.info("Method :cmDashboardDieaseWisePatientno ends");
		return cmDashboardDao.cmDashboardDieaseWisePatientnoDao(state, date, type);
	}

	// Treanding Disease

	@GetMapping(value = "treanding-diseasecm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> cmDashboardTreandingDisease(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : cmDashboardTreandingDisease starts");

		logger.info("Method :cmDashboardTreandingDisease ends");
		return cmDashboardDao.cmDashboardTreandingDisease(state, date, type);
	}

	// count test details
	@GetMapping(value = "rest-countTestDetailscm")
	public ResponseEntity<JsonResponse<CMDashboardGraphicalModel>> countTestDetails(@RequestParam("state") String state,
			@RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : countTestDetails starts");

		logger.info("Method :countTestDetails ends");
		return cmDashboardDao.countTestDetailsDao(state, date, type);
	}

	/*
	 * for State list id
	 */

	@RequestMapping(value = "cmDashboardGetIdds", method = { RequestMethod.GET })
	public List<RestCmDashboardModel> cmDashboardGetIdd1(@RequestParam String id) {
		logger.info("Method : cmDashboardGetIdd starts");

		logger.info("Method : cmDashboardGetIdd ends");
		return cmDashboardDao.cmDashboardGetIdd(id);
	}

	/**
	 * Rest Controller - Get district List For Drop Down
	 *
	 */
	@GetMapping(value = "areWise-getDiseaseBodyAnalyser")
	public JsonResponse<List<CMDashboardGraphicalModel>> getDiseaseBodyAnalyser(@RequestParam("state") String state,
			@RequestParam("diease") String diease) {
		logger.info("Method : getDiseaseBodyAnalyser starts");

		logger.info("Method : getDiseaseBodyAnalyser ends");
		return cmDashboardDao.getDiseaseBodyAnalyser(state, diease);
	}

	@GetMapping(value = "rest-countTestDisease")
	public JsonResponse<List<DropDownModel>> countTestDisease(@RequestParam String state) {
		logger.info("Method : countTestDisease starts");

		logger.info("Method : countTestDisease ends");
		return cmDashboardDao.countTestDisease(state);
	}

	/*
	 * @GetMapping(value = "disease-getRiskWiseCount") public
	 * JsonResponse<List<CMDashboardGraphicalModel>>
	 * getRiskWiseCount(@RequestParam("state") String state,
	 * 
	 * @RequestParam("diease") String diease) {
	 * logger.info("Method : getRiskWiseCount starts");
	 * 
	 * logger.info("Method : getRiskWiseCount ends"); return
	 * cmDashboardDao.getRiskWiseCount(state,diease); }
	 */

	// Total Bp

	@GetMapping(value = "rest-getTotalBpPie")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBp(@RequestParam("state") String state,
			@RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalBp starts");

		logger.info("Method :getTotalBp ends");
		return cmDashboardDao.getTotalBp(state, date, type);
	}

	// Total Bmi

	@GetMapping(value = "rest-getTotalBmi")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmi(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalBmi starts");

		logger.info("Method :getTotalBmi ends");
		return cmDashboardDao.getTotalBmi(state, date, type);
	}

	// Total getTotalThyroid

	@GetMapping(value = "rest-getTotalThyroid")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroid(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalThyroid starts");

		logger.info("Method :getTotalThyroid ends");
		return cmDashboardDao.getTotalThyroid(state, date, type);
	}

	// Total getTotalLiverDisease

	@GetMapping(value = "rest-getTotalLiverDisease")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDisease(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalLiverDisease starts");

		logger.info("Method :getTotalLiverDisease ends");
		return cmDashboardDao.getTotalLiverDisease(state, date, type);
	}

	// Total getTotalKidney

	@GetMapping(value = "rest-getTotalKidney")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidney(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalKidney starts");

		logger.info("Method :getTotalKidney ends");
		return cmDashboardDao.getTotalKidney(state, date, type);
	}

	// Total getTotalHeartDisease

	@GetMapping(value = "rest-getTotalHeartDisease")
	public ResponseEntity<JsonResponse<List<DashBoardPieChartModel>>> getTotalHeartDisease(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalHeartDisease starts");

		logger.info("Method :getTotalHeartDisease ends");
		return cmDashboardDao.getTotalHeartDisease(state, date, type);
	}

	// Total getTotalCopronaryDisease

	@GetMapping(value = "rest-getTotalCopronaryDisease")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCopronaryDisease(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalCopronaryDisease starts");

		logger.info("Method :getTotalCopronaryDisease ends");
		return cmDashboardDao.getTotalCopronaryDisease(state, date, type);
	}

	// Total getTotalCardioVascularDisease

	@GetMapping(value = "rest-getTotalCardioVascularDisease")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDisease(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalCardioVascularDisease starts");

		logger.info("Method :getTotalCardioVascularDisease ends");
		return cmDashboardDao.getTotalCardioVascularDisease(state, date, type);
	}

	// Total getTotalSugar

	@GetMapping(value = "rest-getTotalSugar")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalSugar(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalSugar starts");

		logger.info("Method :getTotalSugar ends");
		return cmDashboardDao.getTotalSugar(state, date, type);
	}

	// Total getTotalMyeloma
	@GetMapping(value = "rest-getTotalMyeloma")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMyeloma(
			@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
		logger.info("Method : getTotalMyeloma starts");

		logger.info("Method :getTotalMyeloma ends");
		return cmDashboardDao.getTotalMyeloma(state, date, type);
	}
	
	// Area Wise Total Health Checkup Drill down

		@GetMapping(value = "rest-getAreaHlthChkDrkdwn")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAreaHlthChkDrkdwn(
				@RequestParam("state") String state, @RequestParam("value") String value) {
			logger.info("Method : getAreaHlthChkDrkdwn starts");

			logger.info("Method :getAreaHlthChkDrkdwn ends");
			return cmDashboardDao.getAreaHlthChkDrkdwn(state, value);
		}

		/*
		 * Area Wise Total Health Checkup Ag grid
		 */

		@GetMapping(value = "rest-arawiseHealthChkupagGrid")
		public JsonResponse<List<RestCmDashboardModel>> arawiseHealthChkupagGrid(@RequestParam String state,
				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : arawiseHealthChkupagGrid starts");

			logger.info("Method :arawiseHealthChkupagGrid ends");
			return cmDashboardDao.arawiseHealthChkupagGrid(state, value1, value2);
		}

		// Total Health Checkup Status Drill down

		@GetMapping(value = "rest-getHlthChkStatusDrkdwn")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHlthChkStatusDrkdwn(
				@RequestParam("state") String state, @RequestParam("value") String value,@RequestParam("gender1") String gender1) {
			logger.info("Method : getHlthChkStatusDrkdwn starts");

			logger.info("Method :getHlthChkStatusDrkdwn ends");
			return cmDashboardDao.getHlthChkStatusDrkdwn(state, value,gender1);
		}
		/*
		 * Total Health Checkup Status Ag grid
		 */

		@GetMapping(value = "rest-getHlthChkStatusDiseasewisedrilldwn")
		public JsonResponse<List<CMDashboardGraphicalModel>> getHlthChkStatusDiseasewisedrilldwn(@RequestParam String state,
				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");

			logger.info("Method :getHlthChkStatusDiseasewisedrilldwn ends");
			return cmDashboardDao.getHlthChkStatusDiseasewisedrilldwn(state, value1, value2);
		}
		/*
		 * Total Health Checkup Status Ag grid
		 */

		@GetMapping(value = "rest-healthChkupStatusagGrid")
		public JsonResponse<List<RestCmDashboardModel>> healthChkupStatusagGrid(@RequestParam String state,
				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : healthChkupStatusagGrid starts");

			logger.info("Method :healthChkupStatusagGrid ends");
			return cmDashboardDao.healthChkupStatusagGrid(state, value1, value2);
		}

		// Age Wise Total Health Check-Up Drill down

		@GetMapping(value = "rest-getAgeWiseTotalHealthDrkdwn")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgeWiseTotalHealthDrkdwn(
				@RequestParam("state") String state, @RequestParam("value") String value) {
			logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");

			logger.info("Method :getAgeWiseTotalHealthDrkdwn ends");
			return cmDashboardDao.getAgeWiseTotalHealthDrkdwn(state, value);
		}
		
		/*
		 * Age Wise Total Health Check-Up Ag grid
		 */

		@GetMapping(value = "rest-getAgeWiseAggrid")
		public JsonResponse<List<RestCmDashboardModel>> getAgeWiseAggrid(@RequestParam String state,
				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : getAgeWiseAggrid starts");

			logger.info("Method :getAgeWiseAggrid ends");
			return cmDashboardDao.getAgeWiseAggrid(state, value1, value2);
		}

		/*
		 *Total Health Check-Up Ag grid
		 */

		@GetMapping(value = "rest-agewiseHealthchkupAggrid")
		public JsonResponse<List<RestCmDashboardModel>> agewiseHealthchkupAggrid(@RequestParam String state,
				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : agewiseHealthchkupAggrid starts");

			logger.info("Method :agewiseHealthchkupAggrid ends");
			return cmDashboardDao.agewiseHealthchkupAggrid(state, value1, value2);
		}
		// High Risk Data Location Wise Drill down

			@GetMapping(value = "rest-getHighRiskDataDrilldown")
			public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskDataDrilldown(
					@RequestParam("state") String state, @RequestParam("value") String value) {
				logger.info("Method : getHighRiskDataDrilldown starts");

				logger.info("Method :getHighRiskDataDrilldown ends");
				return cmDashboardDao.getHighRiskDataDrilldown(state, value);
			}

			/*
			 * High Risk Data Location Wise Ag grid
			 */

			@GetMapping(value = "rest-getHighRiskAggrid")
			public JsonResponse<List<RestCmDashboardModel>> getHighRiskAggrid(@RequestParam String state,
					@RequestParam String value1, @RequestParam String value2) {
				logger.info("Method : getHighRiskAggrid starts");

				logger.info("Method :getHighRiskAggrid ends");
				return cmDashboardDao.getHighRiskAggrid(state, value1, value2);
			}
			
			// Test Wise Health Check-Up Drill down

					@GetMapping(value = "rest-getTestWiseHealthChkupDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTestWiseHealthChkupDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTestWiseHealthChkupDrilldown starts");

						logger.info("Method :getTestWiseHealthChkupDrilldown ends");
						return cmDashboardDao.getTestWiseHealthChkupDrilldown(state, value);
					}

					/*
					 * Test Wise Health Check-Up Ag grid
					 */

					@GetMapping(value = "rest-getTestWiseHealthChkupAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTestWiseHealthChkupAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTestWiseHealthChkupAggrid starts");

						logger.info("Method :getTestWiseHealthChkupAggrid ends");
						return cmDashboardDao.getTestWiseHealthChkupAggrid(state, value1, value2);
					}
					
					// Top Trending Disease Drill down

					@GetMapping(value = "rest-getTopTrendingDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTopTrendingDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTopTrendingDiseaseDrilldown starts");

						logger.info("Method :getTopTrendingDiseaseDrilldown ends");
						return cmDashboardDao.getTopTrendingDiseaseDrilldown(state, value);
					}

					/*
					 * Top Trending Disease Ag grid
					 */

					@GetMapping(value = "rest-getTopTrendingAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTopTrendingAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTopTrendingAggrid starts");

						logger.info("Method :getTopTrendingAggrid ends");
						return cmDashboardDao.getTopTrendingAggrid(state, value1, value2);
					}
					
					// Total BP Drill down

					@GetMapping(value = "rest-getTotalBpDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBpDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalBpDrilldown starts");

						logger.info("Method :getTotalBpDrilldown ends");
						return cmDashboardDao.getTotalBpDrilldown(state, value);
					}

					/*
					 * Total BP Ag grid
					 */

					@GetMapping(value = "rest-getTotalBpAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalBpAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalBpAggrid starts");

						logger.info("Method :getTotalBpAggrid ends");
						return cmDashboardDao.getTotalBpAggrid(state, value1, value2);
					}
					
					// Total BMI Drill down

					@GetMapping(value = "rest-getTotalBmiDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmiDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalBmiDrilldown starts");

						logger.info("Method :getTotalBmiDrilldown ends");
						return cmDashboardDao.getTotalBmiDrilldown(state, value);
					}

					/*
					 * Total BMI Ag grid
					 */

					@GetMapping(value = "rest-getTotalBmiAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalBmiAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalBmiAggrid starts");

						logger.info("Method :getTotalBmiAggrid ends");
						return cmDashboardDao.getTotalBmiAggrid(state, value1, value2);
					}
					

					// Total Cardiovascular Drill down

					@GetMapping(value = "rest-getTotalCardioVascularDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalCardioVascularDrilldown starts");

						logger.info("Method :getTotalCardioVascularDrilldown ends");
						return cmDashboardDao.getTotalCardioVascularDrilldown(state, value);
					}

					/*
					 * Total Cardiovascular Ag grid
					 */

					@GetMapping(value = "rest-getTotalCardioVascularAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalCardioVascularAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalCardioVascularAggrid starts");

						logger.info("Method :getTotalCardioVascularAggrid ends");
						return cmDashboardDao.getTotalCardioVascularAggrid(state, value1, value2);
					}
					
					// Total Coronary Heart Disease Drill down

					@GetMapping(value = "rest-getTotalCoronaryDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCoronaryDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");

						logger.info("Method :getTotalCoronaryDiseaseDrilldown ends");
						return cmDashboardDao.getTotalCoronaryDiseaseDrilldown(state, value);
					}

					/*
					 * Coronary Heart Disease Ag grid
					 */

					@GetMapping(value = "rest-getTotalCoronaryDiseaseAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalCoronaryDiseaseAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalCoronaryDiseaseAggrid starts");

						logger.info("Method :getTotalCoronaryDiseaseAggrid ends");
						return cmDashboardDao.getTotalCoronaryDiseaseAggrid(state, value1, value2);
					}
					
					// Total Heart Disease Drill down

					@GetMapping(value = "rest-getTotalHeartDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalHeartDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalHeartDiseaseDrilldown starts");

						logger.info("Method :getTotalHeartDiseaseDrilldown ends");
						return cmDashboardDao.getTotalHeartDiseaseDrilldown(state, value);
					}

					/*
					 *  Heart Disease Ag grid
					 */

					@GetMapping(value = "rest-getTotalHeartDiseaseAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalHeartDiseaseAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalHeartDiseaseAggrid starts");

						logger.info("Method :getTotalHeartDiseaseAggrid ends");
						return cmDashboardDao.getTotalHeartDiseaseAggrid(state, value1, value2);
					}
					
					// Total Kidney Disease Drill down

					@GetMapping(value = "rest-getTotalKidneyDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidneyDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalKidneyDiseaseDrilldown starts");

						logger.info("Method :getTotalKidneyDiseaseDrilldown ends");
						return cmDashboardDao.getTotalKidneyDiseaseDrilldown(state, value);
					}

					/*
					 *  Kidney Disease Ag grid
					 */

					@GetMapping(value = "rest-getTotalHKidneyDiseaseAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalHKidneyDiseaseAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalHKidneyDiseaseAggrid starts");

						logger.info("Method :getTotalHKidneyDiseaseAggrid ends");
						return cmDashboardDao.getTotalHKidneyDiseaseAggrid(state, value1, value2);
					}
					
					// Total Liver Disease Drill down

					@GetMapping(value = "rest-getTotalLiverDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalLiverDiseaseDrilldown starts");

						logger.info("Method :getTotalLiverDiseaseDrilldown ends");
						return cmDashboardDao.getTotalLiverDiseaseDrilldown(state, value);
					}

					/*
					 *  Liver Disease Ag grid
					 */

					@GetMapping(value = "rest-getTotalLiverDiseaseAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalLiverDiseaseAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalLiverDiseaseAggrid starts");

						logger.info("Method :getTotalLiverDiseaseAggrid ends");
						return cmDashboardDao.getTotalLiverDiseaseAggrid(state, value1, value2);
					}
					
					// Total Thyroid Disease Drill down

					@GetMapping(value = "rest-getTotalThyroidDiseaseDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroidDiseaseDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getTotalThyroidDiseaseDrilldown starts");

						logger.info("Method :getTotalThyroidDiseaseDrilldown ends");
						return cmDashboardDao.getTotalThyroidDiseaseDrilldown(state, value);
					}

					/*
					 *  Thyroid Disease Ag grid
					 */

					@GetMapping(value = "rest-getTotalThyroidDiseaseAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getTotalThyroidDiseaseAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getTotalThyroidDiseaseAggrid starts");

						logger.info("Method :getTotalThyroidDiseaseAggrid ends");
						return cmDashboardDao.getTotalThyroidDiseaseAggrid(state, value1, value2);
					}
					
					
					// Gender Wise No Of Patient Drill down

					@GetMapping(value = "rest-getGenderPatientDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getGenderPatientDrilldown starts");

						logger.info("Method :getGenderPatientDrilldown ends");
						return cmDashboardDao.getGenderPatientDrilldown(state, value);
					}

					/*
					 *  Gender Wise No Of Patient Ag grid
					 */

					@GetMapping(value = "rest-getGenderPatientAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getGenderPatientAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getGenderPatientAggrid starts");

						logger.info("Method :getGenderPatientAggrid ends");
						return cmDashboardDao.getGenderPatientAggrid(state, value1, value2);
					}
					
					
					// Disease Male/Female Drill down

					
					@GetMapping(value = "rest-getDiseaseMaleFemaleDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDiseaseMaleFemaleDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value,@RequestParam("gender1") String gender1) {
						logger.info("Method : getDiseaseMaleFemaleDrilldown starts");

						logger.info("Method :getDiseaseMaleFemaleDrilldown ends");
						return cmDashboardDao.getDiseaseMaleFemaleDrilldown(state, value,gender1);
					}

					/*
					 *  Disease Male/Female Ag grid
					 */

					@GetMapping(value = "rest-getDiseaseMaleFemaleAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getDiseaseMaleFemaleAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getDiseaseMaleFemaleAggrid starts");

						logger.info("Method :getDiseaseMaleFemaleAggrid ends");
						return cmDashboardDao.getDiseaseMaleFemaleAggrid(state, value1, value2);
					}
					
					// Disease Sugar Drill down

					@GetMapping(value = "rest-getSugarDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getSugarDrilldown starts");

						logger.info("Method :getSugarDrilldown ends");
						return cmDashboardDao.getSugarDrilldown(state, value);
					}

					/*
					 *  Disease Sugar Ag grid
					 */

					@GetMapping(value = "rest-getSugarAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getSugarAggrid starts");

						logger.info("Method :getSugarAggrid ends");
						return cmDashboardDao.getSugarAggrid(state, value1, value2);
					}
					

					// Disease Myeloma Drill down

					@GetMapping(value = "rest-getMyelomaDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMyelomaDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getMyelomaDrilldown starts");

						logger.info("Method :getMyelomaDrilldown ends");
						return cmDashboardDao.getMyelomaDrilldown(state, value);
					}

					/*
					 *  Disease Myeloma Ag grid
					 */

					@GetMapping(value = "rest-getMyelomaAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getMyelomaAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getMyelomaAggrid starts");

						logger.info("Method :getMyelomaAggrid ends");
						return cmDashboardDao.getMyelomaAggrid(state, value1, value2);
					}
					
					// Total getTotalMalnutrition

					@GetMapping(value = "rest-getTotalMalnutrition")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMalnutrition(
							@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
						logger.info("Method : getTotalMalnutrition starts");

						logger.info("Method :getTotalMalnutrition ends");
						return cmDashboardDao.getTotalMalnutrition(state, date, type);
					}

					// Total getTotalDehydration
					@GetMapping(value = "rest-getTotalDehydration")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalDehydration(
							@RequestParam("state") String state, @RequestParam("date") String date, @RequestParam("type") String type) {
						logger.info("Method : getTotalDehydration starts");

						logger.info("Method :getTotalDehydration ends");
						return cmDashboardDao.getTotalDehydration(state, date, type);
					}
					
					// Disease getMalnutrition Drill down

					@GetMapping(value = "rest-getMalnutritionDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMalnutritionDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getMalnutritionDrilldown starts");

						logger.info("Method :getMalnutritionDrilldown ends");
						return cmDashboardDao.getMalnutritionDrilldown(state, value);
					}

					/*
					 *  Disease getMalnutrition Ag grid
					 */

					@GetMapping(value = "rest-getMalnutritionAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getMalnutritionAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getMalnutritionAggrid starts");

						logger.info("Method :getMalnutritionAggrid ends");
						return cmDashboardDao.getMalnutritionAggrid(state, value1, value2);
					}
					
					// Disease Dehydration Drill down

					@GetMapping(value = "rest-getDehydrationDrilldown")
					public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDehydrationDrilldown(
							@RequestParam("state") String state, @RequestParam("value") String value) {
						logger.info("Method : getDehydrationDrilldown starts");

						logger.info("Method :getDehydrationDrilldown ends");
						return cmDashboardDao.getDehydrationDrilldown(state, value);
					}

					/*
					 *  Disease Sugar Ag grid
					 */

					@GetMapping(value = "rest-getDehydrationAggrid")
					public JsonResponse<List<RestCmDashboardModel>> getDehydrationAggrid(@RequestParam String state,
							@RequestParam String value1, @RequestParam String value2) {
						logger.info("Method : getDehydrationAggrid starts");

						logger.info("Method :getDehydrationAggrid ends");
						return cmDashboardDao.getDehydrationAggrid(state, value1, value2);
					}
}
