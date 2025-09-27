package nirmalya.aatithya.restmodule.patient.dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.api.dao.CheckDuplicateDao;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.patient.model.RestInvoiceModel;
import nirmalya.aatithya.restmodule.patient.model.RestPrescriptionModel;
import nirmalya.aatithya.restmodule.util.StringUtil;

@Repository
public class RestInvoiceDao {
	Logger logger = LoggerFactory.getLogger(PatientMedicationDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	@Autowired
	CheckDuplicateDao checkDuplicateDao;// used to get casepaperno

	@SuppressWarnings("unchecked")
	public List<RestInvoiceModel> viewInvoiceDetailsDao(String uid, String id, String date) {
		logger.info("Method in Dao: viewInvoiceDetailsDao starts");
		
		/* logger.info("viewInvoiceDetailsDao: "+date+uid+id); */
		
		List<RestInvoiceModel> invoiceList = new ArrayList<RestInvoiceModel>();
	   	try {
	   		
	   		if(!StringUtil.isNull(date)) {
	   			date = DateFormatter.getStringDate(date);   			
	   		}
	   		System.out.println(date);
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("view_patient_invoice_details")
					.setParameter("uid", uid).setParameter("oid", id).setParameter("mdate", date).getResultList();
			for (Object[] m : x) {
				
				RestInvoiceModel invoice = new RestInvoiceModel(m[0], m[1], m[2], m[3], m[4]);
				invoiceList.add(invoice);
			}
			logger.info("viewInvoiceDetailsDao: "+invoiceList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewInvoiceDetailsDao: "+e.getMessage());
		}
	   	logger.info("Method in Dao: viewInvoiceDetailsDao ends");

		return invoiceList;
	}

	@SuppressWarnings("unchecked")
	public List<RestInvoiceModel> viewInvoiceMedicineDetailsDao(String uid, String id, String date) {
		logger.info("Method in Dao: viewInvoiceMedicineDetailsDao starts");
		
		/* logger.info("viewInvoiceDetailsDao: "+date+uid+id); */
		
		List<RestInvoiceModel> invoiceList = new ArrayList<RestInvoiceModel>();
	   	try {
	   		
	   		if(!StringUtil.isNull(date)) {
	   			date = DateFormatter.getStringDate(date);   			
	   		}
	   		
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("view_patient_invoice_medicine_details")
					.setParameter("uid", uid).setParameter("oid", id).setParameter("mdate", date).getResultList();
			for (Object[] m : x) {
				
				RestInvoiceModel invoice = new RestInvoiceModel(m[0], m[1], m[2], m[3], m[4],m[5], m[6],m[7]);
				invoiceList.add(invoice);
			}
			logger.info("viewInvoiceMedicineDetailsDao: "+invoiceList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewInvoiceMedicineDetailsDao: "+e.getMessage());
		}
	   	logger.info("Method in Dao: viewInvoiceMedicineDetailsDao ends");

		return invoiceList;
	}

}
