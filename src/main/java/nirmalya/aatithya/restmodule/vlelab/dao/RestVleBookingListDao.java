package nirmalya.aatithya.restmodule.vlelab.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDetailsNewModel;
import nirmalya.aatithya.restmodule.vle.model.RestVleBookingListModel;
import nirmalya.aatithya.restmodule.vle.model.RestVleTestBookingModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestTestListModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestPackageListModel;
@Repository
public class RestVleBookingListDao {
	Logger logger = LoggerFactory.getLogger(RestVleBookingListDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleBookingListModel>> getBookingPatientList(String id) {
		

		logger.info("Method : getBookingPatientList Dao starts");
		List<RestVleBookingListModel> purchaseOrder = new ArrayList<RestVleBookingListModel>();
		JsonResponse<List<RestVleBookingListModel>> resp = new JsonResponse<List<RestVleBookingListModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vle_patient_booking_list").setParameter("p_enteredby", id)
					.getResultList();
			for (Object[] m : x) {
				RestVleBookingListModel so = new RestVleBookingListModel(m[0], m[1], m[2], m[3], m[4], null, null, m[5],
						m[6], null, null, m[7],m[8]);

				purchaseOrder.add(so);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);
		
		logger.info("Method : getBookingPatientList Dao ends"+resp);

		return resp;

	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleBookingListModel>> getAllBookingTestListDao(String id,String bookId) {
		logger.info("Method : getAllBookingTestList Dao starts"+id);
		logger.info("bookId"+bookId);
		List<RestVleBookingListModel> patientdetails = new ArrayList<RestVleBookingListModel>();

		JsonResponse<List<RestVleBookingListModel>> resp = new JsonResponse<List<RestVleBookingListModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_booking_all_test_details")
					.setParameter("idd", id).setParameter("pakId", bookId).getResultList();

			for (Object[] m : x) {

				RestVleBookingListModel reqEdit = new RestVleBookingListModel(m[0], m[1],m[2],m[3],m[4],null,null);
				patientdetails.add(reqEdit);
				//resp.setBody(patientdetails);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(patientdetails);
		logger.info("Method : getAllBookingTestList ends");

		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> viewPrescriptionBilling(String patientId,String bookingId,String bookingDate) {
		
		logger.info("Method in Dao: viewPrescriptionBilling starts"+patientId);
		logger.info("bookingId"+bookingId);
		List<RestVleBookingListModel> prescriptionList = new ArrayList<RestVleBookingListModel>();
	   	try {
	   
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("patient_details_billing")
					.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object[] m : x) {
				
				RestVleBookingListModel medicineModel = new RestVleBookingListModel(m[0], null, m[1], m[2], m[3], m[4],
						m[5], m[6], null, m[7], m[8],null,null);
				prescriptionList.add(medicineModel);

			}
			logger.info("viewPrescriptionBilling"+prescriptionList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewPrescriptionBilling"+e.getMessage());
		}
	   	logger.info("Method in Dao: viewPrescriptionBilling ends"+prescriptionList);

		return prescriptionList;
	
	}
	// Package Wise Test List
	
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> billingTestList(String patientId, String bookingId, String bookingDate) {
		logger.info("Method in Dao: billingTestList starts");

		List<RestVleBookingListModel> billingTestList = new ArrayList<RestVleBookingListModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_test_list_packageWise")
					.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object[] m : x) {

				RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null, m[0], null, m[1],null,null,null);
				billingTestList.add(prescriptionMedicineModel);
			}
			logger.info("billingTestList" + billingTestList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("billingTestListPackageWise" + e.getMessage());
		}
		logger.info("Method in Dao: billingTestListPackageWise ends"+billingTestList);

		return billingTestList;

	}
	 
	// Test Wise Test List
	
		@SuppressWarnings("unchecked")
		public List<RestVleBookingListModel> billingTestListTestwise(String patientId, String bookingId, String bookingDate) {
			logger.info("Method in Dao: billingTestListTestwise starts");

			List<RestVleBookingListModel> billingTestList = new ArrayList<RestVleBookingListModel>();
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_test_details_testwise")
						.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
						.setParameter("bookingDate", bookingDate).getResultList();
				for (Object[] m : x) {

					RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null, m[0], null, m[1],null,null,null);
					billingTestList.add(prescriptionMedicineModel);
				}
				logger.info("billingTestList" + billingTestList);
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("billingTestList" + e.getMessage());
			}
			logger.info("Method in Dao: billingTestListTestwise ends"+billingTestList);

			return billingTestList;

		}
	/*
	 * @SuppressWarnings("unchecked") public
	 * JsonResponse<List<RestVleBookingListModel>> billingTestList(String
	 * patientId,String bookingId,String bookingDate) {
	 * logger.info("Method : billingTestList Dao Starts");
	 * 
	 * List<RestVleBookingListModel> getAllemployee = new
	 * ArrayList<RestVleBookingListModel>();
	 * JsonResponse<List<RestVleBookingListModel>> resp = new
	 * JsonResponse<List<RestVleBookingListModel>>();
	 * 
	 * try { List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("user_edit_patient_emercontact_details")
	 * .setParameter("patientId", patientId).setParameter("bookingId", bookingId)
	 * .setParameter("bookingDate", bookingDate).getResultList();
	 * 
	 * for (Object[] m : x) {
	 * 
	 * RestVleBookingListModel reqemp = new RestVleBookingListModel(null,m[0],null,
	 * m[1]); getAllemployee.add(reqemp); }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } resp.setBody(getAllemployee);
	 * logger.info("Method : billingTestList Dao Ends"); return resp; }
	 */
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> totalPriceList(String patientId,String bookingId,String bookingDate) {
		logger.info("Method in Dao: totalPriceList starts");

		List<RestVleBookingListModel> totalPriceList = new ArrayList<RestVleBookingListModel>();
	   	try {
	   		
	   
	   		List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_test_price")
	   				.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object m : x) {
				
				RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null,null,null, m,null,null,null);
				totalPriceList.add(prescriptionMedicineModel);
			}
			logger.info("totalPriceList"+totalPriceList);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("totalPriceList"+e.getMessage());
		}
	   	logger.info("Method in Dao: totalPriceList ends"+totalPriceList);

		return totalPriceList;
	
	}
	
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> totalPackageWisePrice(String patientId, String bookingId, String bookingDate) {
		logger.info("Method in Dao: totalPackageWisePrice starts");
System.out.println("bookingDate"+bookingDate);
		List<RestVleBookingListModel> totalPackageWisePrice = new ArrayList<RestVleBookingListModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_test_price_packagewise")
					.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object m : x) {

				RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null, null, null, m,null,null,null);
				totalPackageWisePrice.add(prescriptionMedicineModel);
			}
			logger.info("totalPackageWisePrice" + totalPackageWisePrice);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("totalPackageWisePrice" + e.getMessage());
		}
		logger.info("Method in Dao: totalPackageWisePrice ends"+totalPackageWisePrice);

		return totalPackageWisePrice;

	}
	
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> totalAmt(String patientId, String bookingId, String bookingDate) {
		logger.info("Method in Dao: totalAmt starts");

		List<RestVleBookingListModel> totalAmt = new ArrayList<RestVleBookingListModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_total_amount")
					.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object m : x) {

				RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null, null, null, null,
						null,m,null);
				totalAmt.add(prescriptionMedicineModel);
			}
			logger.info("totalAmt" + totalAmt);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("totalAmt" + e.getMessage());
		}
		logger.info("Method in Dao: totalAmt ends");

		return totalAmt;

	}
	
	@SuppressWarnings("unchecked")
	public List<RestVleBookingListModel> grandtotalAmtDao(String patientId, String bookingId, String bookingDate) {
		logger.info("Method in Dao: grandtotalAmt Dao starts");

		List<RestVleBookingListModel> grandtotalAmt = new ArrayList<RestVleBookingListModel>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_billing_grand_total_amount")
					.setParameter("patientId", patientId).setParameter("bookingId", bookingId)
					.setParameter("bookingDate", bookingDate).getResultList();
			for (Object[] m : x) {

				RestVleBookingListModel prescriptionMedicineModel = new RestVleBookingListModel(null, null, null, m[0],
						null, m[1], m[2]);
				grandtotalAmt.add(prescriptionMedicineModel);
			}
			logger.info("grandtotalAmt" + grandtotalAmt);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("grandtotalAmt" + e.getMessage());
		}
		logger.info("Method in Dao: grandtotalAmt Dao ends");

		return grandtotalAmt;

	}
	
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getspecialitylists() {
		logger.info("Method : getspecialitylist starts");

		List<DropDownModel> erelationlist = new ArrayList<DropDownModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_lab_speciality_list").getResultList();

			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				erelationlist.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getspecialitylist ends");
		return erelationlist;
	}
	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> debitPrice(RestVleBookingListModel restVleBookingListModel) {

		logger.info("Method : debitPrice starts"+restVleBookingListModel);
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		

		try {
			if (restVleBookingListModel.getPatientId() != null) {
				
				List<Object[]> x= em.createNamedStoredProcedureQuery("debit_price_add")
						.setParameter("p_patientId", restVleBookingListModel.getPatientId())
						.setParameter("p_totalPrice", restVleBookingListModel.getTotalprice())
						.getResultList();
			
				} 
			else {
				
			}
			
		} catch (Exception e) {
			logger.info("debitPrice: " + e );
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : debitPrice ends"+resp);
		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addDiscountPriceDao(RestVleBookingListModel restVleBookingListModel) {

		logger.info("Method : addDiscountPrice Dao starts"+restVleBookingListModel);
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		

		try {
			if (restVleBookingListModel.getPatientId() != null) {
				
				List<Object[]> x= em.createNamedStoredProcedureQuery("bill_discount_price_add")
						.setParameter("p_patientId", restVleBookingListModel.getPatientId())
						.setParameter("p_bookingId", restVleBookingListModel.getBookingId())
						.setParameter("p_billingdiscount", restVleBookingListModel.getBillDiscount())
						.getResultList();
			
				} 
			else {
				
			}
			
		} catch (Exception e) {
			logger.info("debitPrice: " + e );
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : addDiscountPrice Dao ends"+resp);
		return resp;
	}
	
}
