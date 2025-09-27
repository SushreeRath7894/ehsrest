package nirmalya.aatithya.restmodule.adminorganization.controller;

import java.util.List;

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

import nirmalya.aatithya.restmodule.adminorganization.dao.RestMacfosNewDao;
import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminUserModel;
import nirmalya.aatithya.restmodule.adminorganization.model.RestMacfosnnnNewModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
@RestController
@RequestMapping("adminorganization/")
public class RestMacfosNewController {
	Logger logger = LoggerFactory.getLogger(RestAdminUserController.class);

	@Autowired

	RestMacfosNewDao restMacfosNewDao;

	
	/*
	 * For view Organization
	 */
	@GetMapping(value = "rest-getAllmackfocsView")
	public JsonResponse<List<RestMacfosnnnNewModel>> getAllmackfocsView() {
		logger.info("Method :getAllmackfocsView starts");
		
		
		logger.info("Method :getAllmackfocsView endss");
		return restMacfosNewDao.getAllmackfocsViewDao();
		
	}
	
	// EDIT Organization
	
	
	/*
	 * @RequestMapping(value = "rest-getAllOrganizationEdit", method = {
	 * RequestMethod.GET }) public
	 * ResponseEntity<JsonResponse<RestMacfosnnnNewModel>>
	 * getAllOrganizationEdit(@RequestParam String id) {
	 * logger.info("Method : getAllOrganizationEdit rest starts");
	 * 
	 * logger.info("Method :getAllOrganizationEdit rest ends"); return
	 * adminUserDao.getAllOrganizationEditDao(id); }
	 */
		/*
		 * Post mapping for Modify Status
		 */
	    
		@RequestMapping(value = "addmackfocsAdd", method = { RequestMethod.POST })
		public ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> admin(
				@RequestBody RestMacfosnnnNewModel Admin) {
			logger.info("Method : addmackfocsAdd starts");

			logger.info("Method : addmackfocsAdd ends");
			return restMacfosNewDao.addmackfocsAddDao(Admin);
		}
		
		// EDIT Macfos Organization
		
		
			@RequestMapping(value = "rest-getlMacfosEdis", method = { RequestMethod.GET })
			public ResponseEntity<JsonResponse<RestMacfosnnnNewModel>> getlMacfosEdit(@RequestParam String id) {
				logger.info("Method : getlMacfosEdit rest starts");

				logger.info("Method :getlMacfosEdit rest ends");
				return restMacfosNewDao.getlMacfosEditDao(id);
			}
}
