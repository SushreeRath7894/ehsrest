package nirmalya.aatithya.restmodule.patient.controller;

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
import nirmalya.aatithya.restmodule.patient.dao.InsuranceRestDao;
import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;

@RestController
@RequestMapping("user/")
public class InsuranceRestController {

	Logger logger = LoggerFactory.getLogger(InsuranceRestController.class);

	@Autowired

	InsuranceRestDao insuranceRestDao;

	/*
	 * For Insurance
	 */
	@GetMapping(value = "getPatientInsuranceView")
	public JsonResponse<List<InsuranceRestModel>> getAllPatientInsuranceView(@RequestParam String id) {
		logger.info("Method :getAllPatientInsuranceView starts");

		logger.info("Method :getAllPatientInsuranceView endss");
		return insuranceRestDao.getAllPatientInsuranceView(id);

	}

	/*
	 *
	 * Edit Insurance
	 *
	 */

	@RequestMapping(value = "edit-patient-insurance", method = { RequestMethod.GET })
	public JsonResponse<Object> editPatientInsurance(@RequestParam String id) {
		logger.info("Method :editPatientInsurance start");

		logger.info("Method :editPatientInsurance endss");
		return insuranceRestDao.editPatientInsurance(id);
	}

	/*
	 * Post mapping for Add Organisation
	 */
	/*
	 * @PostMapping(value = "rest-addInsurances") public JsonResponse<Object>
	 * addInsurance(@RequestBody InsuranceRestModel employee) {
	 * logger.info("Method : addInsurance starts");
	 * 
	 * logger.info("Method : addInsurance ends"); return
	 * insuranceRestDao.addInsurance(employee); }
	 */
	@PostMapping(value = "rest-addInsurances")
	public ResponseEntity<JsonResponse<List<InsuranceRestModel>>> addInsurance(

			@RequestBody List<InsuranceRestModel> employee) {
		logger.info("Method : addIndentDetails starts");
		logger.info("Method : addIndentDetails ends");
		return insuranceRestDao.addInsurance(employee);
	}
	
	
	/*
	 * @PostMapping(value = "rest-addInsurancesDetails") public
	 * ResponseEntity<JsonResponse<List<InsuranceRestModel>>> addInsuranceDetails(
	 * 
	 * @RequestBody List<InsuranceRestModel> insurance) {
	 * logger.info("Method : addInsuranceDetails starts");
	 * logger.info("Method : addInsuranceDetails ends"); return
	 * insuranceRestDao.addInsuranceDetails(insurance); }
	 */
	

	@PostMapping(value = "add-aditya-birla-ins-response")
	public JsonResponse<Object> addAdityaBirlaInsResponse(@RequestBody InsuranceRestModel data) {
		logger.info("Method : addAdityaBirlaInsResponse starts");

		logger.info("Method : addAdityaBirlaInsResponse ends");
		return insuranceRestDao.addAdityaBirlaInsResponse(data);
	}
	
	@GetMapping(value = "view-aditya-birla-ins-response")
	public JsonResponse<List<InsuranceRestModel>>viewAdityaBirlaInsResponse(@RequestParam String patid) {
		logger.info("Method : viewAdityaBirlaInsResponse starts");

		logger.info("Method : viewAdityaBirlaInsResponse ends");
		return insuranceRestDao.viewAdityaBirlaInsResponse(patid);
	}
	
	
	@GetMapping(value = "getInsuranceTermDetails")
	public JsonResponse<List<DropDownModel>> getInsuranceTermDetails() {
		logger.info("Method :getAllPatientInsuranceView starts");

		logger.info("Method :getAllPatientInsuranceView endss");
		return insuranceRestDao.getInsuranceTermDetails();

	}

}
