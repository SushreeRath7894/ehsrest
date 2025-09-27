package nirmalya.aatithya.restmodule.syndicate.controller;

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
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorDocumentUpload;
import nirmalya.aatithya.restmodule.doctor.model.RestDoctorProfileModel;
import nirmalya.aatithya.restmodule.syndicate.controller.RestSyndicateProfileController;
import nirmalya.aatithya.restmodule.syndicate.dao.RestSyndicateDao;

@RestController
@RequestMapping("syndicate/")
public class RestSyndicateProfileController {
	Logger logger = LoggerFactory.getLogger(RestSyndicateProfileController.class);

	@Autowired

	RestSyndicateDao restSyndicateDao;
	
	/*
	 * for Country list
	 */
	@RequestMapping(value = "getCountryLists-syndicate", method = { RequestMethod.GET })
	public List<DropDownModel> getCountry() {
		logger.info("Method : getCountry starts");

		logger.info("Method : getCountry ends");
		return restSyndicateDao.getCountryLists();
	}
	
	/*
	 * Edit For Doctor Profile
	 */

	@GetMapping(value = "editProfiles-syndicate")
	public JsonResponse<RestDoctorProfileModel> editdoctorProfile(@RequestParam String id) {
		logger.info("Method : editdoctorProfile starts");
		
		logger.info("Method : editdoctorProfile ends");
		return restSyndicateDao.editdoctorProfile(id);
	}
	
	/*
	 * Edit For Doctor Identification
	 */

	@GetMapping(value = "editIdentifications-syndicate")
	public JsonResponse<RestDoctorProfileModel> editdoctorIdentification(@RequestParam String id) {
		logger.info("Method : editdoctorIdentification starts");
		
		logger.info("Method : editdoctorIdentification ends");
		return restSyndicateDao.editdoctorIdentification(id);
	}
	
	/*
	 * For Home Address Edit
	 */

	@GetMapping(value = "editHomeAdress-syndicate")
	public JsonResponse<RestDoctorProfileModel> editdoctorHomeAdress(@RequestParam String id) {
		logger.info("Method : editdoctorHomeAdress starts");
		
		logger.info("Method : editdoctorHomeAdress ends");
		return restSyndicateDao.editdoctorHomeAdress(id);
	}
	
	/*
	 * For Home Address View
	 */

	@GetMapping(value = "viewHomeAdress-syndicate")
	public JsonResponse<RestDoctorProfileModel> viewdoctorHomeAdress(@RequestParam String id) {
		logger.info("Method : viewdoctorHomeAdress starts");
		
		logger.info("Method : viewdoctorHomeAdress ends");
		return restSyndicateDao.viewdoctorHomeAdress(id);
	}
	
	/*
	 * Post mapping for Doctor Profile
	 */
	@PostMapping(value = "addProfile-syndicate")
	public JsonResponse<Object> addDoctorProfile(@RequestBody RestDoctorProfileModel employee) {
		logger.info("Method : addDoctorProfile starts");

		logger.info("Method : addDoctorProfile ends");
		return restSyndicateDao.addDoctorProfile(employee);
	}
	
	
	/*
	 * Post mapping for Doctor Identification
	 */
	@PostMapping(value = "addIdentification-syndicate")
	public JsonResponse<Object> addDoctorIdentification(@RequestBody RestDoctorProfileModel employee) {
		logger.info("Method : addDoctorIdentification starts");

		logger.info("Method : addDoctorIdentification ends");
		return restSyndicateDao.addDoctorIdentification(employee);
	}
	
	/*
	 * Post mapping for Doctor Contact Details
	 */
	@PostMapping(value = "addContactDetails-syndicate")
	public JsonResponse<Object> addDoctorContactDetails(@RequestBody RestDoctorProfileModel employee) {
		logger.info("Method : addDoctorContactDetails starts");

		logger.info("Method : addDoctorContactDetails ends");
		return restSyndicateDao.addDoctorContactDetails(employee);
	}
	

	
	/**
	 * Rest Controller - Get State List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getStateList-syndicate")
	public JsonResponse<List<DropDownModel>> getStateList(@RequestParam Integer id) {
		logger.info("Method : getStateList starts");

		logger.info("Method : getStateList ends");
		return restSyndicateDao.getStateListDao(id);
	}
	
	/**
	 * Rest Controller - Get district List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getDistList-syndicate")
	public JsonResponse<List<DropDownModel>> getDistLists(@RequestParam String state) {
		logger.info("Method : getDistLists starts");

		logger.info("Method : getDistLists ends");
		return restSyndicateDao.getDistLists(state);
	}
	/**
	 * Rest Controller - Get City List For Drop Down
	 *
	 */
	@GetMapping(value = "rest-getCityList-syndicate")
	public JsonResponse<List<DropDownModel>> getCityList(@RequestParam String dist) {
		logger.info("Method : getCityList starts");

		logger.info("Method : getCityList ends");
		return restSyndicateDao.getCityListDao(dist);
	}

	
	/*
	 * Add Document Upload
	 */
	@PostMapping(value = "rest-addDocumentUpload-syndicate")
	public ResponseEntity<JsonResponse<List<RestDoctorProfileModel>>> restDoctorProfileModel(
			@RequestBody List<RestDoctorProfileModel> restDoctorProfileModel) {
		logger.info("Method : adddrDocumentUpload starts");
		logger.info("Method : adddrDocumentUpload ends");
		return restSyndicateDao.restadddrDocumentUploadDao(restDoctorProfileModel);
	}
	
	/*
	 * View data for Document Attachment
	 */
	@GetMapping(value = "rest-viewDocumentAttachment-syndicate")
	public JsonResponse<List<RestDoctorProfileModel>> viewDocumentAttachment(@RequestParam String id ,String rolid) {
		logger.info("Method :view DocumentAttachment starts");
		logger.info("Method :view DocumentAttachment ends");
		return restSyndicateDao.viewDocumentAttachmentDao(id,rolid);
		
	}
	
}
