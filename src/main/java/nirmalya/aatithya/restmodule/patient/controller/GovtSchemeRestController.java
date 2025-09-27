package nirmalya.aatithya.restmodule.patient.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.GovtSchemeDao;

@RestController
@RequestMapping(value = { "user/" })
public class GovtSchemeRestController {
	Logger logger = LoggerFactory.getLogger(GovtSchemeRestController.class);

	@Autowired
	GovtSchemeDao govtSchemeDao;

	/*
	 * for Country list
	 */

	@RequestMapping(value = "getCountryLists-govtscheme", method = { RequestMethod.GET })
	public List<DropDownModel> getCountry() {
		logger.info("Method : getCountry starts");

		logger.info("Method : getCountry ends");
		return govtSchemeDao.getCountryLists();
	}

	/**
	 * Rest Controller - Get State List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getStateList-govtscheme")
	public JsonResponse<List<DropDownModel>> getStateList(@RequestParam Integer id) {
		logger.info("Method : getStateList starts");

		logger.info("Method : getStateList ends");
		return govtSchemeDao.getStateListDao(id);
	}

	@GetMapping(value = "govt-scheme-content")
	public List<DropDownModel> viewGovtScheme(@RequestParam String id) {
		logger.info("Method : viewGovtScheme starts");

		logger.info("Method : viewGovtScheme ends");
		return govtSchemeDao.viewGovtScheme(id);
	}
}
