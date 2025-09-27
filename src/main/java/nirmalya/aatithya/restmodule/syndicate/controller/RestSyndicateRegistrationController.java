package nirmalya.aatithya.restmodule.syndicate.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.syndicate.controller.RestSyndicateRegistrationController;
import nirmalya.aatithya.restmodule.syndicate.dao.RestSyndicateRegistrationDao;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = { "syndicate/" })
public class RestSyndicateRegistrationController {
	Logger logger = LoggerFactory.getLogger(RestSyndicateRegistrationController.class);

	@Autowired
	RestSyndicateRegistrationDao restSyndicateRegistrationDao;
	
	
	@GetMapping(value = "rest-getAddress-syndicate")
	public ResponseEntity<JsonResponse<RestUserRegistrationModel>> getAddresss(

			@RequestParam String userId) {
		logger.info("Method : getAddress starts");

		logger.info("Method :getAddress ends");
		return restSyndicateRegistrationDao.getAddressDao(userId);
	}
	 
}
