package nirmalya.aatithya.restmodule.vleadmin.controller;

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

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;
import nirmalya.aatithya.restmodule.vleadmin.dao.RestVleAdminFooterDao;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleHeaderModel;
import nirmalya.aatithya.restmodule.bloodbank.dao.RestBloodBankProfileDao;
import nirmalya.aatithya.restmodule.bloodbank.model.RestBloodBankDocumentUpload;
import nirmalya.aatithya.restmodule.bloodbank.model.RestBloodBankProfileModel;



@RestController
@RequestMapping("vleadmin/")
public class RestVleAdminFooterController {
	Logger logger = LoggerFactory.getLogger(RestVleAdminFooterController.class);

	@Autowired
	RestVleAdminFooterDao restVleAdminHeaderDao;
	
	@PostMapping(value = "rest-addImageVleHeader")
	public JsonResponse<Object> addVleAdminHeader(@RequestBody RestVleHeaderModel restvlemodel ) {
		logger.info("Method : addDoctorIdentification starts");

		logger.info("Method : addDoctorIdentification ends");
		return restVleAdminHeaderDao.addVleAdminHeaderDao(restvlemodel);
	}
	
	@GetMapping(value = "rest-getVleheaderList")
	public JsonResponse<List<DropDownModel>> getVleheaderList(@RequestParam String id) {
		logger.info("Method : getVleheaderList starts");

		logger.info("Method :getVleheaderList endss");
		return restVleAdminHeaderDao.getVleheaderListDao(id);
	}
}
