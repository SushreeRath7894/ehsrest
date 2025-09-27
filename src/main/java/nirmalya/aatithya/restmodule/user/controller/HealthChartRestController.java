package nirmalya.aatithya.restmodule.user.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.user.dao.HealthChartDao;

@RestController
@RequestMapping("user/")
public class HealthChartRestController {
	
	@Autowired
	HealthChartDao healthChartDao;
	
	@Autowired
	EnvironmentVaribles env;
	
	Logger logger = LoggerFactory.getLogger(HealthChartRestController.class);
	
	@PostMapping(value = "/rest-add-manual-data")
	public JsonResponse<Object> addHealthTips(@RequestBody Map<String,Object> map) {
		logger.info("Method : addManualTestReportData starts");

		logger.info("Method : addManualTestReportData ends");
		return healthChartDao.addManualTestReportData(map);
	}
	
	@PostMapping(value = "/rest-get-test-dataset")
	public JsonResponse<Object> getTestDataSet(@RequestBody Map<String,Object> map) {
		logger.info("Method : getTestDataSet starts");
		
		logger.info("Method : getTestDataSet ends");
		return healthChartDao.getTestDataSet(map);
	}
	
	@GetMapping(value = "/get-test-list-for-health-chart")
	public JsonResponse<Object> getTestListForHealthChart(@RequestParam String uhid) {
		logger.info("Method : getTestListForHealthChart starts");
		
		logger.info("Method : getTestListForHealthChart ends");
		return healthChartDao.getTestListForHealthChart(uhid);
	}
}
