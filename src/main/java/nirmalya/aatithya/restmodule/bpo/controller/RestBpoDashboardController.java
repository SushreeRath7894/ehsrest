package nirmalya.aatithya.restmodule.bpo.controller;
import java.util.List;

import nirmalya.aatithya.restmodule.bpo.dao.RestBpoDashboardDao;
import nirmalya.aatithya.restmodule.bpo.model.RestBpoDashboardModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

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

@RestController
@RequestMapping("bpo/")
public class RestBpoDashboardController {
Logger logger = LoggerFactory.getLogger(RestBpoDashboardController.class);
	
	@Autowired
	
	RestBpoDashboardDao restBpoDashboardDao;	
	

	/*
	 * for State list id
	 */
	

	@RequestMapping(value = "dpostateIdGet", method = { RequestMethod.GET })
	public List<RestBpoDashboardModel> dpostateIdGet(@RequestParam String id) {
		logger.info("Method : dpostateIdGet starts");

		logger.info("Method : dpostateIdGet ends");
		return restBpoDashboardDao.dpostateIdGet(id);
	}
	
	
	// count test details
	@GetMapping(value = "rest-count-TestDetailsbpo")
	public ResponseEntity<JsonResponse<RestBpoDashboardModel>> countTestDetails(
			@RequestParam("district") String district) {
		logger.info("Method : countTestDetails starts");

		logger.info("Method :countTestDetails ends");
		return restBpoDashboardDao.countTestDetailsDao(district);
	}
	
	/*
	 * Bpo Ag grid
	 */

	@GetMapping(value = "rest-getBpoAggrid")
	public JsonResponse<List<RestBpoDashboardModel>> getBpoAggrid(@RequestParam String district) {
		logger.info("Method : getBpoAggrid starts");

		logger.info("Method :getBpoAggrid ends");
		return restBpoDashboardDao.getBpoAggrid(district);
	}
	/*
	 *   Organisation NO autoSearch
	 */
	
	@GetMapping(value = "rest-getOrganisationAutoSearch")
	public JsonResponse<List<RestBpoDashboardModel>> getOrganisationAutoSearch(
			@RequestParam String id) {
		logger.info("Method : getOrganisationAutoSearch starts");

		logger.info("Method :getOrganisationAutoSearch endss");
		return restBpoDashboardDao.getOrganisationAutoSearch(id);
	}
	/*
	 * Add bpo save details
	 */

	@PostMapping(value = "rest-saveAgGrid")
	public JsonResponse<Object> saveAgGrid(
			@RequestBody RestBpoDashboardModel restBpoDashboardModel) {
		logger.info("Method : saveAgGrid starts");
		System.out.println(restBpoDashboardModel);
		logger.info("Method : saveAgGrid ends");
		return restBpoDashboardDao.saveAgGrid(restBpoDashboardModel);
		
	}
	@GetMapping(value="rest-getDashboardDetails")
	public JsonResponse<List<RestBpoDashboardModel>> getDashboardDetails(@RequestParam String id){
		logger.info("Method : getDashboardDetails starts");
		
		logger.info("Method : getDashboardDetails ends");
		return restBpoDashboardDao.getDashboardDetails(id);
	}
	
	/*
	 * Bpo Ag grid
	 */

	@GetMapping(value = "rest-getBpoDetails")
	public JsonResponse<List<RestBpoDashboardModel>> getBpoDetails() {
		logger.info("Method : getBpoDetails starts");

		logger.info("Method :getBpoDetails ends");
		return restBpoDashboardDao.getBpoDetails();
	}
	
	@GetMapping(value = "rest-viewcallpatientinfo")
	public ResponseEntity<JsonResponse<RestBpoDashboardModel>> viewcallpatientinfo(@RequestParam String id) {
		logger.info("Method : viewcallpatientinfo starts");

		logger.info("Method :viewcallpatientinfo ends");
		return restBpoDashboardDao.viewpatientinfoDao(id);
	}
	
	@GetMapping(value = "rest-getPatientWiseViews")
	public JsonResponse<List<RestBpoDashboardModel>> getPatientWiseView(@RequestParam String id) {
		logger.info("Method : getPatientWiseView starts");

		logger.info("Method :getPatientWiseView ends");
		return restBpoDashboardDao.getPatientWiseView(id);
	}
}
