package nirmalya.aatithya.restmodule.patient.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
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
import org.springframework.web.multipart.MultipartFile;


import nirmalya.aatithya.restmodule.api.model.MedicalDataUploadModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.HealthTipsDao;
import nirmalya.aatithya.restmodule.patient.dao.LiveStreamingDao;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.patient.model.RestLiveStreamingModel;

@RestController
@RequestMapping("user/")
public class RestHealthTipsController {
	@Autowired
	HealthTipsDao healthTipsDao;
	@Autowired
	EnvironmentVaribles env;
	
	Logger logger = LoggerFactory.getLogger(RestLiveStreamingController.class);
	
	@PostMapping(value = "/rest-addHealthTips")
	public JsonResponse<Object> addHealthTips(@RequestBody RestHealthTipsModel employee) {
		logger.info("Method : addHealthTips starts"+employee);

		logger.info("Method : addHealthTips ends");
		return healthTipsDao.addHealthTips(employee);
	}
	/*
	 * For view 
	 */
	@GetMapping(value = "/rest-getHealthTipsData")
	public JsonResponse<List<RestHealthTipsModel>> getHealthTipsData() {
		logger.info("Method :getHealthTipsData starts");
		
		
		logger.info("Method :getHealthTipsData endss");
		return healthTipsDao.getHealthTipsData();
		
	}
	/*
	 * For edit 
	 */
	@GetMapping(value = "/rest-editHealthTipsData")
	public JsonResponse<List<RestHealthTipsModel>> editHealthTipsData(@RequestParam String id) {
		logger.info("Method :editHealthTipsData starts"+id);
		
		
		logger.info("Method :editLiveStreamingData endss");
		return healthTipsDao.editHealthTipsData(id);
		
	}

	/*
	 * for language filter
	 */
	 @GetMapping(value = "/rest-getHealthTipsDataFilterLang")
		public JsonResponse<List<RestHealthTipsModel>> getHealthTipsDataFilterLang(String id) {
			logger.info("Method :getHealthTipsDataFilterLang starts");
			
			
			logger.info("Method :getHealthTipsDataFilterLang endss");
			return healthTipsDao.getHealthTipsDataFilterLang(id);
			
		}
	//////MyAlbumData////////////
	
	/*
	 * @PostMapping(value = "/rest-addMyAlbumData") public JsonResponse<Object>
	 * addMyAlbumData(@RequestBody RestHealthTipsModel employee) {
	 * logger.info("Method : addMyAlbumData starts"+employee);
	 * 
	 * logger.info("Method : addMyAlbumData ends"); return
	 * healthTipsDao.addMyAlbumData(employee); }
	 */
	@PostMapping(value = "/rest-addMyAlbumData", headers = "content-type=multipart/*", consumes = {
	"application/*" })
	public ResponseEntity<JsonResponse<Object>> addMyAlbumData(MedicalDataUploadModel medicalDataUploadModel) {
	logger.info("Method : addMyAlbumData starts "+ medicalDataUploadModel.getMulFile());
	
	MultipartFile x = medicalDataUploadModel.getMulFile();
	logger.info("file "+ medicalDataUploadModel.getMulFile().getSize());
	String fileName = null;
	if (x != null) {
		byte[] bytes = null;
		try {
			bytes = x.getBytes();
		} catch (IOException e) {
			e.printStackTrace();
		}
		fileName = saveAllMedicalDocuments(bytes, medicalDataUploadModel.getExtension(),
				medicalDataUploadModel.getUserid(), medicalDataUploadModel.getFiletype());
	}
	medicalDataUploadModel.setFileName(fileName);
	logger.info("file"+fileName);
	
	logger.info("Method : addMyAlbumData ends");
	return healthTipsDao.addMyAlbumData(medicalDataUploadModel);
	}
	
	/*
	 * For view 
	 */
	@GetMapping(value = "/rest-getMyAlbumData")
	public JsonResponse<List<MedicalDataUploadModel>> getMyAlbumData(@RequestParam String type, @RequestParam String  id) {
		logger.info("Method :getMyAlbumData starts");
		
		
		logger.info("Method :getMyAlbumData endss");
		return healthTipsDao.getMyAlbumData(type,id);
		
	}
	// Medical data upload image function
		public String saveAllMedicalDocuments(byte[] imageBytes, String ext, String pId, String filetype) {
			logger.info("Method : saveAllMedicalDocuments starts");

			String imageName = null;
			 filetype = "image";
					

			try {

				if (imageBytes != null) {
					long nowTime = new Date().getTime();
					
					if(filetype.equals("vdo")) {
						ext = "mp4";
					}
					
					if (ext.contentEquals("jpeg")) {
						imageName = pId + "_" + nowTime + ".jpg";
					} else {
						imageName = pId + "_" + nowTime + "." + ext;
					}
				}

				Path path = Paths.get(env.getDocumentUpload() + imageName);
				if (imageBytes != null) {
					if (pId != null && pId != "") {
						Files.write(path, imageBytes);
					}
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			logger.info("Method : saveAllMedicalDocuments ends");
			return imageName;
		}

}
