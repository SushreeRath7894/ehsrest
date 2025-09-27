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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.adminorganization.controller.RestAdminUserController;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.procurment.model.InventoryGoodsReturnModel;
import nirmalya.aatithya.restmodule.vleadmin.dao.VleListDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

@RestController
@RequestMapping("vleadmin/")
public class RestVleListController {
	Logger logger = LoggerFactory.getLogger(RestVleListController.class);

	@Autowired

	VleListDao vleListDao;
	/*
	 * For view vlelist
	 */
	@GetMapping(value = "rest-getAllvleListView")
	public JsonResponse<List<RestVleListModel>> getAllmackfocsView() {
		logger.info("Method :getAllmackfocsView starts");
		
		
		logger.info("Method :getAllmackfocsView endss");
		return vleListDao.getAllmackfocsViewDao();
		
	}
	
//vle approve
	@RequestMapping(value = "/update-vle-approve", method = { RequestMethod.GET })
	public JsonResponse<Object>updatevleApprove(@RequestParam String id,@RequestParam String status) {
		logger.info("Method : updatevleApprove starts");

		logger.info("Method : updatevleApprove ends");
		return vleListDao.updatevleApproveDao(id,status);
	}
	
//vle reject	
	@RequestMapping(value = "/update-vle-reject", method = { RequestMethod.GET })
	public JsonResponse<Object>updatevleReject(@RequestParam String id,@RequestParam String status) {
		logger.info("Method : updatevleReject starts");

		logger.info("Method : updatevleReject ends");
		return vleListDao.updatevleRejectDao(id,status);
	}

	/*
	 * @PostMapping(value = "rest-savetestname") public
	 * ResponseEntity<JsonResponse<List<RestVleListModel>>>restsavetestname(@
	 * RequestBody List<RestVleListModel> restVleListModel) {
	 * logger.info("Method :savetestname starts");
	 * logger.info("Method :savetestname endss"); return
	 * vleListDao.savetestnameDao(restVleListModel); }
	 */
}
