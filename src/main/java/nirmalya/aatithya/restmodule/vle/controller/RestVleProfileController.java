package nirmalya.aatithya.restmodule.vle.controller;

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

import nirmalya.aatithya.restmodule.ambulance.model.RestAmbulaneProfileModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vleadmin.controller.RestVleEqupmentAssignController;
import nirmalya.aatithya.restmodule.vle.dao.VleProfileDao;
import nirmalya.aatithya.restmodule.vle.model.VleProfileModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@RestController
@RequestMapping("vle/")
public class RestVleProfileController {
	Logger logger = LoggerFactory.getLogger(RestVleProfileController.class);

	@Autowired
	VleProfileDao vleProfileDao;
	
	
	@GetMapping(value = "rest-viewvleHomeAdress")
	public JsonResponse<VleProfileModel> viewvleHomeAdress(@RequestParam String id) {
		logger.info("Method : viewvleHomeAdress starts");
		
		logger.info("Method : viewvleHomeAdress ends");
		return vleProfileDao.viewvleHomeAdressDao(id);
	}
	
	@GetMapping(value = "rest-editvleHomeAdress")
	public JsonResponse<VleProfileModel> editvleHomeAdress(@RequestParam String id) {
		logger.info("Method : editvleHomeAdress starts");
		
		logger.info("Method : editvleHomeAdress ends");
		return vleProfileDao.editvleHomeAdressDao(id);
	}
	
	@PostMapping(value = "rest-addVleContactDetails")
	public JsonResponse<Object> addVleContactDetails(@RequestBody VleProfileModel employee) {
		logger.info("Method : addVleContactDetails starts");

		logger.info("Method : addVleContactDetails ends");
		return vleProfileDao.addVleContactDetailsDao(employee);
	}
}
