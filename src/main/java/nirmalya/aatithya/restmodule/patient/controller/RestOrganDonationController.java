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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.api.dao.SignUpLogInDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.dao.OrganDonationDao;
import nirmalya.aatithya.restmodule.patient.model.RestOrganDonationModel;

@RestController
@RequestMapping("user/")
public class RestOrganDonationController {
	Logger logger = LoggerFactory.getLogger(RestOrganDonationController.class);

	@Autowired
	OrganDonationDao organDonationControllerDao;
	
	@Autowired
	SignUpLogInDao sigUpLogInDao;
	
	/**  For donordetails**/

	//For Organ Donation
	
		@RequestMapping(value = "rest-organdonation-pdf", method = { RequestMethod.GET })
		public RestOrganDonationModel getOrganDobationPdf(@RequestParam String id) {
			logger.info("Method : getOrganDobationPdf starts");

			logger.info("Method : getOrganDobationPdf ends");
			return organDonationControllerDao.getOrganDobationPdf(id);
		}
	/**  For Blood Group DropDown**/
	@GetMapping(value = "/get-bloogGroup-list")
	public List<DropDownModel> countryList() {
		logger.info("Method : countryList starts");

		logger.info("Method : countryList ends");
		return organDonationControllerDao.getBloodGroupList();
	}
	@GetMapping(value = "/get-relation-list")
	public List<DropDownModel> relationList() {
		logger.info("Method : countryList starts");

		logger.info("Method : countryList ends");
		return organDonationControllerDao.getRelationList();
	}
	@PostMapping("/rest-add-organDonor")
	  @ResponseBody public JsonResponse<RestOrganDonationModel> saveOrganDonorDetails(@RequestBody RestOrganDonationModel organDonorModel) {
		  logger.info("Method : addRequestMedicine starts");
		  logger.info("Method : addRequestMedicine starts");
		  return organDonationControllerDao.saveOrganDonorDetails(organDonorModel);
	  }
	
	/**  For Organ List**/
	@GetMapping(value = "/get-organ-list-web")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> organList() {
		logger.info("Method : organList  starts");
		
		logger.info("Method : organList ends");
		return sigUpLogInDao.getOrganList();
	}
	/**  For Tissue List**/
	@GetMapping(value = "/get-tissue-list-web")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> TisshueList() {
		logger.info("Method : organList  starts");
		
		logger.info("Method : organList ends");
		return sigUpLogInDao.getTissueList();
	}
	
	/**  For Organ List**/
	@GetMapping(value = "/get-getOrganLists-web")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getOrganLists(@RequestParam String id) {
		logger.info("Method : getOrganLists  starts");
		
		logger.info("Method : getOrganLists ends");
		return organDonationControllerDao.getOrganLists(id);
	}
	
	@GetMapping(value = "/get-getTissueLists-web")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getTissueLists(@RequestParam String id) {
		logger.info("Method : getTissueLists  starts");
		
		logger.info("Method : getTissueLists ends");
		return organDonationControllerDao.getTissueLists(id);
	}
	
	@GetMapping(value = "rest-viewOrganDonation")
	public ResponseEntity<JsonResponse<RestOrganDonationModel>> viewOrganDonation(@RequestParam String id) {
		logger.info("Method : viewOrganDonation starts");

		logger.info("Method :viewOrganDonation ends");
		return organDonationControllerDao.viewOrganDonation(id);
	}
	
	@GetMapping(value = "rest-viewOrganDonationWitness")
	public ResponseEntity<JsonResponse<List<RestOrganDonationModel>>> viewOrganDonationWitness(@RequestParam String id) {
		logger.info("Method : viewOrganDonationWitness starts");

		logger.info("Method :viewOrganDonationWitness ends");
		return organDonationControllerDao.viewOrganDonationWitness(id);
	}
}
