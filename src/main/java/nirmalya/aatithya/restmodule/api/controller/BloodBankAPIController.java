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

import nirmalya.aatithya.restmodule.api.dao.BloodBankAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIDoctorMonthlyOverviewModel;
import nirmalya.aatithya.restmodule.api.model.BloodBankAPIModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "api")
public class BloodBankAPIController {
	@Autowired
	BloodBankAPIDao bloodBankAPIDao;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(BloodBankAPIController.class);

	@GetMapping(value = "/get-bloodbank-orglist")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> bloodbankList() {
		logger.info("Method : bloodbankList starts");

		logger.info("Method : bloodbankList ends");
		return bloodBankAPIDao.bloodbankOrgList();
	}

	@PostMapping(value = "/post-bloodbank-details")
	public ResponseEntity<JsonResponse<Object>> postBloodbankList(@RequestBody BloodBankAPIModel data) {
		logger.info("Method : postBloodbankList starts");

		logger.info("Method : postBloodbankList ends");
		return bloodBankAPIDao.postBloodbankList(data);
	}

	@GetMapping(value = "/get-patient-bldbank-details")
	public ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> getPatientBloodBankList(@RequestParam String userid) {
		logger.info("Method : getPatientBloodBankList starts");

		logger.info("Method : getPatientBloodBankList ends");
		return bloodBankAPIDao.getPatientBloodBankList(userid);
	}

	@GetMapping(value = "/get-bloodbank-actionlist")
	public ResponseEntity<JsonResponse<List<BloodBankAPIModel>>> bloodbankActionList(@RequestParam String userid,
			@RequestParam String status) {
		logger.info("Method : bloodbankActionList starts");

		logger.info("Method : bloodbankActionList ends");
		return bloodBankAPIDao.bloodbankActionList(userid, status);
	}

	@GetMapping(value = "/change-bloodbank-status")
	public ResponseEntity<JsonResponse<Object>> changeBloodbankStatus(@RequestParam String orderid,
			@RequestParam String status) {
		logger.info("Method : changeBloodbankStatus starts");

		logger.info("Method : changeBloodbankStatus ends");
		return bloodBankAPIDao.changeBloodbankStatus(orderid, status);
	}

	@GetMapping(value = "/get-bldbnk-month-overviewlist")
	public ResponseEntity<JsonResponse<APIDoctorMonthlyOverviewModel>> getBldbnkMyMonthlyOverviewList(
			@RequestParam String bldbnkid,@RequestParam String fromdate,@RequestParam String todate) {
		logger.info("Method : getBldbnkMyMonthlyOverviewList starts");

		logger.info("Method : getBldbnkMyMonthlyOverviewList ends");
		return bloodBankAPIDao.getBldbnkMyMonthlyOverviewListDao(bldbnkid,fromdate,todate);
	}

	@GetMapping(value = "/get-bldbnk-overviewlist-bystatus")
	public ResponseEntity<JsonResponse<List<APIDoctorMonthlyOverviewModel>>> getbldbnkMonthlyOverviewByStatus(
			@RequestParam String bldbnkid, @RequestParam String status, @RequestParam String frmdt,
			@RequestParam String todt) {
		logger.info("Method : getbldbnkMonthlyOverviewByStatus starts");

		logger.info("Method : getbldbnkMonthlyOverviewByStatus ends");
		return bloodBankAPIDao.getbldbnkMonthlyOverviewByStatusDao(bldbnkid, status, frmdt, todt);
	}

}
