package nirmalya.aatithya.restmodule.patient.controller;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.controller.MobileUserRestAPIController;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.FitnessVediosDao;
import nirmalya.aatithya.restmodule.patient.model.RestFitnessVediosModel;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;

@RestController
@RequestMapping(value = { "user/" })
public class RestFitnessVediosController {
	Logger logger = LoggerFactory.getLogger(RestFitnessVediosController.class);
		
		@Autowired
		FitnessVediosDao dao;


		
	@GetMapping(value = "rest-FitnessVediosViews")
	public JsonResponse<List<RestFitnessVediosModel>> FitnessVediosViews() {
		logger.info("Method : FitnessVediosViews starts");
		 
		logger.info("Method : FitnessVediosViews ends");
		return dao.FitnessVediosViews();
	}
	@PostMapping(value = "/rest-addFitnessVedios")
	public JsonResponse<Object> addFitnessVedios(@RequestBody RestFitnessVediosModel employee) {
		logger.info("Method : addFitnessVedios starts"+employee);

		logger.info("Method : addFitnessVedios ends");
		return dao.addFitnessVedios(employee);
	}
	@GetMapping(value = "rest-FitnessVediosEdit")
	public JsonResponse<RestFitnessVediosModel> FitnessVediosEdit(String id) {
		logger.info("Method : FitnessVediosEdit starts");
		 
		logger.info("Method : FitnessVediosEdit ends");
		return dao.FitnessVediosEdit(id);
	}
}
