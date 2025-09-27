package nirmalya.aatithya.restmodule.user.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.controller.RestLiveStreamingController;
import nirmalya.aatithya.restmodule.patient.dao.HealthTipsDao;
import nirmalya.aatithya.restmodule.patient.dao.LiveStreamingDao;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.patient.model.RestLiveStreamingModel;
import nirmalya.aatithya.restmodule.user.dao.StemcellDao;
import nirmalya.aatithya.restmodule.user.model.StemcellRestModel;

@RestController
@RequestMapping("user/")
public class StemcellRestController {

	@Autowired
	StemcellDao healthTipsDao;

	Logger logger = LoggerFactory.getLogger(RestLiveStreamingController.class);

	@PostMapping(value = "/rest-stemcellpdf-add")
	public JsonResponse<Object> addHealthTips(@RequestBody StemcellRestModel employee) {
		logger.info("Method : rest-stemcellpdf-add starts" + employee);

		logger.info("Method : rest-stemcellpdf-add ends");
		return healthTipsDao.stemcellpdadd(employee);
	}

	@GetMapping(value = "/rest-stemcellpdf-get")
	public JsonResponse<Object> getstemcell(@RequestParam Integer stemcellId) {
		logger.info("Method : getstemcell starts");

		logger.info("Method : getstemcell ends");
		return healthTipsDao.getstemcell(stemcellId);
	}
}
