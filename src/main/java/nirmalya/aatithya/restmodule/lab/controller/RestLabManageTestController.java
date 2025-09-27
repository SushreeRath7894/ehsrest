package nirmalya.aatithya.restmodule.lab.controller;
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

import nirmalya.aatithya.restmodule.chemist.model.RestChemistManageMedicineModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestLabManageTestDao;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicalUploadModel;

@RestController
@RequestMapping(value =  "lab/" )
public class RestLabManageTestController {
	Logger logger = LoggerFactory.getLogger(RestLabManageTestController.class);

	@Autowired
	RestLabManageTestDao restLabManageTestDao;
	/*
	 * for Package list
	 */

	@RequestMapping(value = "rest-getPackage-list", method = { RequestMethod.GET })
	public List<DropDownModel> getPackage() {
		logger.info("Method : getPackage starts");

		logger.info("Method : getPackage ends");
		return restLabManageTestDao.getPackage();
	}
	

	/*
	 * For  Test List View
	 */
	@GetMapping(value = "rest-getestList")
	public JsonResponse<List<DropDownModel>> getTestList(@RequestParam String packagelist) {
		logger.info("Method : getCityList starts");

		logger.info("Method : getCityList ends");
		return restLabManageTestDao.getTestList(packagelist);
	}

	/*
	 * For view package list
	 */
	@GetMapping(value = "rest-viewPackageListss")
	public JsonResponse<List<RestLabManageTestModel>> viewPackageList(@RequestParam String id) {
		logger.info("Method :viewPackageList starts");
		
		
		logger.info("Method :viewPackageList endss");
		return restLabManageTestDao.viewPackageList(id);
		
	}
	

	
	@PostMapping(value = "rest-addLabTest")
	public ResponseEntity<JsonResponse<List<RestLabManageTestModel>>>addLabTest(@RequestBody List<RestLabManageTestModel> restQuotationNewModel) {
		logger.info("Method :addLabTest starts");
		System.out.println(restQuotationNewModel);
		logger.info("Method :addLabTest endss");
		return restLabManageTestDao.addLabTest(restQuotationNewModel);
	}
	


	/*
	 * Post mapping for Add Package
	 */
	@PostMapping(value = "rest-viewPackageAdd")
	public JsonResponse<Object> viewPackageAdd(@RequestBody RestLabManageTestModel employee) {
		logger.info("Method : viewPackageAdd starts");

		logger.info("Method : viewPackageAdd ends");
		return restLabManageTestDao.viewPackageAdd(employee);
	}
}
