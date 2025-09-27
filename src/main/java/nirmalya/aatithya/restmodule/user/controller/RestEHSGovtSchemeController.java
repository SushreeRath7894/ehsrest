package nirmalya.aatithya.restmodule.user.controller;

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

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.controller.RestLiveStreamingController;
import nirmalya.aatithya.restmodule.user.dao.EHSGovtSChemeDao;
import nirmalya.aatithya.restmodule.user.model.AppMasterModel;
import nirmalya.aatithya.restmodule.user.model.HeaderAccessModel;
import nirmalya.aatithya.restmodule.user.model.RestGovtSchemesModel;

@RestController
@RequestMapping(value = "user/")
public class RestEHSGovtSchemeController {
	
	@Autowired
	EHSGovtSChemeDao eHSGovtSChemeDao;
	
	Logger logger = LoggerFactory.getLogger(RestEHSGovtSchemeController.class);
	
	@PostMapping(value = "/rest-add-govt-schemes")
	public JsonResponse<Object> addGovtSchemesRest(@RequestBody RestGovtSchemesModel employee) {
		logger.info("Method : addGovtSchemesRest starts"+employee);

		logger.info("Method : addGovtSchemesRest ends");
		return eHSGovtSChemeDao.addGovtSchemesDao(employee);
	}
	
	@PostMapping(value = "/rest-add-govt-schemes-dtls")
	public JsonResponse<Object> addGovtSchemesDetailsRest(@RequestBody RestGovtSchemesModel employee) {
		logger.info("Method : addGovtSchemesDetailsRest starts"+employee);
		
		logger.info("Method : addGovtSchemesDetailsRest ends");
		return eHSGovtSChemeDao.addGovtSchemesDetailsDao(employee);
	}
	
	@GetMapping(value = "/rest-get-govtscheme-list")
	public JsonResponse<Object> getGovtSchemeDao(@RequestParam Integer schemeId) {
		logger.info("Method : getGovtSchemeDao starts");

		logger.info("Method : getGovtSchemeDao ends");
		return eHSGovtSChemeDao.getGovtSchemeDao(schemeId);
	}
	
	@GetMapping(value = "/rest-get-govtschemedtls-list")
	public JsonResponse<Object> getGovtSchemeDtlsDao(@RequestParam Integer schemeId) {
		logger.info("Method : getGovtSchemeDtlsDao starts");
		
		logger.info("Method : getGovtSchemeDtlsDao ends");
		return eHSGovtSChemeDao.getGovtSchemeDtlsDao(schemeId);
	}
	
}
