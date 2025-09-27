package nirmalya.aatithya.restmodule.lab.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestStressQuantificationDao;
import nirmalya.aatithya.restmodule.lab.model.RestStressQuantificationModel;

@RestController
@RequestMapping("lab/")
public class RestStressQuantificationController {
	Logger logger = LoggerFactory.getLogger(RestStressQuantificationController.class);

	@Autowired

	RestStressQuantificationDao restLabProfileDao;
	@PostMapping(value = "rest-addStressQuantifier")
	public JsonResponse<Object> addStressQuantifier(@RequestBody RestStressQuantificationModel employee) {
		logger.info("Method : rest addStressQuantifier starts---"+employee);

		logger.info("Method : rest addStressQuantifier ends");
		return restLabProfileDao.addStressQuantifier(employee);
	}
	

}
