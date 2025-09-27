package nirmalya.aatithya.restmodule.vlesuperadmin.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleHeaderModel;
import nirmalya.aatithya.restmodule.vlesuperadmin.dao.RestVleSuperAdminHeaderDao;

@RestController
@RequestMapping(value="vlesuperadmin/")
public class RestVleSuperAdminHeaderController {
	Logger logger = LoggerFactory.getLogger(RestVleSuperAdminHeaderController.class);

	@Autowired
	RestVleSuperAdminHeaderDao restVleAdminHeaderDao;
	
	@PostMapping(value = "rest-addImageVleFooter")
	public JsonResponse<Object> addVleAdminHeader(@RequestBody RestVleHeaderModel restvlemodel ) {
		logger.info("Method : addDoctorIdentification starts");

		logger.info("Method : addDoctorIdentification ends");
		return restVleAdminHeaderDao.addVleAdminFooterDao(restvlemodel);
	}
}
