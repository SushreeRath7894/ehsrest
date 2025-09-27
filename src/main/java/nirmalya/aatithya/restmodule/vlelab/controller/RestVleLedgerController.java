package nirmalya.aatithya.restmodule.vlelab.controller;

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
import nirmalya.aatithya.restmodule.vlelab.dao.RestLabLedgerDao;
import nirmalya.aatithya.restmodule.vlelab.model.RestLedgerModel;

@RestController
@RequestMapping("vlelab/")
public class RestVleLedgerController {
	Logger logger = LoggerFactory.getLogger(RestVleLedgerController.class);

	@Autowired

	RestLabLedgerDao restLedgerDao;
	
	//view ledger list 
	
	@GetMapping(value = "rest-getAllLedgerList-vlelab")
	public JsonResponse<List<RestLedgerModel>> getAllLedgerLists(@RequestParam String id) {
		logger.info("Method :getAllLedgerList starts");
		
		
		logger.info("Method :getAllLedgerList endss");
		return restLedgerDao.getAllLedgerLists(id);
		
	}
	
	//rest vle lab ledger
	
	@GetMapping(value = "rest-transaction-ledgervlelab")
	public JsonResponse<List<RestLedgerModel>> gettransactionledgerview(@RequestParam String fromDate,@RequestParam String toDate,
			@RequestParam String userId) {
		logger.info("Method : gettransactionledgerview starts");

		logger.info("Method :gettransactionledgerview ends");
		return restLedgerDao.gettransactionledgerview(fromDate, toDate, userId);
	}

}
