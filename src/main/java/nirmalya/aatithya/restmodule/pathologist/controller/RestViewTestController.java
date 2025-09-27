package nirmalya.aatithya.restmodule.pathologist.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.controller.RestTestReportController;
import nirmalya.aatithya.restmodule.lab.dao.RestTestReportDao;
import nirmalya.aatithya.restmodule.pathologist.dao.RestTestViewDetailsDao;

@RestController
@RequestMapping(value = { "pathologist/" })
public class RestViewTestController {
	Logger logger = LoggerFactory.getLogger(RestViewTestController.class);

	@Autowired
	RestTestViewDetailsDao testViewDetailsDao;

	/*
	 * for Approve Status
	 */

	@RequestMapping(value = "rest-saveApprove", method = { RequestMethod.GET })
	
	public JsonResponse<Object>updateSmsStatus(@RequestParam String userid,@RequestParam String id,
			@RequestParam String date) {
		logger.info("Method : saveApprove starts");

		logger.info("Method : saveApprove ends");
		return testViewDetailsDao.saveApproveDao(userid,id,date);
	}
	

}
