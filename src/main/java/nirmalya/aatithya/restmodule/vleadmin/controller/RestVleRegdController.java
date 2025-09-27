package nirmalya.aatithya.restmodule.vleadmin.controller;

import java.util.List;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.adminorganization.model.RestMacfosnnnNewModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.user.controller.RestUserRegistrationController;
import nirmalya.aatithya.restmodule.user.dao.RestUserRegistrationDao;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;
import nirmalya.aatithya.restmodule.vleadmin.dao.RestVleRegdDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleBillingModel;

@RestController
@RequestMapping(value = { "vleadmin/" })
public class RestVleRegdController {
	Logger logger = LoggerFactory.getLogger(RestVleRegdController.class);

	@Autowired
	RestVleRegdDao restVleRegdDao;

	
	
	
	@GetMapping(value = "rest-view-interest-scheme")
	public JsonResponse<List<RestUserRegistrationModel>> getUserInterest() {
		logger.info("Method : getUserInterest starts");

		logger.info("Method : getUserInterest ends");

		return restVleRegdDao.getUserInterestschemeDao();
	}
	// Get Amount

		@RequestMapping(value = "rest-getSchemeAmount", method = { RequestMethod.GET })
		public ResponseEntity<JsonResponse<RestVleBillingModel>> getSchemeAmount(@RequestParam String id) {
			logger.info("Method : getSchemeAmount rest starts");

			logger.info("Method :getSchemeAmount rest ends");
			return restVleRegdDao.getSchemeAmount(id);
		}

}
