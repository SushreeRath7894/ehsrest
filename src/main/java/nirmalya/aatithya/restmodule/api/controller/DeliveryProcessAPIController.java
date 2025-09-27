package nirmalya.aatithya.restmodule.api.controller;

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

import nirmalya.aatithya.restmodule.api.dao.DeliveryProcessAPIDao;
import nirmalya.aatithya.restmodule.api.model.DeliveryProcessAPIModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;


@RestController
@RequestMapping(value = "api")
public class DeliveryProcessAPIController {
	
	@Autowired
	DeliveryProcessAPIDao deliveryProcessAPIDao;

	@Autowired
	EnvironmentVaribles env;
	
	Logger logger = LoggerFactory.getLogger(DeliveryProcessAPIController.class);
	
	
	@PostMapping(value= "/view-medicine-priceby-organization")
	public ResponseEntity<JsonResponse<List<DeliveryProcessAPIModel>>> viewMedicineDetailsByOrgId(@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : viewMedicineDetailsByOrgId starts");
		
		logger.info("Method : viewMedicineDetailsByOrgId ends");
		return deliveryProcessAPIDao.viewMedicineDetailsByOrgIdDao(dropDownModel);
	}
	@PostMapping(value= "/view-test-priceby-organization")
	public ResponseEntity<JsonResponse<List<DeliveryProcessAPIModel>>> viewTestDetailsByOrgId(@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : viewTestDetailsByOrgId starts");
		
		logger.info("Method : viewTestDetailsByOrgId ends");
		return deliveryProcessAPIDao.viewTestDetailsByOrgIdDao(dropDownModel);
	}

}
