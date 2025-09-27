package nirmalya.aatithya.restmodule.vleadmin.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.controller.RestLabManageTestController;
import nirmalya.aatithya.restmodule.lab.dao.RestLabManageTestDao;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.dao.RestAssignSchemeToVleDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestSchemeToVleAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;
@RestController
@RequestMapping(value =  "vleadmin/" )
public class RestAssignSchemeToVleController {
	Logger logger = LoggerFactory.getLogger(RestAssignSchemeToVleController.class);

	@Autowired
	RestAssignSchemeToVleDao restAssignSchemeToVleDao;
	
	@PostMapping(value = "rest-addAssignVle")
	public ResponseEntity<JsonResponse<List<RestSchemeToVleAssignModel>>>addAssignVle(@RequestBody List<RestSchemeToVleAssignModel> restSchemeToVleAssignModel) {
		logger.info("Method :addAssignVle starts");
		
		System.out.println(restSchemeToVleAssignModel);
		logger.info("Method :addAssignVle endss");
		return restAssignSchemeToVleDao.addAssignVle(restSchemeToVleAssignModel);
	}
	
	/*
	 * For Scheme to Vle List
	 */
	@GetMapping(value = "rest-getSchemetoVleList")
	public JsonResponse<List<RestSchemeToVleAssignModel>> getSchemetoVleList() {
		logger.info("Method :getSchemetoVleList starts");
		
		
		logger.info("Method :getSchemetoVleList endss");
		return restAssignSchemeToVleDao.getSchemetoVleList();
		
	}
}
