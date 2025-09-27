package nirmalya.aatithya.restmodule.vleadmin.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vle.controller.RestLedgerController;
import nirmalya.aatithya.restmodule.vle.dao.RestLedgerDao;
import nirmalya.aatithya.restmodule.vleadmin.dao.RestVleadminLedgerDao;
import nirmalya.aatithya.restmodule.vlelab.model.RestLedgerModel;

@RestController
@RequestMapping("vleadmin")
public class RestVleAdminLedgerController {
	Logger logger = LoggerFactory.getLogger(RestVleAdminLedgerController.class);

	@Autowired

	RestVleadminLedgerDao restLedgerDao;
	
	//view regd list 
	
	@GetMapping(value = "rest-getAllLedgerList-admin")
	public JsonResponse<List<RestLedgerModel>> getAllLedger(@RequestParam String id) {
		logger.info("Method :getAllLedger starts");
		
		
		logger.info("Method :getAllLedger endss");
		return restLedgerDao.getAllLedger(id);
		
	}
	
	//view regd list 
	
	@GetMapping(value = "rest-getledgerDetailsAdmin")
	public JsonResponse<List<RestLedgerModel>> getledgerDetailsAdmin(@RequestParam String id,@RequestParam String patientId) {
		logger.info("Method :getledgerDetailsAdmin starts");
		
		
		logger.info("Method :getledgerDetailsAdmin endss");
		return restLedgerDao.getledgerDetailsAdmin(id,patientId);
		
	}
	
	//search for data from data to data
	
	@GetMapping(value = "rest-transaction-vleadmin-list")
	public JsonResponse<List<RestLedgerModel>> gettransactionvleadminlist(@RequestParam String fromDate,@RequestParam String toDate) {
		logger.info("Method : gettransactionvleadminlist starts");

		logger.info("Method :gettransactionvleadminlist ends");
		return restLedgerDao.gettransactionvleadminlist(fromDate, toDate);
	}
}
