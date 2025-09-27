package nirmalya.aatithya.restmodule.ehsadmin.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.patient.controller.PatientDetailNewController;
import nirmalya.aatithya.restmodule.patient.dao.PatientDetailsDao;
import nirmalya.aatithya.restmodule.ehsadmin.dao.RestEquipmentConfigurationDao;
import nirmalya.aatithya.restmodule.ehsadmin.model.RestEquipmentConfigurationModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@RestController
@RequestMapping("ehsadmin/")
public class RestEquipmentConfigurationController {
Logger logger = LoggerFactory.getLogger(RestEquipmentConfigurationController.class);
	
	@Autowired
	
	RestEquipmentConfigurationDao restEquipmentConfigurationDao;
	

	/*
	 * for vle list
	 */
	@RequestMapping(value = "rest-getvleList", method = { RequestMethod.GET })
	public List<DropDownModel> getvleList() {
		logger.info("Method : getvleList starts");

		logger.info("Method : getvleList ends");
		return restEquipmentConfigurationDao.getvleList();
	}
	

	/**
	 * Rest Controller - Get Scheme List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getSchemeLists-equipment")
	public JsonResponse<List<DropDownModel>> getSchemeList(@RequestParam String id) {
		logger.info("Method : getSchemeList starts");

		logger.info("Method : getSchemeList ends");
		return restEquipmentConfigurationDao.getSchemeList(id);
	}
	
	
	/**
	 * Rest Controller - Get Scheme List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getPackageList-equipment")
	public JsonResponse<List<DropDownModel>> getPackageList(@RequestParam String id,@RequestParam String vleIds) {
		logger.info("Method : getPackageList starts");

		logger.info("Method : getPackageList ends");
		return restEquipmentConfigurationDao.getPackageList(id,vleIds);
	}
	

	
	@GetMapping(value = "rest-viewTestList-equipment")
	public JsonResponse<List<RestEquipmentConfigurationModel>> viewTestEquipment(@RequestParam String id,@RequestParam String vleIds) {
		logger.info("Method : viewTestEquipment starts");

		logger.info("Method : viewTestEquipment ends");
		return restEquipmentConfigurationDao.viewTestEquipment(id,vleIds);
	}
	/*
	 * for vle list
	 */
	@RequestMapping(value = "rest-getVendorList-equipment", method = { RequestMethod.GET })
	public List<DropDownModel> getVendorList() {
		logger.info("Method : getVendorList starts");

		logger.info("Method : getVendorList ends");
		return restEquipmentConfigurationDao.getVendorList();
	}
	
	@PostMapping(value = "rest-addEquipment-config")
	public ResponseEntity<JsonResponse<List<RestEquipmentConfigurationModel>>>addEquipment(@RequestBody List<RestEquipmentConfigurationModel> restEquipmentConfigurationModel) {
		logger.info("Method :addEquipment starts");
		System.out.println(restEquipmentConfigurationModel);
		logger.info("Method :addEquipment endss");
		return restEquipmentConfigurationDao.addEquipment(restEquipmentConfigurationModel);
	}
	
	
	/*
	 * For view Equipment Configuration
	 */
	@GetMapping(value = "rest-getEquipmentConfiguration_list")
	public JsonResponse<List<RestEquipmentConfigurationModel>> getViewEquipmentConfiguration() {
		logger.info("Method :getViewEquipmentConfiguration starts");
		
		
		logger.info("Method :getViewEquipmentConfiguration endss");
		return restEquipmentConfigurationDao.getViewEquipmentConfiguration();
		
	}
	@GetMapping(value="rest-viewEquipmentWiseTestList")
	public JsonResponse<List<RestEquipmentConfigurationModel>> viewEquipmentWiseTestList(@RequestParam String packageId){
		logger.info("Method : viewEquipmentWiseTestList starts"+packageId);
		
		logger.info("Method : viewEquipmentWiseTestList ends");
		return restEquipmentConfigurationDao.viewEquipmentWiseTestList(packageId);
	}
	
	//dropdown Alacart list 
	
	@GetMapping(value = "rest-getAlacartTestList")
	public JsonResponse<List<RestEquipmentConfigurationModel>>restgetAlacartTestList(@RequestParam String id,@RequestParam String vleIds) {
		logger.info("Method : restgetAlacartTestList starts");

		logger.info("Method : restgetAlacartTestList ends");
		return restEquipmentConfigurationDao.restgetAlacartTestListDao(id,vleIds);
	}
}
