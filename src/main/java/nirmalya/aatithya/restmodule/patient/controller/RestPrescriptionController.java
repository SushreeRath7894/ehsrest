package nirmalya.aatithya.restmodule.patient.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.model.APIMedicineReminder;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.PatientMedicationDao;
import nirmalya.aatithya.restmodule.patient.dao.RestPrescriptionDao;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicationModel;
import nirmalya.aatithya.restmodule.patient.model.RestPrescriptionModel;

@RestController
@RequestMapping(value = { "user/" })
public class RestPrescriptionController {
	Logger logger = LoggerFactory.getLogger(RestPatientMedicationController.class);

	@Autowired
	RestPrescriptionDao prescriptionDao;
	
	/*
	 * view current prescription doctor list
	 */

	
	
	@GetMapping(value= "rest-viewCurrentPrescription")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewMedicineReminderList(@RequestParam String uid,@RequestParam String id,@RequestParam String date,@RequestParam String appno) {
		logger.info("Method : viewPrescriptionDrDetails starts");
		
		logger.info("Method : viewPrescriptionDrDetails ends");
		return prescriptionDao.viewPrescriptionDrDetailsDao(uid,id,date,appno);
	}
	
	
	/*
	 * view current prescription medicine list
	 */

	@GetMapping(value = "rest-viewCurrentPrescriptionMedList")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewPrescriptionMedicineDetails(@RequestParam String uid,
			@RequestParam String id,@RequestParam String date,@RequestParam String appno) {
		logger.info("Method : viewPrescriptionMedicineDetails starts");

		logger.info("Method : viewPrescriptionMedicineDetails ends");

		return prescriptionDao.viewPrescriptionMedicineDetails(uid,id,date,appno);
	}
	/*
	 * view current prescription test list
	 */

	@GetMapping(value = "rest-viewCurrentPrescriptionTestList")
	public ResponseEntity<JsonResponse<List<RestPrescriptionModel>>> viewPrescriptionTestDetails(@RequestParam String uid,
			@RequestParam String id,@RequestParam String date,@RequestParam String appno) {
		logger.info("Method : viewPrescriptionTestDetails starts");

		logger.info("Method : viewPrescriptionTestDetails ends");

		return prescriptionDao.viewPrescriptionTestDetails(uid,id,date, appno);
	}
}
