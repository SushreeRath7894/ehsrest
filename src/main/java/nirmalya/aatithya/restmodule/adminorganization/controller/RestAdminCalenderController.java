package nirmalya.aatithya.restmodule.adminorganization.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.adminorganization.dao.RestAdminCalenderDao;
import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminCalenderModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorProfileModel;

@RestController
@RequestMapping(value = { "adminorganization/" })
public class RestAdminCalenderController {
	Logger logger = LoggerFactory.getLogger(RestAdminCalenderController.class);

	@Autowired
	RestAdminCalenderDao restAdminCalenderDao;
	
	/*
	 * Post mapping for Doctor Identification
	 */
	@PostMapping(value = "rest-addAdminCalender")
	public JsonResponse<Object> addAdminCalender(@RequestBody RestAdminCalenderModel restAdminCalenderModel) {
		logger.info("Method : addAdminCalender starts");

		logger.info("Method : addAdminCalender ends");
		return restAdminCalenderDao.addAdminCalender(restAdminCalenderModel);
	}
	
}
