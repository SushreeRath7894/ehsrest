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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.dao.VleEquipmentAssignDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleEquipmentAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;
@RestController
@RequestMapping("vleadmin/")
public class RestVleEqupmentAssignController {
	Logger logger = LoggerFactory.getLogger(RestVleEqupmentAssignController.class);

	@Autowired

	VleEquipmentAssignDao vleEquipmentAssignDao;

//add equipment to test
	@PostMapping(value = "rest-addequipmentAssign")
	public ResponseEntity<JsonResponse<List<RestVleEquipmentAssignModel>>>addequipmentAssign(@RequestBody List<RestVleEquipmentAssignModel> restVleEquipmentAssignModel) {
		logger.info("Method :addequipmentAssign starts");
		logger.info("Method :addequipmentAssign endss");
		return vleEquipmentAssignDao.addequipmentAssignDao(restVleEquipmentAssignModel);
	}
	
	
	//view equiment list
	@GetMapping(value = "rest-getMachineListAssign")
	public JsonResponse<List<RestVleEquipmentAssignModel>> getMachineListAssign() {
		logger.info("Method :getMachineListAssign starts");
		
		
		logger.info("Method :getMachineListAssign endss");
		return vleEquipmentAssignDao.getMachineListAssign();
		
	}
	
//view testlist	
	@GetMapping(value = "rest-getAllTestnameEquipment")
	public JsonResponse<List<RestVleEquipmentAssignModel>> getAllTestnameEquipment() {
		logger.info("Method :getAllTestnameEquipment starts");

		logger.info("Method :getAllTestnameEquipment endss");
		return vleEquipmentAssignDao.getAllTestnameEquipment();

	}
	//view equipmentAssignedList	
		@GetMapping(value = "rest-getMachineAssignedList")
		public JsonResponse<List<RestVleEquipmentAssignModel>> getMachineAssignedList() {
			logger.info("Method :getMachineAssignedList starts");

			logger.info("Method :getMachineAssignedList endss");
			return vleEquipmentAssignDao.getMachineAssignedListDao();

		}
	
	 
}
