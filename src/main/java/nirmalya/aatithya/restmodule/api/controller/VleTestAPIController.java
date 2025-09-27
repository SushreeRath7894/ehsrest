package nirmalya.aatithya.restmodule.api.controller;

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

import nirmalya.aatithya.restmodule.api.dao.AdminDaoAPI;
import nirmalya.aatithya.restmodule.api.dao.PharmacyRestAPIDao;
import nirmalya.aatithya.restmodule.api.dao.VleTestAPIDao;
import nirmalya.aatithya.restmodule.api.model.APIAdminModel;
import nirmalya.aatithya.restmodule.api.model.APIOrganizationModel;
import nirmalya.aatithya.restmodule.api.model.APIPharmacyOrderModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentModel;
import nirmalya.aatithya.restmodule.api.model.MedicalDataUploadModel;
import nirmalya.aatithya.restmodule.api.model.TestModel;
import nirmalya.aatithya.restmodule.api.model.VleTestAPIModel;
import nirmalya.aatithya.restmodule.api.model.VleTestNameDocumentModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;
import nirmalya.aatithya.restmodule.util.DocumentUpload;

@RestController
@RequestMapping(value = "api")
public class VleTestAPIController {

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	DocumentUpload documentUpload;
	
	@Autowired
	VleTestAPIDao vleTestAPIDao;
	
	Logger logger = LoggerFactory.getLogger(VleTestAPIController.class);

	/*
	 * @GetMapping(value = "/view-vle-vender-testlist") public
	 * ResponseEntity<JsonResponse<List<VleTestAPIModel>>> viewVleVenderTestList(
	 * 
	 * @RequestParam String bookingId,@RequestParam String venderId) {
	 * logger.info("Method : viewVleVenderTestList starts");
	 * 
	 * logger.info("Method : viewVleVenderTestList ends"); return
	 * vleTestAPIDao.viewVleVenderTestListDao(bookingId, venderId); }
	 */
	 
	@GetMapping(value = "view-vle-vender-testlist")
	public JsonResponse<List<VleTestAPIModel>> viewVleVenderTestList(@RequestParam String patientId,@RequestParam String date,
			@RequestParam String time) {
		logger.info("Method : viewVleVenderTestList starts");

		logger.info("Method : viewVleVenderTestList ends");

		return vleTestAPIDao.viewVleVenderTestListDao(patientId,date,time);
	}
	
	//lab patient list

	@GetMapping(value = "rest-getAllLabRegdListView")
	public JsonResponse<List<VleTestAPIModel>> getAllLabRegdListView(@RequestParam String id) {
		logger.info("Method :getAllLabRegdListView starts");
		
		
		logger.info("Method :getAllLabRegdListView endss");
		return vleTestAPIDao.getAllLabRegdListViewDao(id);
		
	}
	
	@GetMapping(value = "rest-getAllLabMedtelTests")
	public JsonResponse<List<DropDownModel>> getAllLabMedtelTests(@RequestParam String id,@RequestParam String date,@RequestParam String time) {
		logger.info("Method :getAllLabMedtelTests starts");
		
		
		logger.info("Method :getAllLabMedtelTests endss");
		return vleTestAPIDao.getAllLabMedtelTestsDao(id,date,time);
		
	}
	

	@GetMapping(value = "rest-getAllvlelabDateTimeLists")
	public JsonResponse<List<DropDownModel>> getAllvlelabDateTimeLists(@RequestParam String id,@RequestParam String idd) {
		logger.info("Method :getAllvlelabDateTimeLists starts");
		
		
		logger.info("Method :getAllvlelabDateTimeLists endss");
		return vleTestAPIDao.getAllvlelabDateTimeListsDao(id,idd);
		
	}
	
	//postApi for test name document upload

	public String saveAllMedicalDocuments(byte[] imageBytes, String ext, String pId, String filetype) {
		logger.info("Method : saveAllMedicalDocuments starts");

		String imageName = null;

		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				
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

	@PostMapping(value = "post-testname-document-upload", headers = "content-type=multipart/*", consumes = {
			"application/*" })
	public ResponseEntity<JsonResponse<Object>> posttestnamedocumentupload(VleTestNameDocumentModel medicalDataUploadModel) {
		logger.info("Method : posttestnamedocumentupload starts");

		MultipartFile x = medicalDataUploadModel.getMultipleFile();
		String fileName = null;
		if (x != null) {
			byte[] bytes = null;
			try {
				bytes = x.getBytes();
			} catch (IOException e) {
				e.printStackTrace();
			}
			fileName = saveAllMedicalDocuments(bytes, medicalDataUploadModel.getExtension(),
					medicalDataUploadModel.getPatientId(), medicalDataUploadModel.getFileType());
		}
		medicalDataUploadModel.setFileName(fileName);

		logger.info("Method : posttestnamedocumentupload ends");
		return vleTestAPIDao.posttestnamedocumentupload(medicalDataUploadModel);
	}
	
	@GetMapping(value = "view-vlelabAppointmentlist")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> vlelabAppointmentlist(@RequestParam String labid) {
		logger.info("Method : vlelabAppointmentlist starts");

		logger.info("Method : vlelabAppointmentlist ends");
		return vleTestAPIDao.vlelabAppointmentlistDao(labid);
	}
	
	//Post api for birla 
	
	@PostMapping(value = "rest-addstatusbirla")
	public JsonResponse<Object>addstatusbirla
	(@RequestBody VleTestAPIModel vleTestAPIModel) {
		logger.info("Method :addstatusbirla starts");
		
		System.out.println(vleTestAPIModel);
		logger.info("Method :addstatusbirla endss");
		return vleTestAPIDao.addstatusbirlaDao(vleTestAPIModel);
	}
	
	//update height weight 
	

	/** Change Appointment Status- Screening Test **/
	/*
	 * @PostMapping(value = "/post-updateheightweight") public
	 * ResponseEntity<JsonResponse<Object>> updateheightweight(@RequestBody
	 * VleTestAPIModel data) { logger.info("Method : updateheightweight starts");
	 * 
	 * logger.info("Method : updateheightweight ends"); return
	 * vleTestAPIDao.updateheightweightDao(data); }
	 */
}
