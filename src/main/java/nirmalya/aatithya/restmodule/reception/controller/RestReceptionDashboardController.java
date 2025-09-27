package nirmalya.aatithya.restmodule.reception.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.doctor.model.RestPatientDetailDoctorDashBoardModel;
import nirmalya.aatithya.restmodule.lab.dao.HealthScreeningRestDao;
import nirmalya.aatithya.restmodule.lab.model.HealthScreeningRestModel;
import nirmalya.aatithya.restmodule.reception.dao.ReceptionDashboardDao;
import nirmalya.aatithya.restmodule.reception.model.RestReceptionDashboardModel;

@RestController
@RequestMapping("reception")
public class RestReceptionDashboardController {

Logger logger = LoggerFactory.getLogger(RestReceptionDashboardController.class);
	
	
	@Autowired
	ReceptionDashboardDao receptionDashboardDao;

	/**
	 *
	 * @return Appointment Count
	 */
	
	
	@RequestMapping(value = "rest-receptionCount", method = { RequestMethod.GET })
	public List<RestReceptionDashboardModel> receptionCount(@RequestParam String id) {

		logger.info("Method : receptionCount starts");
		logger.info("Method : receptionCount ends");

		return receptionDashboardDao.receptionCount(id);
	}
	
	/*
	 * for Action list
	 */
	@RequestMapping(value = "getactionType", method = { RequestMethod.GET })
	public List<DropDownModel> getactionType() {
		logger.info("Method : getactionType starts");
		
		logger.info("Method : getactionType ends");

		return receptionDashboardDao.getactionType();
	}
	/*
	 * for today,tomorrow date
	 */
	@RequestMapping(value = "getTomorrowDate", method = { RequestMethod.GET })
	public  JsonResponse<List<RestReceptionDashboardModel>> getTomorrowDate(@RequestParam String userid, @RequestParam String date) {
		logger.info("Method : getTomorrowDate starts");

		logger.info("Method : getTomorrowDate ends");
		return receptionDashboardDao.getTomorrowDate(userid,date);
	}
	
	/*
	 * for Pateint list
	 */
	@RequestMapping(value = "getPatientDetailsbyid", method = { RequestMethod.GET })
	public JsonResponse<List<RestReceptionDashboardModel>> getPatient(@RequestParam String id) {
		logger.info("Method : getPatient starts");

		logger.info("Method : getPatient ends");
		return receptionDashboardDao.getPatient(id);
	}
	/*
	 * reception dashboard update patient appointment
	 */
	@PostMapping(value = "getPatientDetails")
	public JsonResponse<Object> getpatientDetailsById(@RequestBody DropDownModel  dropdownmodel
			) {
		logger.info("Method : getpatientDetailsById starts");
		
		logger.info("Method : getpatientDetailsById ends");
		return receptionDashboardDao.getpatientDetailsById(dropdownmodel);
	}
	/*
	 * for Piechart list
	 */
	
	@RequestMapping(value = "rest-getReceptionPieCharts", method = { RequestMethod.GET })
	public JsonResponse<List<DropDownModel>> getReceptionPieCharts(@RequestParam String id) {

		logger.info("Method : getReceptionPieCharts starts");
		logger.info("Method : getReceptionPieCharts ends");

		return receptionDashboardDao.getReceptionPieCharts(id);
	}
}
