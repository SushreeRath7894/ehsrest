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

import nirmalya.aatithya.restmodule.api.model.APIAiplNadiModel;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.RestLabTestReportDao;
import nirmalya.aatithya.restmodule.patient.model.RestLabTestReportModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestModel;

@RestController
@RequestMapping(value = "user/")
public class RestLabTestReportController {
Logger logger = LoggerFactory.getLogger(RestLabTestReportController.class);
	
	@Autowired
	RestLabTestReportDao labtestreportDao;
	

	
	//PDF

	@GetMapping(value="getpatienttestdetails")
	public JsonResponse<List<RestLabTestReportModel>> getPatientTestDetails(@RequestParam String id){
		logger.info("Method : getPatientTestDetails starts");
		
		logger.info("Method : getPatientTestDetails ends");
		return labtestreportDao.getPatientDetailsTest(id);
	}
	@GetMapping(value="rest-getTestTetailss")
	public JsonResponse<List<RestLabTestReportModel>> getTestTetailss(@RequestParam String id,@RequestParam String id2){
		logger.info("Method : getTestTetailss starts");
		
		logger.info("Method : getTestTetailss ends");
		return labtestreportDao.getTestTetailssDao(id,id2);
	}
	
	@GetMapping(value = "rest-getTestNadi")
	public JsonResponse<APIAiplNadiModel> getNadiDetails(@RequestParam String id,
			@RequestParam String id2) {
		logger.info("Method : getNadiDetails starts");
		
		System.out.println("@@@@@"+id);
		System.out.println("@@@@@"+id2);

		logger.info("Method : getNadiDetails ends");
		return labtestreportDao.getNadiDetails(id, id2);
	}
	
	@GetMapping(value = "rest-getSpiroTetailss")
	public  ResponseEntity<JsonResponse<List<SpiroTestModel>>> getTestReportSpiro(@RequestParam String id) {
		logger.info("Method : getTestReportSpiro starts");

		System.out.println("@@@@@"+id);
		
		logger.info("Method : getTestReportSpiro ends");
		return labtestreportDao.getTestReportSpiro(id);
	}
	@GetMapping(value = "rest-getBRScanreport")
	public  ResponseEntity<JsonResponse<List<SpiroTestModel>>> getBRScanreport(@RequestParam String id) {
		logger.info("Method : getBRScanreport starts");

		System.out.println("@@@@@"+id);
		
		logger.info("Method : getBRScanreport ends");
		return labtestreportDao.getBRScanreport(id);
	}

}
