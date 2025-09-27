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

import nirmalya.aatithya.restmodule.adminorganization.dao.AdminUserDao;
import nirmalya.aatithya.restmodule.adminorganization.model.RestAdminUserModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
@RestController
@RequestMapping("adminorganization/")
public class RestAdminUserController {

	Logger logger = LoggerFactory.getLogger(RestAdminUserController.class);

	@Autowired

	AdminUserDao adminUserDao;

	
	
	/*
	 * For view Organization
	 */
	@GetMapping(value = "rest-getorganizationViewData")
	public JsonResponse<List<RestAdminUserModel>> getorganizationViewData() {
		logger.info("Method :getorganizationViewData starts");
		
		
		logger.info("Method :getorganizationViewData endss");
		return adminUserDao.getorganizationViewDataDao();
		
	}
	
	// EDIT Organization
	
	
		@RequestMapping(value = "rest-getAllOrganizationEdit", method = { RequestMethod.GET })
		public ResponseEntity<JsonResponse<RestAdminUserModel>> getAllOrganizationEdit(@RequestParam String id) {
			logger.info("Method : getAllOrganizationEdit rest starts");

			logger.info("Method :getAllOrganizationEdit rest ends");
			return adminUserDao.getAllOrganizationEditDao(id);
		}
		
		/*
		 * Post mapping for Modify Status
		 */
	    
		@RequestMapping(value = "addAdminUserModify", method = { RequestMethod.POST })
		public ResponseEntity<JsonResponse<RestAdminUserModel>> admin(
				@RequestBody RestAdminUserModel admin) {
			logger.info("Method : addAdminUserModify starts");

			logger.info("Method : addAdminUserModify ends");
			return adminUserDao.addAdminUserModifyDao(admin);
		}		
}
