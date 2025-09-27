package nirmalya.aatithya.restmodule.bloodbank.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.bloodbank.dao.BloodBankDashboardDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientBloodBankModel;
@RestController
@RequestMapping("bloodbank/")
public class RestBloodBankDashboardController {
	Logger logger = LoggerFactory.getLogger(RestBloodBankDashboardController.class);
	
	@Autowired
	BloodBankDashboardDao bloodBankDashboardDao;
	
	
	/**
	 *
	 * @return Appointment Count
	 */
	
	
	@RequestMapping(value = "getBloodBankCount", method = { RequestMethod.GET })
	public List<RestPatientBloodBankModel> getBloodBankCount(@RequestParam String id) {

		logger.info("Method : getBloodBankCount starts");
		logger.info("Method : getBloodBankCount ends");

		return bloodBankDashboardDao.getBloodBankCountDao(id);
	}
	/**
	 * for requested patient list
	 *
	 * 
	 */
	@RequestMapping(value = "rest-viewBloodRequestPatients", method = { RequestMethod.GET })
	public  JsonResponse<List<RestPatientBloodBankModel>> viewBloodRequestPatients(@RequestParam String userid,@RequestParam String date) {
		logger.info("Method : viewBloodRequestPatients starts");
		
		logger.info("Method : viewBloodRequestPatients ends");
		return bloodBankDashboardDao.viewBloodRequestPatientsDao(userid,date);
	}
	/**
	 * to update blood bank request status
	 *
	 * 
	 */
	@RequestMapping(value = "rest-saveBloodBankStatus", method = { RequestMethod.GET })
	public JsonResponse<Object> saveBloodBankStatus(@RequestParam String orderid,  @RequestParam String status, @RequestParam String bloodbankNote) {
		logger.info("Method : saveBloodBankStatus starts");
		logger.info("Method : saveBloodBankStatus ends");
		return bloodBankDashboardDao.saveBloodBankStatusDao(orderid,status, bloodbankNote);
	}
	/*
	 * for Piechart list
	 */
	
	@RequestMapping(value = "rest-getDashBldBankPieCharts", method = { RequestMethod.GET })
	public JsonResponse<List<DropDownModel>> getDashBldBankPieChart(@RequestParam String id) {

		logger.info("Method : getDashBldBankPieChart starts");
		logger.info("Method : getDashBldBankPieChart ends");

		return bloodBankDashboardDao.getDashBldBankPieChart(id);
	}
}
