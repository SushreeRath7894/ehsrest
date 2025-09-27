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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.patient.dao.RestPatientMedicalDataUploadDao;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDocumentModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicalUploadModel;
import nirmalya.aatithya.restmodule.procurment.model.InventoryGRNModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
@RestController
@RequestMapping(value = "user/")
public class RestPatientMedicalDataUploadController {

	Logger logger = LoggerFactory.getLogger(RestPatientMedicalDataUploadController.class);

	@Autowired
	RestPatientMedicalDataUploadDao restPatientMedicalDataUploadDao;



	
	
	
	/*
	 * Add Document Upload
	 */
	@PostMapping(value = "rest-addPatientDataUpload")
	public ResponseEntity<JsonResponse<List<RestPatientMedicalUploadModel>>> restaddPatientDataUpload(
			@RequestBody List<RestPatientMedicalUploadModel> patientMedicalUploadModel) {
		logger.info("Method : addPatientDataUpload starts");
		logger.info("Method : addPatientDataUpload ends");
		return restPatientMedicalDataUploadDao.restaddPatientDataUpload(patientMedicalUploadModel);
	}
	
	/**
	 * Get mapping for edit/view
	 */

	@GetMapping(value = "rest-patientMedicalview")
	public JsonResponse<List<RestPatientMedicalUploadModel>> patientMedicalview(@RequestParam String id,@RequestParam String type) {
		logger.info("Method : patientMedicalview starts");

		logger.info("Method : patientMedicalview endss");
		return restPatientMedicalDataUploadDao.patientMedicalview(id,type);
	}
	 
}


