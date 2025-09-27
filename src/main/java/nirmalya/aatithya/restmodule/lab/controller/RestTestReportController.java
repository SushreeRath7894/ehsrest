package nirmalya.aatithya.restmodule.lab.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.lab.dao.RestTestReportDao;
import nirmalya.aatithya.restmodule.lab.model.RestTestReportModel;

@RestController
@RequestMapping(value = { "lab/" })
public class RestTestReportController {
	Logger logger = LoggerFactory.getLogger(RestTestReportController.class);

	@Autowired
	RestTestReportDao restTestReportDao;

	/*
	 * for test group
	 */

	@RequestMapping(value = "testGroupNameTypeLists", method = { RequestMethod.GET })
	public List<DropDownModel> testGroupNameType() {
		logger.info("Method : testGroupNameType starts");

		logger.info("Method : testGroupName ends");
		return restTestReportDao.testGroupNameTypeLists();
	}
	
	/*
	 * for test group Machine Type 
	 */

	@RequestMapping(value = "testGroupNameMachineTypeLists", method = { RequestMethod.GET })
	public List<DropDownModel> testGroupNameMachineType() {
		logger.info("Method : testGroupNameMachineType starts");

		logger.info("Method : testGroupNameMachineType ends");
		return restTestReportDao.testGroupNameMachineTypeLists();
	}
	
	/*
	 * Machine Type List 
	 */

	@RequestMapping(value = "machineTypeList", method = { RequestMethod.GET })
	public List<DropDownModel> machineTypeList() {
		logger.info("Method : machineTypeList starts");

		logger.info("Method : machineTypeList ends");
		return restTestReportDao.machineTypeListDao();
	}
	
	/*
	 *  Test Report Details
	 */

	@GetMapping(value = "rest-getReportType")
	public JsonResponse<List<RestTestReportModel>> getReportType(@RequestParam String id ,@RequestParam String mType) {
		logger.info("Method : getReportType starts");
		System.out.println(id);
		logger.info("Method : getReportType ends");
		return restTestReportDao.getReportTypeDao(id,mType);
	}
	// add Test Report

	@PostMapping(value = "rest-addLabTestReport")
	public JsonResponse<List<RestTestReportModel>> addLabTestReport(
			@RequestBody List<RestTestReportModel> testReport) {
		logger.info("Method : addLabTestReport starts");

		logger.info("Method : addLabTestReport ends");
		return restTestReportDao.addLabTestReportDao(testReport);
	}
	// view Test Report
	/*
	 * @GetMapping(value="rest-viewLabTestReportApprove") public
	 * JsonResponse<List<RestTestReportModel>>
	 * viewLabTestReportApprove(@RequestParam String id,@RequestParam Integer
	 * pageno){ logger.info("Method : viewLabTestReportApprove starts");
	 * 
	 * logger.info("Method : viewLabTestReportApprove ends"); return
	 * restTestReportDao.viewLabTestReportApproveDao(id,pageno); }
	 */
		
		@GetMapping(value="rest-viewLabTestReport")
		public JsonResponse<List<RestTestReportModel>> viewLabTestReport(@RequestParam String id,@RequestParam Integer pageno){
			logger.info("Method : viewLabTestReport starts");
			
			logger.info("Method : viewLabTestReport ends");
			return restTestReportDao.viewLabTestReportDao(id,pageno);
		}
	/**
	 * update Status
	 *
	 */

	@RequestMapping(value = "/update-sms-status", method = { RequestMethod.GET })
	public JsonResponse<Object>updateSmsStatus(@RequestParam String id,
			@RequestParam String date, @RequestParam String status) {
		logger.info("Method : updateSmsStatus starts");

		logger.info("Method : updateSmsStatus ends");
		return restTestReportDao.updateSmsStatusDao(id,date,status);
	}
	  /************************************** Rest start function for agGrid to get search patient list *****************************/
	  @GetMapping(value = "rest-veiwSearchPatient")
	  public List<RestTestReportModel>veiwSearchPatient(@RequestParam String id,@RequestParam Integer pageno,@RequestParam String searchValue) {
		  logger.info("Method : veiwSearchPatient starts");
		  logger.info("Method : veiwSearchPatient starts");
		  return restTestReportDao.veiwSearchPatientDao(id,pageno,searchValue);
	  }
	  
	  
	 /*
	  * Machine Type List wise groupname 
	  */
	  
	  @GetMapping(value = "rest-getMachineTypeLists")
		public JsonResponse<List<DropDownModel>> getMachineTypeLists(@RequestParam String id) {
			logger.info("Method : getMachineTypeLists starts");

			logger.info("Method : getMachineTypeLists ends");
			return restTestReportDao.getMachineTypeListsDao(id);
		}
}
