package nirmalya.aatithya.restmodule.vle.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.dashboard.controller.RestDmController;
import nirmalya.aatithya.restmodule.dashboard.dao.RestDmDao;
import nirmalya.aatithya.restmodule.dashboard.model.DMDashboardGraphicalModel;
import nirmalya.aatithya.restmodule.vle.dao.RestVleDashboardDao;
import nirmalya.aatithya.restmodule.vle.model.RestVleDashboardModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleBillingModel;
@RestController
@RequestMapping("vle/")
public class RestVleDashboardController {
	Logger logger = LoggerFactory.getLogger(RestVleDashboardController.class);

	@Autowired

	RestVleDashboardDao restVleDashboardDao;
	// count test details
	@GetMapping(value = "rest-getVleCountDetails-vle")
	public ResponseEntity<JsonResponse<RestVleDashboardModel>> getVleCountDetails(
			@RequestParam String id) {
		logger.info("Method : getVleCountDetails starts");

		logger.info("Method :getVleCountDetails ends");
		return restVleDashboardDao.getVleCountDetails(id);
	}
	
	// Get Amount

	@RequestMapping(value = "rest-getSchemeAmount-vle", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<RestVleDashboardModel>> getSchemeAmountVle(@RequestParam String id) {
		logger.info("Method : getSchemeAmountVle rest starts");

		logger.info("Method :getSchemeAmountVle rest ends");
		return restVleDashboardDao.getSchemeAmountVle(id);
	}
	
	@RequestMapping(value = "rest-addRecharge", method = { RequestMethod.POST })
	public JsonResponse<Object> addRecharge(@RequestBody RestVleDashboardModel restVleDashboardModel) {
		logger.info("Method : addRecharge starts");

		logger.info("Method : addRecharge ends");
		return restVleDashboardDao.addRecharge(restVleDashboardModel);
	}
	
	
}
