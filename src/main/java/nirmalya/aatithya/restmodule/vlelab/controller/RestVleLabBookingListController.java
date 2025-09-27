package nirmalya.aatithya.restmodule.vlelab.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDetailsNewModel;
import nirmalya.aatithya.restmodule.patient.model.RestPrescriptionModel;
import nirmalya.aatithya.restmodule.vlelab.dao.RestVleBookingListDao;
import nirmalya.aatithya.restmodule.vle.dao.VleProfileDao;
import nirmalya.aatithya.restmodule.vle.model.RestVleBookingListModel;
import nirmalya.aatithya.restmodule.vle.model.RestVleTestBookingModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;

@RestController
@RequestMapping("vlelab/")
public class RestVleLabBookingListController {
	Logger logger = LoggerFactory.getLogger(RestVleLabBookingListController.class);

	@Autowired
	RestVleBookingListDao rstVleBookingListDao;
	
	//view booking list
	@GetMapping(value = "rest-getBookingPatientList")
	public JsonResponse<List<RestVleBookingListModel>> getBookingPatientList(@RequestParam String id) {
		logger.info("Method :getBookingPatientList starts");
		
		
		logger.info("Method :getBookingPatientList endss");
		return rstVleBookingListDao.getBookingPatientList(id);
		
	}
	

	@GetMapping(value = "rest-getAllBookingTestList")
	public JsonResponse<List<RestVleBookingListModel>> getAllBookingTestList(@RequestParam String id ,@RequestParam String bookId) {
		logger.info("Method : getAllBookingTestList starts");
		System.out.println(id);
		logger.info("Method : getAllBookingTestList ends");
		return rstVleBookingListDao.getAllBookingTestListDao(id,bookId);
	}
	
	/*
	 * view Patient details for billing
	 */

	@GetMapping(value = "rest-viewPrescriptionBilling")
	public List<RestVleBookingListModel> viewPrescriptionBilling(@RequestParam String patientId,@RequestParam String bookingId
			,@RequestParam String bookingDate) {
		logger.info("Method : viewPrescriptionBilling starts");

		logger.info("Method : viewPrescriptionBilling ends");

		return rstVleBookingListDao.viewPrescriptionBilling(patientId,bookingId,bookingDate);
	}
	
	/*
	 * view current billing test list package wise
	 */

	
	@GetMapping(value = "rest-billingTestList")
	public List<RestVleBookingListModel> billingTestList(@RequestParam String patientId, @RequestParam String bookingId,
			@RequestParam String bookingDate) {
		logger.info("Method : billingTestList starts");

		logger.info("Method : billingTestList ends");

		return rstVleBookingListDao.billingTestList(patientId, bookingId, bookingDate);
	}
	/*
	 * view current billing test list test wise
	 */

	
	@GetMapping(value = "rest-totaltestList-testwise")
	public List<RestVleBookingListModel> billingTestListTestwise(@RequestParam String patientId, @RequestParam String bookingId,
			@RequestParam String bookingDate) {
		logger.info("Method : billingTestListTestwise starts");

		logger.info("Method : billingTestListTestwise ends");

		return rstVleBookingListDao.billingTestListTestwise(patientId, bookingId, bookingDate);
	}
	

	
	/*
	 * view current billing total price
	 */

	@GetMapping(value = "rest-totalPriceList")
	public List<RestVleBookingListModel> totalPriceList(@RequestParam String patientId,@RequestParam String bookingId,@RequestParam String bookingDate) {
		logger.info("Method : totalPriceList starts");

		logger.info("Method : totalPriceList ends");

		return rstVleBookingListDao.totalPriceList(patientId,bookingId,bookingDate);
	}
	
	/*
	 * Package Wise Price List
	 */

	@GetMapping(value = "rest-totalPackageWisePrice")
	public List<RestVleBookingListModel> totalPackageWisePrice(@RequestParam String patientId,
			@RequestParam String bookingId, @RequestParam String bookingDate) {
		logger.info("Method : totalPackageWisePrice starts");

		logger.info("Method : totalPackageWisePrice ends");

		return rstVleBookingListDao.totalPackageWisePrice(patientId, bookingId, bookingDate);
	}
	/*
	 * Total Amount Received List
	 */

	@GetMapping(value = "rest-totalAmt")
	public List<RestVleBookingListModel> totalAmt(@RequestParam String patientId,
			@RequestParam String bookingId, @RequestParam String bookingDate) {
		logger.info("Method : totalAmt starts");

		logger.info("Method : totalAmt ends");

		return rstVleBookingListDao.totalAmt(patientId, bookingId, bookingDate);
	}
	//Grand total Amount Received List 
	
	
	
	@GetMapping(value = "rest-grandtotalAmt")
	public List<RestVleBookingListModel> grandtotalAmt(@RequestParam String patientId,
			@RequestParam String bookingId, @RequestParam String bookingDate) {
		logger.info("Method : grandtotalAmt starts");

		logger.info("Method : grandtotalAmt ends");

		return rstVleBookingListDao.grandtotalAmtDao(patientId, bookingId, bookingDate);
	}
	
	@RequestMapping(value = "get-speciality-list-vle-lab", method = { RequestMethod.GET })
	public List<DropDownModel> getspecialitylists() {
		logger.info("Method : getspecialitylist starts");

		logger.info("Method : getspecialitylist ends");
		return rstVleBookingListDao.getspecialitylists();

	}
	
	
	@RequestMapping(value = "rest-debitPrice", method = { RequestMethod.POST })
	public JsonResponse<Object> debitPrice(@RequestBody RestVleBookingListModel restVleBookingListModel) {
		logger.info("Method : debitPrice starts");

		logger.info("Method : debitPrice ends");
		return rstVleBookingListDao.debitPrice(restVleBookingListModel);
	}

	
	@RequestMapping(value = "rest-addDiscountPrice", method = { RequestMethod.POST })
	public JsonResponse<Object> addDiscountPrice(@RequestBody RestVleBookingListModel restVleBookingListModel) {
		logger.info("Method : addDiscountPrice starts");

		logger.info("Method : addDiscountPrice ends");
		return rstVleBookingListDao.addDiscountPriceDao(restVleBookingListModel);
	}

}
