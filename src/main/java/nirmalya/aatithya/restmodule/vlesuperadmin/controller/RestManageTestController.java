package nirmalya.aatithya.restmodule.vlesuperadmin.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestLabManageTestDao;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.patient.model.RestImmunizationModel;
import nirmalya.aatithya.restmodule.vlesuperadmin.dao.RestManageTestDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestSchemeToVleAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;


@RestController
@RequestMapping("vlesuperadmin/")
public class RestManageTestController {
	Logger logger = LoggerFactory.getLogger(RestManageTestController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	@Autowired
	RestManageTestDao restManageTestDao;
	/*
	 * For Group list
	 */

	
	@GetMapping(value = "rest-getAllTestnameListView")
	public JsonResponse<List<RestVleListModel>> getAllTestnameListView() {
		logger.info("Method :getAllTestnameListView starts");
		
		
		logger.info("Method :getAllTestnameListView endss");
		return restManageTestDao.getAllTestnameListView();
		
	}

	

	@GetMapping(value = "rest-getAllTestnameListsView")
	public JsonResponse<List<RestManageTestModel>> getAllTestnameListsView() {
		logger.info("Method :getAllTestnameListsView starts");
		
		
		logger.info("Method :getAllTestnameListsView endss");
		return restManageTestDao.getAllTestnameListsViewDao();
		
	}
	
	
	  
		@RequestMapping(value = "rest-addTestList", method = { RequestMethod.POST })
		public ResponseEntity<JsonResponse<RestManageTestModel>> addTestList(
				@RequestBody RestManageTestModel restManageTestModel) {
			logger.info("Method : addLabTest starts");

			logger.info("Method : addLabTest ends");
			return restManageTestDao.addTestList(restManageTestModel);
		}
	
	/*
	 * for Scheme list
	 */

	@RequestMapping(value = "rest-getSchemeList", method = { RequestMethod.GET })
	public List<DropDownModel> getSchemeList() {
		logger.info("Method : getSchemeList starts");

		logger.info("Method : getSchemeList ends");
		return restManageTestDao.getSchemeList();
	}
	
	/*
	 * For Scheme Test List
	 */
	@GetMapping(value = "rest-getSchemeLists")
	public JsonResponse<List<RestManageTestModel>> getSchemeLists() {
		logger.info("Method :getSchemeList starts");
		
		
		logger.info("Method :getSchemeList endss");
		return restManageTestDao.getSchemeLists();
		
	}
}
