package nirmalya.aatithya.restmodule.api.controller;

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

import nirmalya.aatithya.restmodule.api.dao.AmbulanceAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIDoctorMonthlyOverviewModel;
import nirmalya.aatithya.restmodule.api.model.AmbulanceAPIModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;


@RestController
@RequestMapping(value = "api")
public class AmbulanceAPIController {
	
	@Autowired
	AmbulanceAPIDao ambulanceAPIDao;
	
	@Autowired
	EnvironmentVaribles env;


	Logger logger = LoggerFactory.getLogger(AmbulanceAPIController.class);
	
	@GetMapping(value = "/get-ambulance-orglist")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> doctorSpecialityList() {
		logger.info("Method : specialityList starts");
		
		logger.info("Method : specialityList ends");
		return ambulanceAPIDao.ambulanceOrgList();
	}
	
	@PostMapping(value = "/post-ambulance-details")
	public ResponseEntity<JsonResponse<Object>> postAmbulanceList(@RequestBody AmbulanceAPIModel data) {
		logger.info("Method : postAmbulanceList starts");
		
		logger.info("Method : postAmbulanceList ends");
		return ambulanceAPIDao.postAmbulanceList(data);
	}
	
	@GetMapping(value = "/get-patient-ambulance-details")
	public ResponseEntity<JsonResponse<List<AmbulanceAPIModel>>> getPatientAmbulanceList(@RequestParam String userid) {
		logger.info("Method : getPatientAmbulanceList starts");
		
		logger.info("Method : getPatientAmbulanceList ends");
		return ambulanceAPIDao.getPatientAmbulanceList(userid);
	}
	
	@GetMapping(value = "/get-ambulance-actionlist")
	public ResponseEntity<JsonResponse<List<AmbulanceAPIModel>>> ambulanceActionList(@RequestParam String userid,@RequestParam String status) {
		logger.info("Method : ambulanceActionList starts");
		
		logger.info("Method : ambulanceActionList ends");
		return ambulanceAPIDao.ambulanceActionList(userid,status);
	}
	
	@GetMapping(value = "/change-ambulance-status")
	public ResponseEntity<JsonResponse<Object>> changeAmbulanceStatus(@RequestParam String orderid,@RequestParam String status) {
		logger.info("Method : changeAmbulanceStatus starts");
		
		logger.info("Method : changeAmbulanceStatus ends");
		return ambulanceAPIDao.changeAmbulanceStatus(orderid,status);
	}
	
	@GetMapping(value = "/get-ambulance-month-overviewlist")
	public ResponseEntity<JsonResponse<APIDoctorMonthlyOverviewModel>> getAmbulanceMyMonthlyOverviewList(
			@RequestParam String ambid,@RequestParam String fromdate,@RequestParam String todate) {
		logger.info("Method : getPharmacyMyMonthlyOverviewList starts");

		logger.info("Method : getPharmacyMyMonthlyOverviewList ends");
		return ambulanceAPIDao.getAmbulanceMyMonthlyOverviewListDao(ambid,fromdate,todate);
	}
	
	@GetMapping(value = "/get-ambulance-overviewlist-bystatus")
	public ResponseEntity<JsonResponse<List<APIDoctorMonthlyOverviewModel>>> getAmbulanceMonthlyOverviewByStatus(@RequestParam String ambid,@RequestParam String status,@RequestParam String frmdt,@RequestParam String todt) {
		logger.info("Method : getAmbulanceMonthlyOverviewByStatus starts");
		
		logger.info("Method : getAmbulanceMonthlyOverviewByStatus ends");
		return ambulanceAPIDao.getAmbulanceMonthlyOverviewByStatusDao(ambid,status,frmdt,todt);
	}

}
