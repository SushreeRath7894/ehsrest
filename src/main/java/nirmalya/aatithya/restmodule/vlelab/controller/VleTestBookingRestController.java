package nirmalya.aatithya.restmodule.vlelab.controller;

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

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vle.model.RestVleDashboardModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vlelab.dao.VleTestBookinhDao;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;
@RestController
@RequestMapping("vlelab/")
public class VleTestBookingRestController {

	Logger logger = LoggerFactory.getLogger(VleTestBookingRestController.class);

	@Autowired

	VleTestBookinhDao vleTestBookinhDao;

	//view regd list 
	
	@GetMapping(value = "rest-getAllRegdListView")
	public JsonResponse<List<RestVleTestBookingModel>> getAllRegdListView(@RequestParam String id) {
		logger.info("Method :getAllRegdListView starts");
		
		
		logger.info("Method :getAllRegdListView endss");
		return vleTestBookinhDao.getAllRegdListViewDao(id);
		
	}
	//view package list
	@GetMapping(value = "rest-getPackageTestWiseList")
	public JsonResponse<List<RestVleTestBookingModel>> getPackageTestWiseList(@RequestParam String id) {
		logger.info("Method :getPackageTestWiseList starts");
		
		
		logger.info("Method :getPackageTestWiseList endss");
		return vleTestBookinhDao.getPackageTestWiseListDao(id);
		
	}
	//view booking test
	@GetMapping(value = "rest-getAllTestsList")
	public JsonResponse<List<RestVleTestBookingModel>> getAllTestsList(@RequestParam String id) {
		logger.info("Method :getAllTestsList starts");
		
		
		logger.info("Method :getAllTestsList endss");
		return vleTestBookinhDao.getAllTestsListDao(id);
		
	}
	
	//Add Test
	
	
	@PostMapping(value = "rest-addBookingTestVle")
	public JsonResponse<Object>addBookingTestVle
	(@RequestBody RestVleTestBookingModel restVleTestBookingModel) {
		logger.info("Method :addBookingTestVle starts");
		
		System.out.println(restVleTestBookingModel);
		logger.info("Method :addBookingTestVle endss");
		return vleTestBookinhDao.addBookingTestVleDao(restVleTestBookingModel);
	}
	

	@GetMapping(value = "rest-getAllTestWiseList")
	public JsonResponse<List<RestVleTestBookingModel>> getReportType(@RequestParam String id ,@RequestParam String pakId) {
		logger.info("Method : getAllTestWiseList starts");
		System.out.println(id);
		logger.info("Method : getAllTestWiseList ends");
		return vleTestBookinhDao.getAllTestWiseListDao(id,pakId);
	}
	// EDIT Scheme
	
	
	@RequestMapping(value = "rest-getPrice", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<DropDownModel>> getPrice(@RequestParam String id) {
		logger.info("Method : getPrice rest starts");

		logger.info("Method :getPrice rest ends");
		return vleTestBookinhDao.getPrice(id);
	}
	
	
	
	@GetMapping(value = "checktestname-vlelab")
	public JsonResponse<List<DropDownModel>> checktestname(@RequestParam String packList,
			@RequestParam String testList) {
		logger.info("Method : checktestname starts");

		logger.info("Method : checktestname ends");

		return vleTestBookinhDao.checktestnameDao(packList,testList);
	}
	
}
