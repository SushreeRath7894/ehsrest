package nirmalya.aatithya.restmodule.dashboard.controller;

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
import nirmalya.aatithya.restmodule.dashboard.dao.RestDmDao;
import nirmalya.aatithya.restmodule.dashboard.dao.RestDmDashboardTestWiseDao;
import nirmalya.aatithya.restmodule.dashboard.model.CMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.user.model.RestCmDashboardModel;

@RestController
@RequestMapping("user/")
public class RestDmDashboardTestWiseController {
	Logger logger = LoggerFactory.getLogger(RestDmDashboardTestWiseController.class);

	@Autowired

	RestDmDashboardTestWiseDao restDmDashboardTestWiseDao;

//Total Createnine
	@GetMapping(value = "rest-getTotalCreatenine")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCreatenine(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalCreatenine starts");

		logger.info("Method :getTotalCreatenine ends");
		return restDmDashboardTestWiseDao.getTotalCreatenine(district, fromDate, toDate);
	}
	// Total Createnine Drill down

	@GetMapping(value = "rest-getCreatenineDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getCreatenineDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getCreatenineDrilldown starts");

		logger.info("Method :getCreatenineDrilldown ends");
		return restDmDashboardTestWiseDao.getCreatenineDrilldown(district, value,fromDate,toDate);
	}

	/*
	 * Total Createnine Ag grid
	 */

	@GetMapping(value = "rest-getCreatenineAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getCreatenineAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : getCreatenineAggrid starts");

		logger.info("Method :getCreatenineAggrid ends");
		return restDmDashboardTestWiseDao.getCreatenineAggrid(district, value1, value2,fromDate,toDate);
	}

	// Total Urea
	@GetMapping(value = "rest-getTotalUrea")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalUrea(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalUrea starts");
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		logger.info("Method :getTotalUrea ends");
		return restDmDashboardTestWiseDao.getTotalUrea(district, fromDate, toDate);
	}
	// Total Urea Drill down

	@GetMapping(value = "rest-getUreaDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getUreaDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getUreaDrilldown starts");

		logger.info("Method :getUreaDrilldown ends");
		return restDmDashboardTestWiseDao.getUreaDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Urea Ag grid
	 */

	@GetMapping(value = "rest-getTotalUreaAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalUreaAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalUreaAggrid starts");

		logger.info("Method :getTotalUreaAggrid ends");
		return restDmDashboardTestWiseDao.getTotalUreaAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total UricAcid

	@GetMapping(value = "rest-getTotalUricAcid")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalUricAcid(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalUricAcid starts");

		logger.info("Method :getTotalUricAcid ends");
		return restDmDashboardTestWiseDao.getTotalUricAcid(district, fromDate, toDate);
	}
	// Total Uric acid Drill down

	@GetMapping(value = "rest-getUricacidDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getUricacidDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getUricacidDrilldown starts");
		logger.info("fromDate"+fromDate);
		logger.info("toDate"+toDate);
		logger.info("Method :getUricacidDrilldown ends");
		return restDmDashboardTestWiseDao.getUricacidDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Uric acid Ag grid
	 */

	@GetMapping(value = "rest-getUricacidAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getUricacidAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getUricacidAggrid starts");

		logger.info("Method :getUricacidAggrid ends");
		return restDmDashboardTestWiseDao.getUricacidAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Bun
	@GetMapping(value = "rest-getTotalBun")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBun(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalBun starts");

		logger.info("Method :getTotalBun ends");
		return restDmDashboardTestWiseDao.getTotalBun(district, fromDate, toDate);
	}
	// Total Bun Drill down

	@GetMapping(value = "rest-getTotalBunDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalBunDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalBunDrilldown starts");

		logger.info("Method :getTotalBunDrilldown ends");
		return restDmDashboardTestWiseDao.getTotalBunDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Bun Ag grid
	 */

	@GetMapping(value = "rest-getTotalBunAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalBunAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalBunAggrid starts");

		logger.info("Method :getTotalBunAggrid ends");
		return restDmDashboardTestWiseDao.getTotalBunAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Egfr
	@GetMapping(value = "rest-getTotalEgfr")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalEgfr(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalEgfr starts");
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		logger.info("Method :getTotalEgfr ends");
		return restDmDashboardTestWiseDao.getTotalEgfr(district, fromDate, toDate);
	}
	// Total Egfr Drill down

	@GetMapping(value = "rest-getEgfrDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getEgfrDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getEgfrDrilldown starts");

		logger.info("Method :getEgfrDrilldown ends");
		return restDmDashboardTestWiseDao.getEgfrDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Egfr Ag grid
	 */

	@GetMapping(value = "rest-getEgfrAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getEgfrAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getEgfrAggrid starts");

		logger.info("Method :getEgfrAggrid ends");
		return restDmDashboardTestWiseDao.getEgfrAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Albumin

	@GetMapping(value = "rest-getTotalAlbumin")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlbumin(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalAlbumin starts");

		logger.info("Method :getTotalAlbumin ends");
		return restDmDashboardTestWiseDao.getTotalAlbumin(district, fromDate, toDate);
	}
	// Total Albumin Drill down

	@GetMapping(value = "rest-getAlbuminDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAlbuminDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getAlbuminDrilldown starts");

		logger.info("Method :getAlbuminDrilldown ends");
		return restDmDashboardTestWiseDao.getAlbuminDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Albumin  Ag grid
	 */

	@GetMapping(value = "rest-getAlbuminAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getAlbuminAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getAlbuminAggrid starts");

		logger.info("Method :getAlbuminAggrid ends");
		return restDmDashboardTestWiseDao.getAlbuminAggrid(district, value1, value2, fromDate, toDate);
	}

	
	//Total Alkaline
			@GetMapping(value = "rest-getTotalAlkaline")
			public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlkaline(
					@RequestParam("district") String district, @RequestParam String fromDate,
					@RequestParam String toDate) {
				logger.info("Method : getTotalAlkaline starts");

				logger.info("Method :getTotalAlkaline ends");
				return restDmDashboardTestWiseDao.getTotalAlkaline(district, fromDate, toDate);
			}
	// Total Alkaline Drill down

	@GetMapping(value = "rest-getAlkalineDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalAlkalineDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalAlkalineDrilldown starts");

		logger.info("Method :getTotalAlkalineDrilldown ends");
		return restDmDashboardTestWiseDao.getTotalAlkalineDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Alkaline Ag grid
	 */

	@GetMapping(value = "rest-getAlkalineAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTotalAlkalineAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTotalAlkalineAggrid starts");

		logger.info("Method :getTotalAlkalineAggrid ends");
		return restDmDashboardTestWiseDao.getTotalAlkalineAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total IndirectBilirubin
	@GetMapping(value = "rest-getTotalIndirectBilirubin")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalIndirectBilirubin(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalIndirectBilirubin starts");
		logger.info("district" + district);
		logger.info("fromDate" + fromDate);
		logger.info("toDate" + toDate);
		logger.info("Method :getTotalIndirectBilirubin ends");
		return restDmDashboardTestWiseDao.getTotalIndirectBilirubin(district, fromDate, toDate);
	}
	// Total getIndirectBilirubinDrilldown Drill down

	@GetMapping(value = "rest-getIndirectBilirubinDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getIndirectBilirubinDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getIndirectBilirubinDrilldown starts");

		logger.info("Method :getIndirectBilirubinDrilldown ends");
		return restDmDashboardTestWiseDao.getIndirectBilirubinDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total IndirectBilirubin Ag grid
	 */

	@GetMapping(value = "rest-getIndirectBilirubinAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getIndirectBilirubinAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getIndirectBilirubinAggrid starts");

		logger.info("Method :getIndirectBilirubinAggrid ends");
		return restDmDashboardTestWiseDao.getIndirectBilirubinAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total DirectBilirubin

	@GetMapping(value = "rest-getTotalDirectBilirubin")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalDirectBilirubin(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalDirectBilirubin starts");

		logger.info("Method :getTotalDirectBilirubin ends");
		return restDmDashboardTestWiseDao.getTotalDirectBilirubin(district, fromDate, toDate);
	}
	// Total DirectBilirubin Drill down

	@GetMapping(value = "rest-getDirectBilirubinDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getDirectBilirubinDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getDirectBilirubinDrilldown starts");

		logger.info("Method :getDirectBilirubinDrilldown ends");
		return restDmDashboardTestWiseDao.getDirectBilirubinDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total DirectBilirubin Ag grid
	 */

	@GetMapping(value = "rest-getDirectBilirubinAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getDirectBilirubinAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getDirectBilirubinAggrid starts");

		logger.info("Method :getDirectBilirubinAggrid ends");
		return restDmDashboardTestWiseDao.getDirectBilirubinAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Bmi
	@GetMapping(value = "rest-getTotalBmi-testwise")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBmi(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalBmi starts");

		logger.info("Method :getTotalBmi ends");
		return restDmDashboardTestWiseDao.getTotalBmi(district, fromDate, toDate);
	}
	// TotalBmi Drill down

	@GetMapping(value = "rest-getBmiDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getBmiDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getBmiDrilldown starts");

		logger.info("Method :getBmiDrilldown ends");
		return restDmDashboardTestWiseDao.getBmiDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Bmi Ag grid
	 */

	@GetMapping(value = "rest-getBmiAggrid-dm-testwise")
	public JsonResponse<List<RestCmDashboardModel>> getBmiAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getBmiAggrid starts");

		logger.info("Method :getBmiAggrid ends");
		return restDmDashboardTestWiseDao.getBmiAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Blood Pressure
	@GetMapping(value = "rest-getTotalbloodpressure")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalbloodpressure(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalbloodpressure starts");

		logger.info("Method :getTotalbloodpressure ends");
		return restDmDashboardTestWiseDao.getTotalbloodpressure(district, fromDate, toDate);
	}
	// Total Blood Pressure Drill down

	@GetMapping(value = "rest-getbloodpressureDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getbloodpressureDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getbloodpressureDrilldown starts");

		logger.info("Method :getbloodpressureDrilldown ends");
		return restDmDashboardTestWiseDao.getbloodpressureDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * TotalBlood Pressure Ag grid
	 */

	@GetMapping(value = "rest-getbloodpressureAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getbloodpressureAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getbloodpressureAggrid starts");

		logger.info("Method :getbloodpressureAggrid ends");
		return restDmDashboardTestWiseDao.getbloodpressureAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Sugar
	@GetMapping(value = "rest-getTotalSugar-testwise")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalSugar(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalSugar starts");

		logger.info("Method :getTotalSugar ends");
		return restDmDashboardTestWiseDao.getTotalSugar(district, fromDate, toDate);
	}
	// TotalBmi Drill down

	@GetMapping(value = "rest-getSugarDrilldown-testwise")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSugarDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSugarDrilldown starts");

		logger.info("Method :getSugarDrilldown ends");
		return restDmDashboardTestWiseDao.getSugarDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Bmi Ag grid
	 */

	@GetMapping(value = "rest-getSugarAggrid-testwise")
	public JsonResponse<List<RestCmDashboardModel>> getSugarAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSugarAggrid starts");

		logger.info("Method :getSugarAggrid ends");
		return restDmDashboardTestWiseDao.getSugarAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Mchc
	@GetMapping(value = "rest-getTotalMchc")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMchc(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalMchc starts");

		logger.info("Method :getTotalMchc ends");
		return restDmDashboardTestWiseDao.getTotalMchc(district, fromDate, toDate);
	}
	// Total Mchc Drill down

	@GetMapping(value = "rest-getMchcDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMchcDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMchcDrilldown starts");

		logger.info("Method :getMchcDrilldown ends");
		return restDmDashboardTestWiseDao.getMchcDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Mchc Ag grid
	 */

	@GetMapping(value = "rest-getMchcAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMchcAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMchcAggrid starts");

		logger.info("Method :getMchcAggrid ends");
		return restDmDashboardTestWiseDao.getMchcAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Mch
	@GetMapping(value = "rest-getTotalMch")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMch(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalMch starts");

		logger.info("Method :getTotalMch ends");
		return restDmDashboardTestWiseDao.getTotalMch(district, fromDate, toDate);
	}
	// Total Mch Drill down

	@GetMapping(value = "rest-getMchDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMchDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMchDrilldown starts");

		logger.info("Method :getMchDrilldown ends");
		return restDmDashboardTestWiseDao.getMchDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Mch Ag grid
	 */

	@GetMapping(value = "rest-getMchAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMchAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMchAggrid starts");

		logger.info("Method :getMchAggrid ends");
		return restDmDashboardTestWiseDao.getMchAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Mcv
	@GetMapping(value = "rest-getTotalMcv")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMcv(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalMcv starts");

		logger.info("Method :getTotalMcv ends");
		return restDmDashboardTestWiseDao.getTotalMcv(district, fromDate, toDate);
	}
	// Total Mcv Drill down

	@GetMapping(value = "rest-getMcvDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMcvDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMcvDrilldown starts");

		logger.info("Method :getMcvDrilldown ends");
		return restDmDashboardTestWiseDao.getMcvDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Mcv Ag grid
	 */

	@GetMapping(value = "rest-getMcvAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMcvAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMcvAggrid starts");

		logger.info("Method :getMcvAggrid ends");
		return restDmDashboardTestWiseDao.getMcvAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total Pcv
	@GetMapping(value = "rest-getTotalPcv")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPcv(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalPcv starts");

		logger.info("Method :getTotalPcv ends");
		return restDmDashboardTestWiseDao.getTotalPcv(district, fromDate, toDate);
	}
	// Total Pcv Drill down

	@GetMapping(value = "rest-getPcvDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPcvDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPcvDrilldown starts");

		logger.info("Method :getPcvDrilldown ends");
		return restDmDashboardTestWiseDao.getPcvDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total Pcv Ag grid
	 */

	@GetMapping(value = "rest-getPcvAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getPcvAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPcvAggrid starts");

		logger.info("Method :getPcvAggrid ends");
		return restDmDashboardTestWiseDao.getPcvAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total hemoglobin
	@GetMapping(value = "rest-getTotalHemoglobin")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalHemoglobin(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalHemoglobin starts");

		logger.info("Method :getTotalHemoglobin ends");
		return restDmDashboardTestWiseDao.getTotalHemoglobin(district, fromDate, toDate);
	}
	// Total hemoglobin Drill down

	@GetMapping(value = "rest-getHemoglobinDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getHemoglobinDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHemoglobinDrilldown starts");

		logger.info("Method :getHemoglobinDrilldown ends");
		return restDmDashboardTestWiseDao.getHemoglobinDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total HemoglobinAggrid
	 */

	@GetMapping(value = "rest-getHemoglobinAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getHemoglobinAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getHemoglobinAggrid starts");

		logger.info("Method :getHemoglobinAggrid ends");
		return restDmDashboardTestWiseDao.getHemoglobinAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total phosphorus
	@GetMapping(value = "rest-getTotalPhosphorus")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPhosphorus(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalPhosphorus starts");

		logger.info("Method :getTotalPhosphorus ends");
		return restDmDashboardTestWiseDao.getTotalPhosphorus(district, fromDate, toDate);
	}
	// Total phosphorus Drill down

	@GetMapping(value = "rest-getPhosphorusDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPhosphorusDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPhosphorusDrilldown starts");

		logger.info("Method :getPhosphorusDrilldown ends");
		return restDmDashboardTestWiseDao.getPhosphorusDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total phosphorus Ag grid
	 */

	@GetMapping(value = "rest-getPhosphorusAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getPhosphorusAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPhosphorusAggrid starts");

		logger.info("Method :getPhosphorusAggrid ends");
		return restDmDashboardTestWiseDao.getPhosphorusAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total magnesium
	@GetMapping(value = "rest-getTotalMagnesium")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalMagnesium(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalMagnesium starts");

		logger.info("Method :getTotalMagnesium ends");
		return restDmDashboardTestWiseDao.getTotalMagnesium(district, fromDate, toDate);
	}
	// Total magnesium Drill down

	@GetMapping(value = "rest-getMagnesiumDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getMagnesiumDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMagnesiumDrilldown starts");

		logger.info("Method :getMagnesiumDrilldown ends");
		return restDmDashboardTestWiseDao.getMagnesiumDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total magnesium Ag grid
	 */

	@GetMapping(value = "rest-getMagnesiumAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getMagnesiumAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getMagnesiumAggrid starts");

		logger.info("Method :getMagnesiumAggrid ends");
		return restDmDashboardTestWiseDao.getMagnesiumAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total calcium
	@GetMapping(value = "rest-getTotalCalcium")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCalcium(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalCalcium starts");

		logger.info("Method :getTotalCalcium ends");
		return restDmDashboardTestWiseDao.getTotalCalcium(district, fromDate, toDate);
	}
	// Total calcium Drill down

	@GetMapping(value = "rest-getCalciumDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getCalciumDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getCalciumDrilldown starts");

		logger.info("Method :getCalciumDrilldown ends");
		return restDmDashboardTestWiseDao.getCalciumDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total calcium Ag grid
	 */

	@GetMapping(value = "rest-getCalciumAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getCalciumAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getCalciumAggrid starts");

		logger.info("Method :getCalciumAggrid ends");
		return restDmDashboardTestWiseDao.getCalciumAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total chloride
	@GetMapping(value = "rest-getTotalChloride")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalChloride(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalChloride starts");

		logger.info("Method :getTotalChloride ends");
		return restDmDashboardTestWiseDao.getTotalChloride(district, fromDate, toDate);
	}
	// Total chloride Drill down

	@GetMapping(value = "rest-getChlorideDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getChlorideDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getChlorideDrilldown starts");

		logger.info("Method :getChlorideDrilldown ends");
		return restDmDashboardTestWiseDao.getChlorideDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total chloride Ag grid
	 */

	@GetMapping(value = "rest-getChlorideAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getChlorideAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getChlorideAggrid starts");

		logger.info("Method :getChlorideAggrid ends");
		return restDmDashboardTestWiseDao.getChlorideAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total potasium
	@GetMapping(value = "rest-getTotalPotasium")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalPotasium(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalPotasium starts");

		logger.info("Method :getTotalPotasium ends");
		return restDmDashboardTestWiseDao.getTotalPotasium(district, fromDate, toDate);
	}
	// Total potasium Drill down

	@GetMapping(value = "rest-getPotasiumDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getPotasiumDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPotasiumDrilldown starts");

		logger.info("Method :getPotasiumDrilldown ends");
		return restDmDashboardTestWiseDao.getPotasiumDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total potasium Ag grid
	 */

	@GetMapping(value = "rest-getPotasiumAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getPotasiumAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getPotasiumAggrid starts");

		logger.info("Method :getPotasiumAggrid ends");
		return restDmDashboardTestWiseDao.getPotasiumAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total sodium
	@GetMapping(value = "rest-getTotalSodium")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalSodium(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalSodium starts");

		logger.info("Method :getTotalSodium ends");
		return restDmDashboardTestWiseDao.getTotalSodium(district, fromDate, toDate);
	}
	// Total sodium Drill down

	@GetMapping(value = "rest-getSodiumDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getSodiumDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSodiumDrilldown starts");

		logger.info("Method :getSodiumDrilldown ends");
		return restDmDashboardTestWiseDao.getSodiumDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total sodium Ag grid
	 */

	@GetMapping(value = "rest-getSodiumAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getSodiumAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getSodiumAggrid starts");

		logger.info("Method :getSodiumAggrid ends");
		return restDmDashboardTestWiseDao.getSodiumAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total vldl
	@GetMapping(value = "rest-getTotalVldl")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalVldl(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalVldl starts");

		logger.info("Method :getTotalVldl ends");
		return restDmDashboardTestWiseDao.getTotalVldl(district, fromDate, toDate);
	}
	// Total sodium Drill down

	@GetMapping(value = "rest-getVldlDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getVldlDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getVldlDrilldown starts");

		logger.info("Method :getVldlDrilldown ends");
		return restDmDashboardTestWiseDao.getVldlDrilldown(district, value, fromDate, toDate);
	}

	/*
	 * Total vldl Ag grid
	 */

	@GetMapping(value = "rest-getVldlAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getVldlAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getVldlAggrid starts");

		logger.info("Method :getVldlAggrid ends");
		return restDmDashboardTestWiseDao.getVldlAggrid(district, value1, value2, fromDate, toDate);
	}

	// Total triglycerides
	@GetMapping(value = "rest-getTotalTriglycerides")
	public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalTriglycerides(
			@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
		logger.info("Method : getTotalTriglycerides starts");

		logger.info("Method :getTotalTriglycerides ends");
		return restDmDashboardTestWiseDao.getTotalTriglycerides(district, fromDate, toDate);
	}
	// Total Triglycerides Drill down

	@GetMapping(value = "rest-getTriglyceridesDrilldown-dm")
	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTriglyceridesDrilldown(
			@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTriglyceridesDrilldown starts");

		logger.info("Method :getTriglyceridesDrilldown ends");
		return restDmDashboardTestWiseDao.getTriglyceridesDrilldown(district, value, fromDate, toDate);
	}

	
	 //Total Triglycerides Ag grid
	 

	@GetMapping(value = "rest-getTriglyceridesAggrid-dm")
	public JsonResponse<List<RestCmDashboardModel>> getTriglyceridesAggrid(@RequestParam String district,
			@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
			@RequestParam String toDate) {
		logger.info("Method : getTriglyceridesAggrid starts");

		logger.info("Method :getTriglyceridesAggrid ends");
		return restDmDashboardTestWiseDao.getTriglyceridesAggrid(district, value1, value2, fromDate, toDate);
	}

	
	// Total Cholesterol
		@GetMapping(value = "rest-getTotalCholesterol")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalCholesterol(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getTotalCholesterol starts");

			logger.info("Method :getTotalCholesterol ends");
			return restDmDashboardTestWiseDao.getTotalCholesterol(district, fromDate, toDate);
		}
		// Total Cholesterol Drill down

		@GetMapping(value = "rest-getTotalCholesterolDrilldown-dm")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getTotalCholesterolDrilldown(
				@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getTotalCholesterolDrilldown starts");

			logger.info("Method :getTotalCholesterolDrilldown ends");
			return restDmDashboardTestWiseDao.getTotalCholesterolDrilldown(district, value, fromDate, toDate);
		}

		/*
		 * Total Cholesterol Ag grid
		 */

		@GetMapping(value = "rest-getTotalCholesterolAggrid-dm")
		public JsonResponse<List<RestCmDashboardModel>> getTotalCholesterolAggrid(@RequestParam String district,
				@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getTotalCholesterolAggrid starts");

			logger.info("Method :getTotalCholesterolAggrid ends");
			return restDmDashboardTestWiseDao.getTotalCholesterolAggrid(district, value1, value2, fromDate, toDate);
		}
	
	// Total Globulin
		@GetMapping(value = "rest-getTotalGlobulin")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalGlobulin(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getTotalGlobulin starts");

			logger.info("Method :getTotalGlobulin ends");
			return restDmDashboardTestWiseDao.getTotalGlobulin(district, fromDate, toDate);
		}
		// Total Globulin Drill down

		@GetMapping(value = "rest-getGlobulinDrilldown-dm")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getGlobulinDrilldown(
				@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getGlobulinDrilldown starts");

			logger.info("Method :getGlobulinDrilldown ends");
			return restDmDashboardTestWiseDao.getGlobulinDrilldown(district, value, fromDate, toDate);
		}

		/*
		 * Total Globulin Ag grid
		 */

		@GetMapping(value = "rest-getGlobulinAggrid-dm")
		public JsonResponse<List<RestCmDashboardModel>> getGlobulinAggrid(@RequestParam String district,
				@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getGlobulinAggrid starts");

			logger.info("Method :getGlobulinAggrid ends");
			return restDmDashboardTestWiseDao.getGlobulinAggrid(district, value1, value2, fromDate, toDate);
		}

		// Total protein
		@GetMapping(value = "rest-getTotalProtein")
		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalProtein(
				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
			logger.info("Method : getTotalProtein starts");
			logger.info("district" + district);
			logger.info("fromDate" + fromDate);
			logger.info("toDate" + toDate);
			logger.info("Method :getTotalProtein ends");
			return restDmDashboardTestWiseDao.getTotalProtein(district, fromDate, toDate);
		}
		// Total protein Drill down

		@GetMapping(value = "rest-getProteinDrilldown-dm")
		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getProteinDrilldown(
				@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getProteinDrilldown starts");

			logger.info("Method :getProteinDrilldown ends");
			return restDmDashboardTestWiseDao.getProteinDrilldown(district, value, fromDate, toDate);
		}

		/*
		 * Total protein Ag grid
		 */

		@GetMapping(value = "rest-getProteinAggrid-dm")
		public JsonResponse<List<RestCmDashboardModel>> getProteinAggrid(@RequestParam String district,
				@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
				@RequestParam String toDate) {
			logger.info("Method : getProteinAggrid starts");

			logger.info("Method :getProteinAggrid ends");
			return restDmDashboardTestWiseDao.getProteinAggrid(district, value1, value2, fromDate, toDate);
		}
		
		
		
		// Total Ag Ratio
				@GetMapping(value = "rest-getTotalAgRatio")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAgRatio(
						@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getTotalAgRatio starts");

					logger.info("Method :getTotalAgRatio ends");
					return restDmDashboardTestWiseDao.getTotalAgRatio(district, fromDate, toDate);
				}
				// Total Ag Ratio Drill down

				@GetMapping(value = "rest-getAgRatioDrilldown-dm")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAgRatioDrilldown(
						@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
						@RequestParam String toDate) {
					logger.info("Method : getAgRatioDrilldown starts");

					logger.info("Method :getAgRatioDrilldown ends");
					return restDmDashboardTestWiseDao.getAgRatioDrilldown(district, value, fromDate, toDate);
				}

				/*
				 * Total Ag Ratio Ag grid
				 */

				@GetMapping(value = "rest-getAgRatioAggrid-dm")
				public JsonResponse<List<RestCmDashboardModel>> getAgRatioAggrid(@RequestParam String district,
						@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
						@RequestParam String toDate) {
					logger.info("Method : getAgRatioAggrid starts");

					logger.info("Method :getAgRatioAggrid ends");
					return restDmDashboardTestWiseDao.getAgRatioAggrid(district, value1, value2, fromDate, toDate);
				}
				
				
				// Total Alt 
				@GetMapping(value = "rest-getTotalAlt")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAlt(
						@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getTotalAlt starts");

					logger.info("Method :getTotalAlt ends");
					return restDmDashboardTestWiseDao.getTotalAlt(district, fromDate, toDate);
				}
				// Total Alt Drill down

				@GetMapping(value = "rest-getAltDrilldown-dm")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAltDrilldown(
						@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getAltDrilldown starts");

					logger.info("Method :getAltDrilldown ends");
					return restDmDashboardTestWiseDao.getAltDrilldown(district, value, fromDate, toDate);
				}

				/*
				 * Total Alt Ag grid
				 */

				@GetMapping(value = "rest-getAltAggrid-dm")
				public JsonResponse<List<RestCmDashboardModel>> getAltAggrid(@RequestParam String district,
						@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getAltAggrid starts");

					logger.info("Method :getAltAggrid ends");
					return restDmDashboardTestWiseDao.getAltAggrid(district, value1, value2, fromDate, toDate);
				}
				
				
				
				// Total Ast
				@GetMapping(value = "rest-getTotalAst")
				public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalAst(
						@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getTotalAst starts");
					logger.info("district" + district);
					logger.info("fromDate" + fromDate);
					logger.info("toDate" + toDate);
					logger.info("Method :getTotalAst ends");
					return restDmDashboardTestWiseDao.getTotalAst(district, fromDate, toDate);
				}
				// Total Ast Drill down

				@GetMapping(value = "rest-getAstDrilldown-dm")
				public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getAstDrilldown(
						@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getAstDrilldown starts");

					logger.info("Method :getAstDrilldown ends");
					return restDmDashboardTestWiseDao.getAstDrilldown(district, value, fromDate, toDate);
				}

				/*
				 * Total Ast Ag grid
				 */

				@GetMapping(value = "rest-getAstAggrid-dm")
				public JsonResponse<List<RestCmDashboardModel>> getAstAggrid(@RequestParam String district,
						@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getAstAggrid starts");

					logger.info("Method :getAstAggrid ends");
					return restDmDashboardTestWiseDao.getAstAggrid(district, value1, value2, fromDate, toDate);
				}
				// Total Bilirubin
                  @GetMapping(value = "rest-getTotalBilirubin")
				    public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalBilirubin(
						@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
					logger.info("Method : getTotalBilirubin starts");

					logger.info("Method :getTotalBilirubin ends");
					return restDmDashboardTestWiseDao.getTotalBilirubin(district, fromDate, toDate);
				}
                  //Bilirubin Drilldown
                  @GetMapping(value = "rest-getBilirubinDrilldown-dm")
              	public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getBilirubinDrilldown(
              			@RequestParam("district") String district, @RequestParam("value") String value, @RequestParam String fromDate, @RequestParam String toDate) {
              		logger.info("Method : getBilirubinDrilldown starts");

              		logger.info("Method :getBilirubinDrilldown ends");
              		return restDmDashboardTestWiseDao.getBilirubinDrilldown(district, value, fromDate, toDate);
              	}
               //Bilirubin Aggrid
                  @GetMapping(value = "rest-getBilirubinAggrid-dm")
              	public JsonResponse<List<RestCmDashboardModel>> getBilirubinAggrid(@RequestParam String district,
              			@RequestParam String value1, @RequestParam String value2, @RequestParam String fromDate, @RequestParam String toDate) {
              		logger.info("Method : getBilirubinAggrid starts");

              		logger.info("Method :getBilirubinAggrid ends");
              		return restDmDashboardTestWiseDao.getBilirubinAggrid(district, value1, value2, fromDate, toDate);
              	}

               // Total rbc
          		@GetMapping(value = "rest-getTotalRbc")
          		public ResponseEntity<JsonResponse<List<DMDashboardGraphicalModel>>> getTotalRbc(
          				@RequestParam("district") String district, @RequestParam String fromDate, @RequestParam String toDate) {
          			logger.info("Method : getTotalRbc starts");
          			logger.info("district" + district);
          			logger.info("fromDate" + fromDate);
          			logger.info("toDate" + toDate);
          			logger.info("Method :getTotalRbc ends");
          			return restDmDashboardTestWiseDao.getTotalRbc(district, fromDate, toDate);
          		}
          		// Total rbc Drill down

          		@GetMapping(value = "rest-getRbcDrilldown-dm")
          		public ResponseEntity<JsonResponse<List<CMDashboardGraphicalModel>>> getRbcDrilldown(
          				@RequestParam("district") String district, @RequestParam("value") String value,@RequestParam String fromDate,
						@RequestParam String toDate) {
          			logger.info("Method : getRbcDrilldown starts");

          			logger.info("Method :getRbcDrilldown ends");
          			return restDmDashboardTestWiseDao.getRbcDrilldown(district, value, fromDate, toDate);
          		}

          		/*
          		 * Total rbc Ag grid
          		 */

          		@GetMapping(value = "rest-getRbcAggrid-dm")
          		public JsonResponse<List<RestCmDashboardModel>> getRbcAggrid(@RequestParam String district,
          				@RequestParam String value1, @RequestParam String value2,@RequestParam String fromDate,
						@RequestParam String toDate) {
          			logger.info("Method : getRbcAggrid starts");

          			logger.info("Method :getRbcAggrid ends");
          			return restDmDashboardTestWiseDao.getRbcAggrid(district, value1, value2, fromDate, toDate);
          		}
          		
				

}
