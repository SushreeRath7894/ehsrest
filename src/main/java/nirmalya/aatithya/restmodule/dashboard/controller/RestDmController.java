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

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.dao.RestCmDao;
import nirmalya.aatithya.restmodule.dashboard.dao.RestDmDao;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.model.DmDashboardRestModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;
import nirmalya.aatithya.restmodule.user.model.RestDmDashboardCountBoxModel;
import nirmalya.aatithya.restmodule.user.model.RestDmHighRiskModel;

@RestController
@RequestMapping("user/")
public class RestDmController {
	Logger logger = LoggerFactory.getLogger(RestDmController.class);

	@Autowired

	RestDmDao dmDashboardDao;

	@GetMapping(value = "genderWise-patientnodm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> cmDashboardGenderWisePatientno(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : viewdmDashboardDailyRegistration starts");

		logger.info("Method :viewdmDashboardDailyRegistration ends");
		return dmDashboardDao.dmDashboardGenderWisePatientno(district, fromDate, toDate);
	}

	@GetMapping(value = "rest-getgenderwisePatientNoAfter")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getgenderwisePatientNoAfter(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String currentDate) {
		logger.info("Method : getgenderwisePatientNoAfter starts");

		logger.info("Method :getgenderwisePatientNoAfter ends");
		return dmDashboardDao.getgenderwisePatientNoAfter(district, fromDate, currentDate);
	}
	@GetMapping(value = "areWise-patientnodm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> cmDashboardAreaWisePatientno(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : cmDashboardAreaWisePatientno starts");

		logger.info("Method :cmDashboardAreaWisePatientno ends");
		return dmDashboardDao.dmDashboardAreaWisePatientno(district, fromDate, toDate);
	}

	@GetMapping(value = "ageWise-patientnodm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> cmDashboardAgeWisePatientno(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :cmDashboardAgeWisePatientno ends");
		return dmDashboardDao.dmDashboardAgeWisePatientno(district, fromDate, toDate);
	}

	@GetMapping(value = "diseaseWise-patientnodm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> cmDashboardDiseaseMaleFemaleWisePatientno(
			@RequestParam("district") String district,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : cmDashboardAgeWisePatientno starts");

		logger.info("Method :cmDashboardAgeWisePatientno ends");
		return dmDashboardDao.dmDashboardDiseaseMaleFemaleWisePatientno(district, fromDate, toDate);
	}

	@GetMapping(value = "riskWise-patientno")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> cmDashboardRiskWisePatientno(
			@RequestParam String district, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardRiskWisePatientno starts");

		logger.info("Method :cmDashboardRiskWisePatientno ends");
		return dmDashboardDao.dmDashboardRiskWisePatientno(district, date, type);
	}

	@GetMapping(value = "phcWise-patientno")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> cmDashboardPhcWisePatientno(
			@RequestParam String district, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardPhcWisePatientno starts");

		logger.info("Method :cmDashboardRiskWisePatientno ends");
		return dmDashboardDao.dmDashboardPhcWisePatientno(district, date, type);
	}

	/*
	 * @GetMapping(value = "dieaseWise-patientno") public
	 * ResponseEntity<JsonResponse<CMDashboardGraphicalModel>>
	 * cmDashboardDieaseWisePatientno(@RequestParam String districtId,@RequestParam
	 * String date,@RequestParam String type) {
	 * logger.info("Method : cmDashboardDieaseWisePatientno starts");
	 * 
	 * logger.info("Method :cmDashboardDieaseWisePatientno ends"); return
	 * dmDashboardDao.cmDashboardDieaseWisePatientno(districtId,date,type); }
	 */
	@GetMapping(value = "percentageDieaseWise-patientno")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> cmDashboardpercentageDieaseWisePatientno(
			@RequestParam String district, @RequestParam String date, @RequestParam String type) {
		logger.info("Method : cmDashboardpercentageDieaseWisePatientno starts");

		logger.info("Method :cmDashboardpercentageDieaseWisePatientno ends");
		return dmDashboardDao.dmDashboardpercentageDieaseWisePatientno(district, date, type);
	}

	// Total Health Checkup Status

	@GetMapping(value = "rest-totalHealthCheckupdm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> totalHealthCheckup(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : totalHealthCheckup starts");

		logger.info("Method :totalHealthCheckup ends");
		return dmDashboardDao.totalHealthCheckup(district, fromDate, toDate);
	}

	// High Risk Data Location Wise

	/*
	 * @GetMapping(value = "rest-getHighRiskLocationWisedm") public
	 * ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>>
	 * getHighRiskLocationWise(
	 * 
	 * @RequestParam("district") String district, @RequestParam String fromDate,
	 * 
	 * @RequestParam String toDate) {
	 * logger.info("Method : getHighRiskLocationWise starts");
	 * 
	 * logger.info("Method :totalHealthCheckup ends"); return
	 * dmDashboardDao.getHighRiskLocationWise(district, fromDate, toDate); }
	 */
	@GetMapping(value = "rest-getHighRiskLocationWise-dms")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHighRiskLocationWise(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHighRiskLocationWise starts");

		logger.info("Method :getHighRiskLocationWise ends");
		return dmDashboardDao.getHighRiskLocationWise(district, fromDate, toDate);
	}

	// Rest Disese wise total patient no
	@GetMapping(value = "dieaseWise-patientnodm")
	public JsonResponse<List<DMDashboardGraphicalModel>> cmDashboardDieaseWisePatientno(@RequestParam String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : cmDashboardDieaseWisePatientno starts");

		logger.info("Method :cmDashboardDieaseWisePatientno ends");
		return dmDashboardDao.dmDashboardDieaseWisePatientnoDao(district, fromDate, toDate);
	}

	// Treanding Disease

	@GetMapping(value = "treanding-diseasedm")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> cmDashboardTreandingDisease(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : cmDashboardTreandingDisease starts");

		logger.info("Method :cmDashboardTreandingDisease ends");
		return dmDashboardDao.dmDashboardTreandingDisease(district, fromDate, toDate);
	}
	@GetMapping(value = "rest-getCountTotalRegYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTotalRegYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getCountTotalRegYear starts");

		logger.info("Method :getCountTotalRegYear ends");
		return dmDashboardDao.getCountTotalRegYear(district, currentdatedate);
	}
	
	@GetMapping(value = "rest-getCountTestcurrentdatedate")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTestcurrentdatedate(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getCountTestcurrentdatedate starts");

		logger.info("Method :getCountTestcurrentdatedate ends");
		return dmDashboardDao.getCountTestcurrentdatedate(district, currentdatedate);
	}
	@GetMapping(value = "rest-getnormalYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getnormalYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getnormalYear starts");

		logger.info("Method :getnormalYear ends");
		return dmDashboardDao.getnormalYear(district, currentdatedate);
	}
	@GetMapping(value = "rest-getBothScreeningYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getBothScreeningYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getBothScreeningYear starts");

		logger.info("Method :getBothScreeningYear ends");
		return dmDashboardDao.getBothScreeningYear(district, currentdatedate);
	}
	@GetMapping(value = "rest-getHighRiskYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getHighRiskYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getHighRiskYear starts");

		logger.info("Method :getHighRiskYear ends");
		return dmDashboardDao.getHighRiskYear(district, currentdatedate);
	}
	@GetMapping(value = "rest-getTodayRegYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getTodayRegYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getTodayRegYear starts");

		logger.info("Method :getTodayRegYear ends");
		return dmDashboardDao.getTodayRegYear(district, currentdatedate);
	}
	@GetMapping(value = "rest-getCountScreeningYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountScreeningYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getCountScreeningYear starts");

		logger.info("Method :getCountScreeningYear ends");
		return dmDashboardDao.getCountScreeningYear(district, currentdatedate);
	}
	@GetMapping(value = "rest-getCountChkupYear")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountChkupYear(
			@RequestParam("district") String district, @RequestParam String currentdatedate ) {
		logger.info("Method : getCountChkupYear starts");

		logger.info("Method :getCountChkupYear ends");
		return dmDashboardDao.getCountChkupYear(district, currentdatedate);
	}


	// count test details
	@GetMapping(value = "rest-count-TestDetailsdm")
	public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> countTestDetails(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : countTestDetails starts");

		logger.info("Method :countTestDetails ends");
		return dmDashboardDao.countTestDetailsDao(district, fromDate,currentdatedate);
	}
	@GetMapping(value = "rest-getCounttested")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounttested(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCounttested starts");

		logger.info("Method :getCounttested ends");
		return dmDashboardDao.getCounttested(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCountnormal")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountnormal(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCountnormal starts");

		logger.info("Method :getCountnormal ends");
		return dmDashboardDao.getCountnormal(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCountbothscreeningchckup")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountbothscreeningchckup(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCountbothscreeningchckup starts");

		logger.info("Method :getCountbothscreeningchckup ends");
		return dmDashboardDao.getCountbothscreeningchckup(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCounthighrisk")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounthighrisk(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCounthighrisk starts");

		logger.info("Method :getCounthighrisk ends");
		return dmDashboardDao.getCounthighrisk(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCounttodayregd")
	public ResponseEntity<JsonResponse<DropDownModel>> getCounttodayregd(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCounttodayregd starts");

		logger.info("Method :getCounttodayregd ends");
		return dmDashboardDao.getCounttodayregd(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCountscreening")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountscreening(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCountscreening starts");

		logger.info("Method :getCountscreening ends");
		return dmDashboardDao.getCountscreening(district, fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-getCountchkup")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountchkup(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String currentdatedate) {
		logger.info("Method : getCountchkup starts");

		logger.info("Method :getCountchkup ends");
		return dmDashboardDao.getCountchkup(district, fromDate,currentdatedate);
	}
	@GetMapping(value = "rest-countTestDisease-dist")
	public JsonResponse<List<DropDownModel>> countTestDisease(@RequestParam String district) {
		logger.info("Method : countTestDisease starts");
		logger.info("Method : countTestDisease ends");
		return dmDashboardDao.countTestDisease(district);
	}

	/**
	 * Rest Controller - Get district List For Drop Down
	 *
	 */
	@GetMapping(value = "areWise-getDiseaseBodyAnalyser-dist")
	public JsonResponse<List<DMDashboardGraphicalModel>> getDiseaseBodyAnalyser(
			@RequestParam("district") String district, @RequestParam("diease") String diease) {
		logger.info("Method : getDiseaseBodyAnalyser starts");

		logger.info("Method : getDiseaseBodyAnalyser ends");
		return dmDashboardDao.getDiseaseBodyAnalyser(district, diease);
	}

	// Total getTotalCardioVascularDisease

	@GetMapping(value = "rest-getTotalCardio")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCardio(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalCardio starts");

		logger.info("Method :getTotalCardio ends");
		return dmDashboardDao.getTotalCardio(district, fromDate, toDate);
	}

	// Total getTotalCardioVascularDisease

	@GetMapping(value = "rest-getTotalCoronary")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCoronary(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalCoronary starts");

		logger.info("Method :getTotalCoronary ends");
		return dmDashboardDao.getTotalCoronary(district, fromDate, toDate);
	}

	// Total getTotalDisease

	@GetMapping(value = "rest-getHeartDiseaseTotal")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHeartDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHeartDiseaseTotal starts");

		logger.info("Method :getHeartDiseaseTotal ends");
		return dmDashboardDao.getHeartDiseaseTotal(district, fromDate, toDate);
	}

	// Total get Kidney Disease

	@GetMapping(value = "rest-getKidneyDiseaseTotals")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getKidneyDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getKidneyDiseaseTotal starts");

		logger.info("Method :getKidneyDiseaseTotal ends");
		return dmDashboardDao.getKidneyDiseaseTotal(district, fromDate, toDate);
	}

	// Total get Kidney Disease

	@GetMapping(value = "rest-getLiverDiseaseTotal")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getLiverDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getLiverDiseaseTotal starts");

		logger.info("Method :getLiverDiseaseTotal ends");
		return dmDashboardDao.getLiverDiseaseTotal(district, fromDate, toDate);
	}

	// Total get Kidney Disease

	@GetMapping(value = "rest-getThyroidDiseaseTotal")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getThyroidDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getThyroidDiseaseTotal starts");

		logger.info("Method :getThyroidDiseaseTotal ends");
		return dmDashboardDao.getThyroidDiseaseTotal(district, fromDate, toDate);
	}

	// Total get Bp Disease

	@GetMapping(value = "rest-getBpDiseaseTotal")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getBpDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		
		logger.info("Method : getBpDiseaseTotal starts");

		logger.info("Method :getBpDiseaseTotal ends");
		return dmDashboardDao.getBpDiseaseTotal(district, fromDate, toDate);
	}

	// Total get Bmi Disease

	@GetMapping(value = "rest-getBmiDiseaseTotals")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getBmiDiseaseTotal(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getBmiDiseaseTotal starts");

		logger.info("Method :getBmiDiseaseTotal ends");
		return dmDashboardDao.getBmiDiseaseTotal(district, fromDate, toDate);
	}


	// Total getTotalSugar

	@GetMapping(value = "rest-getTotalSugar-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalSugar(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalSugar starts");

		logger.info("Method :getTotalSugar ends");
		return dmDashboardDao.getTotalSugar(district, fromDate, toDate);
	}

	// Total getTotalMyeloma
	@GetMapping(value = "rest-getTotalMyeloma-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMyeloma(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalMyeloma starts");

		logger.info("Method :getTotalMyeloma ends");
		return dmDashboardDao.getTotalMyeloma(district, fromDate, toDate);
	}

	// Area Wise Total Health Checkup Drill down

	@GetMapping(value = "rest-getAreaHlthChkDrkdwn-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAreaHlthChkDrkdwn(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getAreaHlthChkDrkdwn starts");

		logger.info("Method :getAreaHlthChkDrkdwn ends");
		return dmDashboardDao.getAreaHlthChkDrkdwn(district, value, fromDate, toDate);
	}

	/*
	 * Area Wise Total Health Checkup Ag grid
	 */

	@GetMapping(value = "rest-arawiseHealthChkupagGrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> arawiseHealthChkupagGrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : arawiseHealthChkupagGrid starts");
		logger.info("value1"+value1);
		logger.info("value2"+value2);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :arawiseHealthChkupagGrid ends");
		return dmDashboardDao.arawiseHealthChkupagGrid(district, value1, value2,fromDate, toDate);
	}

	
	  // Total Health Checkup Status Drill down
	  
		@GetMapping(value = "rest-getHlthChkStatusDrkdwn-dm")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHlthChkStatusDrkdwn(

				@RequestParam("district") String district, @RequestParam("value") String value,
				@RequestParam("gender1") String gender1) {
			logger.info("Method : getHlthChkStatusDrkdwn starts");

			logger.info("Method :getHlthChkStatusDrkdwn ends");
			return dmDashboardDao.getHlthChkStatusDrkdwn(district, value, gender1);
		}

		//Total Health Checkup Status Ag grid

		@GetMapping(value="rest-getHlthChkStatusDiseasewisedrilldwn-dm")

		public JsonResponse<List<CMDashboardGraphicalModel>> getHlthChkStatusDiseasewisedrilldwn(
				@RequestParam String district,

				@RequestParam String value1, @RequestParam String value2) {
			logger.info("Method : getHlthChkStatusDiseasewisedrilldwn starts");

			logger.info("Method :getHlthChkStatusDiseasewisedrilldwn ends");
			return dmDashboardDao.getHlthChkStatusDiseasewisedrilldwn(district, value1, value2);
		}
	 
	/*
	 * Total Health Checkup Status Ag grid
	 */

	
	@GetMapping(value = "rest-healthChkupStatusagGrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> healthChkupStatusagGrid(@RequestParam String district,

			@RequestParam String value1, @RequestParam String value2) {
		logger.info("Method : healthChkupStatusagGrid starts");

		logger.info("Method :healthChkupStatusagGrid ends");
		return dmDashboardDao.healthChkupStatusagGrid(district, value1, value2);
	}
	 

	// Age Wise Total Health Check-Up Drill down

	@GetMapping(value = "rest-getAgeWiseTotalHealthDrkdwn-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgeWiseTotalHealthDrkdwn(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getAgeWiseTotalHealthDrkdwn starts");

		logger.info("Method :getAgeWiseTotalHealthDrkdwn ends");
		return dmDashboardDao.getAgeWiseTotalHealthDrkdwn(district, value, fromDate, toDate);
	}

	/*
	 * Age Wise Total Health Check-Up Ag grid
	 */

	@GetMapping(value = "rest-getAgeWiseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getAgeWiseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getAgeWiseAggrid starts");

		logger.info("Method :getAgeWiseAggrid ends");
		return dmDashboardDao.getAgeWiseAggrid(district, value1, value2, fromDate, toDate);
	}

	/*
	 * Total Health Check-Up Ag grid
	 */

	@GetMapping(value = "rest-agewiseHealthchkupAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> agewiseHealthchkupAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2) {
		logger.info("Method : agewiseHealthchkupAggrid starts");

		logger.info("Method :agewiseHealthchkupAggrid ends");
		return dmDashboardDao.agewiseHealthchkupAggrid(district, value1, value2);
	}
	// High Risk Data Location Wise Drill down

	@GetMapping(value = "rest-getHighRiskDataDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHighRiskDataDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getHighRiskDataDrilldown starts");
		logger.info("value"+value);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :getHighRiskDataDrilldown ends");
		return dmDashboardDao.getHighRiskDataDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * High Risk Data Location Wise Ag grid
	 */

	@GetMapping(value = "rest-getHighRiskAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getHighRiskAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getHighRiskAggrid starts");

		logger.info("Method :getHighRiskAggrid ends");
		return dmDashboardDao.getHighRiskAggrid(district, value1, value2, fromDate, toDate);
	}

	// Test Wise Health Check-Up Drill down

	@GetMapping(value = "rest-getTestWiseHealthChkupDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTestWiseHealthChkupDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTestWiseHealthChkupDrilldown starts");

		logger.info("Method :getTestWiseHealthChkupDrilldown ends");
		return dmDashboardDao.getTestWiseHealthChkupDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Test Wise Health Check-Up Ag grid
	 */

	@GetMapping(value = "rest-getTestWiseHealthChkupAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTestWiseHealthChkupAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTestWiseHealthChkupAggrid starts");

		logger.info("Method :getTestWiseHealthChkupAggrid ends");
		return dmDashboardDao.getTestWiseHealthChkupAggrid(district, value1, value2, fromDate, toDate);
	}

	// Top Trending Disease Drill down

	@GetMapping(value = "rest-getTopTrendingDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTopTrendingDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTopTrendingDiseaseDrilldown starts");

		logger.info("Method :getTopTrendingDiseaseDrilldown ends");
		return dmDashboardDao.getTopTrendingDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Top Trending Disease Ag grid
	 */

	@GetMapping(value = "rest-getTopTrendingAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTopTrendingAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTopTrendingAggrid starts");

		logger.info("Method :getTopTrendingAggrid ends");
		return dmDashboardDao.getTopTrendingAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total BP Drill down

	@GetMapping(value = "rest-getTotalBpDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBpDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalBpDrilldown starts");

		logger.info("Method :getTotalBpDrilldown ends");
		return dmDashboardDao.getTotalBpDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total BP Ag grid
	 */

	@GetMapping(value = "rest-getTotalBpAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBpAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalBpAggrid starts");

		logger.info("Method :getTotalBpAggrid ends");
		return dmDashboardDao.getTotalBpAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total BMI Drill down

	@GetMapping(value = "rest-getTotalBmiDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBmiDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalBmiDrilldown starts");

		logger.info("Method :getTotalBmiDrilldown ends");
		return dmDashboardDao.getTotalBmiDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total BMI Ag grid
	 */

	@GetMapping(value = "rest-getTotalBmiAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBmiAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalBmiAggrid starts");

		logger.info("Method :getTotalBmiAggrid ends");
		return dmDashboardDao.getTotalBmiAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Cardiovascular Drill down

	@GetMapping(value = "rest-getTotalCardioVascularDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCardioVascularDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalCardioVascularDrilldown starts");

		logger.info("Method :getTotalCardioVascularDrilldown ends");
		return dmDashboardDao.getTotalCardioVascularDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Cardiovascular Ag grid
	 */

	@GetMapping(value = "rest-getTotalCardioVascularAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalCardioVascularAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalCardioVascularAggrid starts");

		logger.info("Method :getTotalCardioVascularAggrid ends");
		return dmDashboardDao.getTotalCardioVascularAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Coronary Heart Disease Drill down

	@GetMapping(value = "rest-getTotalCoronaryDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCoronaryDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalCoronaryDiseaseDrilldown starts");

		logger.info("Method :getTotalCoronaryDiseaseDrilldown ends");
		return dmDashboardDao.getTotalCoronaryDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Coronary Heart Disease Ag grid
	 */

	@GetMapping(value = "rest-getTotalCoronaryDiseaseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalCoronaryDiseaseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalCoronaryDiseaseAggrid starts");

		logger.info("Method :getTotalCoronaryDiseaseAggrid ends");
		return dmDashboardDao.getTotalCoronaryDiseaseAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Heart Disease Drill down

	@GetMapping(value = "rest-getTotalHeartDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalHeartDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalHeartDiseaseDrilldown starts");

		logger.info("Method :getTotalHeartDiseaseDrilldown ends");
		return dmDashboardDao.getTotalHeartDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Heart Disease Ag grid
	 */

	@GetMapping(value = "rest-getTotalHeartDiseaseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalHeartDiseaseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalHeartDiseaseAggrid starts");

		logger.info("Method :getTotalHeartDiseaseAggrid ends");
		return dmDashboardDao.getTotalHeartDiseaseAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Kidney Disease Drill down

	@GetMapping(value = "rest-getTotalKidneyDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalKidneyDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value	, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalKidneyDiseaseDrilldown starts");

		logger.info("Method :getTotalKidneyDiseaseDrilldown ends");
		return dmDashboardDao.getTotalKidneyDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Kidney Disease Ag grid
	 */

	@GetMapping(value = "rest-getTotalHKidneyDiseaseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalHKidneyDiseaseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalHKidneyDiseaseAggrid starts");

		logger.info("Method :getTotalHKidneyDiseaseAggrid ends");
		return dmDashboardDao.getTotalHKidneyDiseaseAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Liver Disease Drill down

	@GetMapping(value = "rest-getTotalLiverDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalLiverDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value	, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalLiverDiseaseDrilldown starts");

		logger.info("Method :getTotalLiverDiseaseDrilldown ends");
		return dmDashboardDao.getTotalLiverDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Liver Disease Ag grid
	 */

	@GetMapping(value = "rest-getTotalLiverDiseaseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalLiverDiseaseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalLiverDiseaseAggrid starts");

		logger.info("Method :getTotalLiverDiseaseAggrid ends");
		return dmDashboardDao.getTotalLiverDiseaseAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Thyroid Disease Drill down

	@GetMapping(value = "rest-getTotalThyroidDiseaseDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalThyroidDiseaseDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalThyroidDiseaseDrilldown starts");

		logger.info("Method :getTotalThyroidDiseaseDrilldown ends");
		return dmDashboardDao.getTotalThyroidDiseaseDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Thyroid Disease Ag grid
	 */

	@GetMapping(value = "rest-getTotalThyroidDiseaseAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalThyroidDiseaseAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalThyroidDiseaseAggrid starts");

		logger.info("Method :getTotalThyroidDiseaseAggrid ends");
		return dmDashboardDao.getTotalThyroidDiseaseAggrid(district, value1, value2, fromDate, toDate);
	}

	// Gender Wise No Of Patient Drill down

	@GetMapping(value = "rest-getGenderPatientDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam("value1") String value1) {
		logger.info("Method : getGenderPatientDrilldown starts");

		logger.info("Method :getGenderPatientDrilldown ends");
		return dmDashboardDao.getGenderPatientDrilldown(district, value,value1);
	}
	
	/*
	 * Gender Wise No Of Patient Ag grid
	 */
	@GetMapping(value = "rest-getGenderPatientAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getGenderPatientAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2) {
		logger.info("Method : getGenderPatientAggrid starts");

		logger.info("Method :getGenderPatientAggrid ends");
		return dmDashboardDao.getGenderPatientAggrid(district, value1, value2);
	}

	// Disease Male/Female Drill down

	@GetMapping(value = "rest-getDiseaseMaleFemaleDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDiseaseMaleFemaleDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,
			@RequestParam("gender1") String gender1, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getDiseaseMaleFemaleDrilldown starts");

		logger.info("Method :getDiseaseMaleFemaleDrilldown ends");
		return dmDashboardDao.getDiseaseMaleFemaleDrilldown(district, value, gender1, fromDate, toDate);
	}

	/*
	 * Disease Male/Female Ag grid
	 */

	@GetMapping(value = "rest-getDiseaseMaleFemaleAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getDiseaseMaleFemaleAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getDiseaseMaleFemaleAggrid starts");

		logger.info("Method :getDiseaseMaleFemaleAggrid ends");
		return dmDashboardDao.getDiseaseMaleFemaleAggrid(district, value1, value2, fromDate, toDate);
	}

	// Disease Sugar Drill down

	@GetMapping(value = "rest-getSugarDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSugarDrilldown starts");

		logger.info("Method :getSugarDrilldown ends");
		return dmDashboardDao.getSugarDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Disease Sugar Ag grid
	 */

	@GetMapping(value = "rest-getSugarAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSugarAggrid starts");

		logger.info("Method :getSugarAggrid ends");
		return dmDashboardDao.getSugarAggrid(district, value1, value2, fromDate, toDate);
	}

	// Disease Myeloma Drill down

	@GetMapping(value = "rest-getMyelomaDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMyelomaDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMyelomaDrilldown starts");

		logger.info("Method :getMyelomaDrilldown ends");
		return dmDashboardDao.getMyelomaDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Disease Myeloma Ag grid
	 */

	@GetMapping(value = "rest-getMyelomaAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMyelomaAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMyelomaAggrid starts");

		logger.info("Method :getMyelomaAggrid ends");
		return dmDashboardDao.getMyelomaAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total getTotalMalnutrition

	@GetMapping(value = "rest-getTotalMalnutrition-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalMalnutrition(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalMalnutrition starts");

		logger.info("Method :getTotalMalnutrition ends");
		return dmDashboardDao.getTotalMalnutrition(district, fromDate, toDate);
	}

	// Total getTotalDehydration
	@GetMapping(value = "rest-getTotalDehydration-dms")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalDehydration(
			@RequestParam("district") String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalDehydration starts");

		logger.info("Method :getTotalDehydration ends");
		return dmDashboardDao.getTotalDehydration(district, fromDate, toDate);
	}

	// Disease getMalnutrition Drill down

	@GetMapping(value = "rest-getMalnutritionDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMalnutritionDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMalnutritionDrilldown starts");

		logger.info("Method :getMalnutritionDrilldown ends");
		return dmDashboardDao.getMalnutritionDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Disease getMalnutrition Ag grid
	 */

	@GetMapping(value = "rest-getMalnutritionAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMalnutritionAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMalnutritionAggrid starts");

		logger.info("Method :getMalnutritionAggrid ends");
		return dmDashboardDao.getMalnutritionAggrid(district, value1, value2, fromDate, toDate);
	}

	// Disease Dehydration Drill down

	@GetMapping(value = "rest-getDehydrationDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDehydrationDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value	, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getDehydrationDrilldown starts");

		logger.info("Method :getDehydrationDrilldown ends");
		return dmDashboardDao.getDehydrationDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Disease Sugar Ag grid
	 */

	@GetMapping(value = "rest-getDehydrationAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getDehydrationAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getDehydrationAggrid starts");

		logger.info("Method :getDehydrationAggrid ends");
		return dmDashboardDao.getDehydrationAggrid(district, value1, value2	, fromDate, toDate);
	}
	/*
	 * for patient details
	 */

	@GetMapping(value = "rest-dmDashboardViewRegds")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> dmDashboardViewRegd(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : dmDashboardViewRegd starts"+afterDate+beforeDate);

		logger.info("Method :dmDashboardViewRegd ends");
		return dmDashboardDao.dmDashboardViewRegd(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	
	@GetMapping(value = "rest-viewdmDashboardTotalRegdTested")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTotalRegdTested(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardTotalRegdTested starts"+typeId);
		logger.info("fromDate"+fromDate);
		logger.info("currentdatedate"+currentdatedate);
		logger.info("beforeDate"+beforeDate);
		logger.info("afterDate"+afterDate);
		logger.info("Method :viewdmDashboardTotalRegdTested ends");
		return dmDashboardDao.viewdmDashboardTotalRegdTested(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	@GetMapping(value = "rest-dmDashboardViewRegds-year")
	public JsonResponse<List<RestCmDashboardModel>> dmDashboardViewRegdyear(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String currentdatedate) {
		logger.info("Method : dmDashboardViewRegdyear starts"+typeId);

		logger.info("Method :dmDashboardViewRegdyear ends");
		return dmDashboardDao.dmDashboardViewRegdyears(district,typeId,currentdatedate);
	}
	
	/**
	 * Rest Controller - Gender Wise Sidenav
	 *
	 */
	@GetMapping(value = "rest-getDiseaseGenderSidenav")
	public JsonResponse<List<DMDashboardGraphicalModel>> getDiseaseGenderSidenav(
			@RequestParam("district") String district, @RequestParam("diease") String diease,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getDiseaseGenderSidenav starts");

		logger.info("Method : getDiseaseGenderSidenav ends");
		return dmDashboardDao.getDiseaseGenderSidenav(district, diease,fromDate,toDate);
	}

	/**
	 * Rest Controller - Area Wise Sidenav
	 *
	 */
	
	@GetMapping(value = "rest-getAreaWiseSidenav")
	public JsonResponse<List<DMDashboardGraphicalModel>> getAreaWiseSidenav(
			@RequestParam("district") String district, @RequestParam("diease") String diease,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getAreaWiseSidenav starts");

		logger.info("Method : getAreaWiseSidenav ends");
		return dmDashboardDao.getAreaWiseSidenav(district, diease,fromDate,toDate);
	}

	
	/**
	 * Rest Controller - Age Wise Sidenav
	 *
	 */
	@GetMapping(value = "rest-getAgeWiseSidenavs")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getAgeWiseSidenav(
			@RequestParam("district") String district, @RequestParam("diease") String diease,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getAgeWiseSidenav starts");

		logger.info("Method :getAgeWiseSidenav ends");
		return dmDashboardDao.getAgeWiseSidenav(district, diease,fromDate,toDate);
	}

	/**
	 * Rest Controller - High Risk Wise Sidenav
	 *
	 */
	@GetMapping(value = "rest-getHighRiskDataSidenav")
	public JsonResponse<List<DMDashboardGraphicalModel>> getHighRiskDataSidenav(
			@RequestParam("district") String district, @RequestParam("diease") String diease,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHighRiskDataSidenav starts");

		logger.info("Method : getHighRiskDataSidenav ends");
		return dmDashboardDao.getHighRiskDataSidenav(district, diease,fromDate,toDate);
	}
	
	// Gender Wise No Of Patient Drill down

	@GetMapping(value = "rest-getGenderPatientDrilldown-dm-sidenav")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGenderPatientDrilldownsidenav(
			@RequestParam("district") String district, @RequestParam("value") String value) {
		logger.info("Method : getGenderPatientDrilldown starts");

		logger.info("Method :getGenderPatientDrilldown ends");
		return dmDashboardDao.getGenderPatientDrilldownsidenav(district, value);
	}
	
	@GetMapping(value = "rest-getAgeWiseSidenav")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getAgeWiseSidenavs(
			@RequestParam("district") String district, @RequestParam("diease") String diease, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getAgeWiseSidenav starts");
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :getAgeWiseSidenav ends");
		return dmDashboardDao.getAgeWiseSidenavs(district,diease, fromDate, toDate);
	}
	
	@GetMapping(value = "rest-getHighRisks")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getHighRisk(
			@RequestParam("district") String district,  @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHighRisk starts");
		logger.info("district"+district);
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :getHighRisk ends");
		return dmDashboardDao.getHighRisk(district, fromDate, toDate);
	}
	
	@RequestMapping(value = "get-month-list", method = { RequestMethod.GET })
	public List<DropDownModel> getMonthList() {
		logger.info("Method : getMonthList starts");

		logger.info("Method : getMonthList ends");
		return dmDashboardDao.getMonthList();
	}
	@RequestMapping(value = "get-year-list", method = { RequestMethod.GET })
	public List<DropDownModel> getYearList() {
		logger.info("Method : getYearList starts");

		logger.info("Method : getYearList ends");
		return dmDashboardDao.getYearList();
	}
	
	
	@GetMapping(value = "rest-getCountTotalAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTotalAll(
			@RequestParam("district") String district) {
		logger.info("Method : getCountTotalAll starts");

		logger.info("Method :getCountTotalAll ends");
		return dmDashboardDao.getCountTotalAll(district);
	}
	
	@GetMapping(value = "rest-getCountTestAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountTestAll(
			@RequestParam("district") String district ) {
		logger.info("Method : getCountTestAll starts");

		logger.info("Method :getCountTestAll ends");
		return dmDashboardDao.getCountTestAll(district);
	}
	@GetMapping(value = "rest-getnormalAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getnormalAll(
			@RequestParam("district") String district) {
		logger.info("Method : getnormalAll starts");

		logger.info("Method :getnormalAll ends");
		return dmDashboardDao.getnormalAll(district);
	}
	@GetMapping(value = "rest-getBothScreeningAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getBothScreeningAll(
			@RequestParam("district") String district) {
		logger.info("Method : getBothScreeningAll starts");

		logger.info("Method :getBothScreeningAll ends");
		return dmDashboardDao.getBothScreeningAll(district);
	}
	@GetMapping(value = "rest-getHighRiskAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getHighRiskAll(
			@RequestParam("district") String district) {
		logger.info("Method : getHighRiskAll starts");

		logger.info("Method :getHighRiskAll ends");
		return dmDashboardDao.getHighRiskAll(district);
	}
	@GetMapping(value = "rest-getTodayRegAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getTodayRegAll(
			@RequestParam("district") String district) {
		logger.info("Method : getTodayRegAll starts");

		logger.info("Method :getTodayRegAll ends");
		return dmDashboardDao.getTodayRegAll(district);
	}
	@GetMapping(value = "rest-getScreeningAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getScreeningAll(
			@RequestParam("district") String district) {
		logger.info("Method : getScreeningAll starts");

		logger.info("Method :getScreeningAll ends");
		return dmDashboardDao.getScreeningAll(district);
	}
	@GetMapping(value = "rest-getCountChkupAll")
	public ResponseEntity<JsonResponse<DropDownModel>> getCountChkupAll(
			@RequestParam("district") String district ) {
		logger.info("Method : getCountChkupAll starts");

		logger.info("Method :getCountChkupAll ends");
		return dmDashboardDao.getCountChkupAll(district);
	}

	@GetMapping(value = "rest-getMonthLists")
	public JsonResponse<List<DropDownModel>> getMonthLists(@RequestParam Integer id) {
		logger.info("Method : getMonthLists starts");

		logger.info("Method : getMonthLists ends");
		return dmDashboardDao.getMonthLists(id);
	}
	
	@GetMapping(value = "rest-viewdmDashboardTotalRegdNormal")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTotalRegdNormal(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardTotalRegdNormal starts"+typeId);

		logger.info("Method :viewdmDashboardTotalRegdNormal ends");
		return dmDashboardDao.viewdmDashboardTotalRegdNormal(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	@GetMapping(value = "rest-viewdmDashboardBothscrngchkup")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardBothscrngchkup(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardBothscrngchkup starts"+typeId);

		logger.info("Method :viewdmDashboardBothscrngchkup ends");
		return dmDashboardDao.viewdmDashboardBothscrngchkup(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	@GetMapping(value = "rest-viewdmDashboardTotalRegdHighrisk")
	public JsonResponse<List<RestDmHighRiskModel>> viewdmDashboardTotalRegdHighrisk(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardTotalRegdHighrisk starts"+typeId);

		logger.info("Method :viewdmDashboardTotalRegdHighrisk ends");
		return dmDashboardDao.viewdmDashboardTotalRegdHighrisk(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	
	@GetMapping(value = "rest-viewdmDashboardTodayRegd")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardTodayRegd(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate) {
		logger.info("Method : viewdmDashboardTodayRegd starts"+typeId);

		logger.info("Method :viewdmDashboardTodayRegd ends");
		return dmDashboardDao.viewdmDashboardTodayRegd(district,typeId,fromDate,currentdatedate);
	}
	
	@GetMapping(value = "rest-viewdmDashboardHealthScreening")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardHealthScreening(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardHealthScreening starts"+typeId);

		logger.info("Method :viewdmDashboardHealthScreening ends");
		return dmDashboardDao.viewdmDashboardHealthScreening(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	
	
	
	@GetMapping(value = "rest-viewdmDashboardHealthCheckup")
	public JsonResponse<List<RestDmDashboardCountBoxModel>> viewdmDashboardHealthCheckup(@RequestParam String district,@RequestParam String typeId
			,@RequestParam String fromDate,@RequestParam String currentdatedate, @RequestParam String beforeDate, @RequestParam String afterDate) {
		logger.info("Method : viewdmDashboardHealthCheckup starts"+typeId);

		logger.info("Method :viewdmDashboardHealthCheckup ends");
		return dmDashboardDao.viewdmDashboardHealthCheckup(district,typeId,fromDate,currentdatedate,beforeDate,afterDate);
	}
	
	
	//Total Health Checkup Status 
	@GetMapping(value = "rest-getTotalHealthCheckupStatus")
	public JsonResponse<List<DropDownModel>> getTotalHealthCheckupStatus(@RequestParam String district, @RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalHealthCheckupStatus starts");

		logger.info("Method :getTotalHealthCheckupStatus ends");
		return dmDashboardDao.getTotalHealthCheckupStatus(district, fromDate, toDate);
	}
	//Total Health Check-Up Drill down

	@GetMapping(value = "rest-getTotalHealthCheckupStatusDrilldown-dm")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getTotalHealthCheckupStatusDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalHealthCheckupStatusDrilldown starts");

		logger.info("Method :getTotalHealthCheckupStatusDrilldown ends");
		return dmDashboardDao.getTotalHealthCheckupStatusDrilldown(district, value, fromDate, toDate);
	}

	/*
	 *Total Health Check-Up Ag grid
	 */

	@GetMapping(value = "rest-getTotalHealthCheckupStatusAggrid")
	public JsonResponse<List<RestCmDashboardModel>> getTotalHealthCheckupStatusAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getTotalHealthCheckupStatusAggrid starts");

		logger.info("Method :getTotalHealthCheckupStatusAggrid ends");
		return dmDashboardDao.getTotalHealthCheckupStatusAggrid(district, value1, value2, fromDate, toDate);
	}
	
	
	
	
	// count test details after
		@GetMapping(value = "rest-getCountTestDetailsAfter")
		public ResponseEntity<JsonResponse<DMDashboardGraphicalModel>> getCountTestDetailsAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCountTestDetailsAfter starts");

			logger.info("Method :getCountTestDetailsAfter ends");
			return dmDashboardDao.getCountTestDetailsAfter(district, fromDate,toDate);
		}
	
		@GetMapping(value = "rest-getCounttestedAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounttestedAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCounttestedAfter starts");

			logger.info("Method :getCounttestedAfter ends");
			return dmDashboardDao.getCounttestedAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCountnormalAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountnormalAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCountnormalAfter starts");

			logger.info("Method :getCountnormalAfter ends");
			return dmDashboardDao.getCountnormalAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCountbothscreeningchckupAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountbothscreeningchckupAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCountbothscreeningchckupAfter starts");

			logger.info("Method :getCountbothscreeningchckupAfter ends");
			return dmDashboardDao.getCountbothscreeningchckupAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCounthighriskAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounthighriskAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCounthighriskAfter starts");

			logger.info("Method :getCounthighriskAfter ends");
			return dmDashboardDao.getCounthighriskAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCounttodayregdAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCounttodayregdAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCounttodayregdAfter starts");

			logger.info("Method :getCounttodayregdAfter ends");
			return dmDashboardDao.getCounttodayregdAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCountscreeningAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountscreeningAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCountscreeningAfter starts");

			logger.info("Method :getCountscreeningAfter ends");
			return dmDashboardDao.getCountscreeningAfter(district, fromDate,toDate);
		}
		
		@GetMapping(value = "rest-getCountchkupAfter")
		public ResponseEntity<JsonResponse<DropDownModel>> getCountchkupAfter(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getCountchkupAfter starts");

			logger.info("Method :getCountchkupAfter ends");
			return dmDashboardDao.getCountchkupAfter(district, fromDate,toDate);
		}
}
