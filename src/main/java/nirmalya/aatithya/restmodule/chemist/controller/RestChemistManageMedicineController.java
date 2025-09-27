package nirmalya.aatithya.restmodule.chemist.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.chemist.dao.RestChemistManageMedicineDao;
import nirmalya.aatithya.restmodule.chemist.model.RestChemistManageMedicineModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;



@RestController
@RequestMapping(value =  "chemist/" )
public class RestChemistManageMedicineController {
	Logger logger = LoggerFactory.getLogger(RestChemistDashboardController.class);

	@Autowired
	RestChemistManageMedicineDao restChemistManagementDao;
	
	/**
	 * 
	 * AutoSearch For Ambulance
	 */

	@GetMapping(value = "getMedicineListAutoSearch")
	public ResponseEntity<JsonResponse<List<RestChemistManageMedicineModel>>> getMedicineListAutoSearch(
			@RequestParam String id) {
		logger.info("Method : getMedicineListAutoSearch starts");

		logger.info("Method :getMedicineListAutoSearch endss");
		return restChemistManagementDao.getMedicineListAutoSearch(id);
	}

	/* view Medicine Stock details */

	@GetMapping(value = "rest-medicine-stock")
	public JsonResponse<List<RestChemistManageMedicineModel>> viewMedicineStockData(String id, String uid) {
		logger.info("Method : viewMedicineStockData starts");

		logger.info("Method : viewMedicineStockData ends");

		return restChemistManagementDao.viewMedicineStockData(id, uid);
	}

	/*
	 * chemist medicine save
	 */
	@RequestMapping(value = "rest-chemist-save-medicine", method = { RequestMethod.POST })
	public ResponseEntity<JsonResponse<RestChemistManageMedicineModel>> manageMedicineSave(
			@RequestBody RestChemistManageMedicineModel restChemistManageMedicineModel) {
		logger.info("Method : manageMedicineSave starts");
		logger.info("manageMedicineSave" + restChemistManageMedicineModel);

		logger.info("Method : manageMedicineSave ends");
		return restChemistManagementDao.manageMedicineSave(restChemistManageMedicineModel);
	}

	/*
	 * view Medicine List
	 */
	@GetMapping(value = "rest-medicine-list")
	public JsonResponse<List<RestChemistManageMedicineModel>> viewMedicineList(String id) {
		logger.info("Method : viewMedicineList starts");

		logger.info("Method : viewMedicineList ends");

		return restChemistManagementDao.viewMedicineList(id);
	}
}
