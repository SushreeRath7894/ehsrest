package nirmalya.aatithya.restmodule.api.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.dao.ReceptionistAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIShareAppointmentModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentListModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "api")
public class ReceptionistAPIController {
	
	@Autowired
	ReceptionistAPIDao receptionistAPIDao;
	
	Logger logger = LoggerFactory.getLogger(ReceptionistAPIController.class);
	
	@GetMapping(value = "/view-receptionist-appointment-list")
	public ResponseEntity<JsonResponse<List<AppointmentListModel>>> viewReceptionistAppointmentList(@RequestParam String userid,@RequestParam String date, @RequestParam String status) {
		logger.info("Method : viewReceptionistAppointmentList starts");
		 
		logger.info("Method : viewReceptionistAppointmentList ends");
		return receptionistAPIDao.viewReceptionistAppointmentList(userid,date,status);
	}
	
	@GetMapping(value = "/get-referred-user-list-api")
	public ResponseEntity<JsonResponse<List<APIShareAppointmentModel>>> getReferredUserList(@RequestParam String userid) {
		logger.info("Method : getReferredUserList starts");
		
		logger.info("Method : getReferredUserList ends");
		return receptionistAPIDao.getReferredUserList(userid);
	}
	
}
