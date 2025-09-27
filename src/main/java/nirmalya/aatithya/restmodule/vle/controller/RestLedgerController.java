package nirmalya.aatithya.restmodule.vle.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vle.dao.RestLedgerDao;
import nirmalya.aatithya.restmodule.vlelab.dao.VleTestBookinhDao;
import nirmalya.aatithya.restmodule.vlelab.model.RestLedgerModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;

@RestController
@RequestMapping("vle/")
public class RestLedgerController {
	Logger logger = LoggerFactory.getLogger(RestLedgerController.class);

	@Autowired

	RestLedgerDao restLedgerDao;
	
	//view regd list 
	
	@GetMapping(value = "rest-getAllLedgerList")
	public JsonResponse<List<RestLedgerModel>> getAllLedgerList(@RequestParam String id) {
		logger.info("Method :getAllLedgerList starts");
		
		
		logger.info("Method :getAllLedgerList endss");
		return restLedgerDao.getAllLedgerList(id);
		
	}
	
//search for from data to data
	@GetMapping(value = "rest-transaction-list")
	public JsonResponse<List<RestLedgerModel>> gettransactionlist(@RequestParam String fromDate,@RequestParam String toDate,
			@RequestParam String userId) {
		logger.info("Method : gettransactionlist starts");

		logger.info("Method :gettransactionlist ends");
		return restLedgerDao.gettransactionlist(fromDate, toDate, userId);
	}
}
