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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.LiveStreamingDao;
import nirmalya.aatithya.restmodule.patient.model.RestLiveStreamingModel;

@RestController
@RequestMapping("user/")
public class RestLiveStreamingController {
	@Autowired
	LiveStreamingDao liveStreamingDao;

	Logger logger = LoggerFactory.getLogger(RestLiveStreamingController.class);

	
	
	@PostMapping(value = "/rest-addLiveStreamingData")
	public JsonResponse<Object> saveLiveStreamingData(@RequestBody RestLiveStreamingModel employee) {
		logger.info("Method : saveLiveStreamingData starts"+employee);

		logger.info("Method : saveLiveStreamingData ends");
		return liveStreamingDao.saveLiveStreamingDataDao(employee);
	}
	
	/*
	 * For view 
	 */
	@GetMapping(value = "/rest-getLiveStreamingData")
	public JsonResponse<List<RestLiveStreamingModel>> getLiveStreamingData(@RequestParam String id) {
		logger.info("Method :getLiveStreamingData starts"+id);
		
		
		logger.info("Method :getLiveStreamingData endss");
		return liveStreamingDao.getLiveStreamingData(id);
		
	}
	/*
	 * For edit 
	 */
	@GetMapping(value = "/rest-editLiveStreamingData")
	public JsonResponse<List<RestLiveStreamingModel>> editLiveStreamingData(@RequestParam String userId, @RequestParam String id) {
		logger.info("Method :editLiveStreamingData starts"+id+" @@@@ "+userId);
		
		
		logger.info("Method :editLiveStreamingData endss");
		return liveStreamingDao.editLiveStreamingData(userId,id);
		
	}
	
	/* 
	 * type dropdown 
	 */
	
	@GetMapping(value = "/rest-getcontentList")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getcontentList() {
		logger.info("Method : getcontentList starts");

		logger.info("Method : getcontentList ends");
		return liveStreamingDao.getcontentList();
	}
}
