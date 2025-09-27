package nirmalya.aatithya.restmodule.vlelab.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.model.RestTestReportModel;
import nirmalya.aatithya.restmodule.patient.model.RestLabTestReportModel;
import nirmalya.aatithya.restmodule.vlelab.dao.RestVleLabTestReportDao;

@RestController
@RequestMapping(value = { "vlelab/" })
public class RestVleLabTestReportController {
	Logger logger = LoggerFactory.getLogger(RestVleLabTestReportController.class);

	@Autowired
	RestVleLabTestReportDao restVleLabTestReportDao;
	
	@GetMapping(value="rest-getLabTestReport-vlelab")
	public JsonResponse<List<RestTestReportModel>> viewLabTestReport(@RequestParam String id,@RequestParam Integer pageno){
		logger.info("Method : viewLabTestReport starts"+id);
		
		logger.info("Method : viewLabTestReport ends");
		return restVleLabTestReportDao.viewLabTestReportDao(id,pageno);
	}
	
	
	
	  @GetMapping(value = "rest-veiwSearchPatient-vlelab")
	  public List<RestTestReportModel>veiwSearchPatientVlelab(@RequestParam String id,@RequestParam Integer pageno,@RequestParam String searchValue) {
		  logger.info("Method : veiwSearchPatientVlelab starts");
		  logger.info("Method : veiwSearchPatientVlelab starts");
		  return restVleLabTestReportDao.veiwSearchPatientVlelab(id,pageno,searchValue);
	  }
	  
	  /**
		 * update Status
		 *
		 */

		@RequestMapping(value = "/update-sms-status-vlelab", method = { RequestMethod.GET })
		public JsonResponse<Object>updateSmsStatusVlelab(@RequestParam String id,
				@RequestParam String date, @RequestParam String status) {
			logger.info("Method : updateSmsStatusVlelab starts");

			logger.info("Method : updateSmsStatusVlelab ends");
			return restVleLabTestReportDao.updateSmsStatusVlelab(id,date,status);
		}
	//get nadi date
		
		
		@GetMapping(value = "rest-getnadidateList")
		public JsonResponse<List<DropDownModel>> getnadidateList(@RequestParam String id) {
			logger.info("Method : getnadidateList starts");

			logger.info("Method : getnadidateList ends");
			return restVleLabTestReportDao.getnadidateListDao(id);
		}
}
