package nirmalya.aatithya.restmodule.patient.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nirmalya.aatithya.restmodule.patient.dao.RestInvoiceDao;
import nirmalya.aatithya.restmodule.patient.dao.RestPrescriptionDao;
import nirmalya.aatithya.restmodule.patient.model.RestInvoiceModel;
import nirmalya.aatithya.restmodule.patient.model.RestPrescriptionModel;

@RestController
@RequestMapping(value = { "user/" })
public class RestInvoiceController {
	Logger logger = LoggerFactory.getLogger(RestInvoiceController.class);

	@Autowired
	RestInvoiceDao restInvoiceDao;
	
	/*
	 * view current prescription doctor list
	 */

	@GetMapping(value = "rest-view-invoice")
	public List<RestInvoiceModel> viewInvoiceDetails(@RequestParam String uid,@RequestParam String id,@RequestParam String date) {
		logger.info("Method : viewInvoiceDetails starts");

		logger.info("Method : viewInvoiceDetails ends");

		return restInvoiceDao.viewInvoiceDetailsDao(uid,id,date);
	}
	
	@GetMapping(value = "rest-view-invoice-medicinedetails")
	public List<RestInvoiceModel> viewInvoiceMedicineDetails(@RequestParam String uid,@RequestParam String id,@RequestParam String date) {
		logger.info("Method : viewInvoiceMedicineDetails starts");

		logger.info("Method : viewInvoiceMedicineDetails ends");

		return restInvoiceDao.viewInvoiceMedicineDetailsDao(uid,id,date);
	}
}
