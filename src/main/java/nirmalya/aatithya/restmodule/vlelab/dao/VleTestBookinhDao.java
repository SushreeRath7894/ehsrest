package nirmalya.aatithya.restmodule.vlelab.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.Util;
import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestPackageListModel;
import nirmalya.aatithya.restmodule.vlelab.model.RestVleTestBookingModel;
@Repository
public class VleTestBookinhDao {
	Logger logger = LoggerFactory.getLogger(VleTestBookinhDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleTestBookingModel>> getAllRegdListViewDao(String id) {

		logger.info("Method : getAllRegdListView Dao starts");
		List<RestVleTestBookingModel> purchaseOrder = new ArrayList<RestVleTestBookingModel>();
		JsonResponse<List<RestVleTestBookingModel>> resp = new JsonResponse<List<RestVleTestBookingModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vle_regd_patient_list").setParameter("p_enteredby", id)
					.getResultList();
			for (Object[] m : x) {
				RestVleTestBookingModel so = new RestVleTestBookingModel(m[0], m[1], m[2], m[3], m[4], m[5]);
			
				
				purchaseOrder.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);
		
		logger.info("Method : getAllRegdListView Dao ends"+resp);

		return resp;

	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleTestBookingModel>> getPackageTestWiseListDao(String id) {

		logger.info("Method : getPackageTestWiseList Dao starts");
		List<RestVleTestBookingModel> purchaseOrder = new ArrayList<RestVleTestBookingModel>();
		JsonResponse<List<RestVleTestBookingModel>> resp = new JsonResponse<List<RestVleTestBookingModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("lab_test_package_list").setParameter("p_enteredby", id)
					.getResultList();
			for (Object[] m : x) {
				RestVleTestBookingModel so = new RestVleTestBookingModel(m[0], m[1],m[2],m[3], m[4], m[5],null);
			
				
				purchaseOrder.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);
		
		logger.info("Method : getPackageTestWiseList Dao ends"+resp);

		return resp;

	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestVleTestBookingModel>> getAllTestsListDao(String id) {

		logger.info("Method : getAllTestsList Dao starts"+id);
		
		List<RestVleTestBookingModel> purchaseOrder = new ArrayList<RestVleTestBookingModel>();
		JsonResponse<List<RestVleTestBookingModel>> resp = new JsonResponse<List<RestVleTestBookingModel>>();
		try {
		
			List<Object[] >x = em.createNamedStoredProcedureQuery("vle_booking_test_name_lists")
					.setParameter("p_id", id)
					.getResultList();
			
			for (Object[] m : x) {
				RestVleTestBookingModel so = new RestVleTestBookingModel(m[0],m[1],m[2],m[3]);
			
				
				purchaseOrder.add(so);
						}
		

		} catch (Exception e) {
			e.printStackTrace();
		}
		resp.setBody(purchaseOrder);
		
		logger.info("Method : getAllTestsList Dao ends"+resp);

		return resp;

	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addBookingTestVleDao
	(RestVleTestBookingModel restVleTestBookingModel) {
		logger.info("Method : addBookingTestVleDao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
	//	List<RestVleTestBookingModel> listData = new ArrayList<RestVleTestBookingModel>();
		String schemeTestId="";
		String status = "1";
		String refNo = "";
		UUID uuid=UUID.randomUUID();
		
		refNo= uuid.toString();
		logger.info("uuid====="+refNo);
		
	String packageList = "";
	String packages = "packageWise";
	String vleid ="";
	String billstatus ="1";
	String discountStatus = "0";
	schemeTestId = restVleTestBookingModel.getBookingId();
	if (restVleTestBookingModel.getPackageList() != null) {
		if (restVleTestBookingModel.getPackageList().size() > 0) {
			
			 
			
			for (RestPackageListModel m : restVleTestBookingModel.getPackageList()) {
				if (restVleTestBookingModel.getPackageList().size() > 0) {
					System.out.println("%%%%"+m.getEhsTestName());
					
				
					String[] tokens= m.getEhsTestName().split("\\$"); 
					
					for (String s : tokens) {
						System.out.println(s);
						
						packageList = packageList + "(vleid,\'" + schemeTestId + "\',\'"
								+ restVleTestBookingModel.getPatientId() + "\',\'"
								+ DateFormatter.getStringDate(restVleTestBookingModel.getFormDate()) + "\',\'"
								+ restVleTestBookingModel.getFromTime() + "\',\'"
								+ restVleTestBookingModel.getHealthAddress() + "\',\'" + m.getPackageId() + "\',\'"
								+ m.getPackageName() + "\',\'" + s + "\',\'" + m.getPrice() + "\',\'" + packages
								+ "\',\'" + restVleTestBookingModel.getVleid() + "\',\'" + status + "\',\'" + refNo
								+ "\',\'" + billstatus + "\',\'" + discountStatus + "\'),";

					}
				}

			}
			packageList = packageList.substring(0, packageList.length() - 1);
			logger.info("packageList" + packageList);
		}

		else {
			packageList = "";
		}

	}
		
		String testList = "";
		String tests ="testWise";
		if(restVleTestBookingModel.getTestlist()!= null) {
			logger.info("ssTestlist"+restVleTestBookingModel.getTestlist());
		if (restVleTestBookingModel.getTestlist().size() > 0) {
			logger.info("ssTestlistvvv"+restVleTestBookingModel.getTestlist().size());
			for (RestPackageListModel m : restVleTestBookingModel.getTestlist()) {
				logger.info("llll"+restVleTestBookingModel.getTestlist());
				logger.info("dt"+DateFormatter.getStringDate(restVleTestBookingModel.getFormDate()));
				logger.info("time"+restVleTestBookingModel.getFromTime());
				//logger.info("time"+DateFormatter.returnStringTimeHMS(restVleTestBookingModel.getFromTime()));
				
				
				testList = testList + "(vleid,\'" + schemeTestId + "\',\'" + restVleTestBookingModel.getPatientId()
						+ "\',\'" + DateFormatter.getStringDate(restVleTestBookingModel.getFormDate()) + "\',\'"
						+ restVleTestBookingModel.getFromTime() + "\',\'" + restVleTestBookingModel.getHealthAddress()
						+ "\',\'" + m.getTestName() + "\',\'" + m.getTestPrice() + "\',\'" + tests + "',\'"
						+ restVleTestBookingModel.getVleid() + "\',\'" + status + "\',\'" + refNo + "\',\'" + billstatus
						+ "\',\'" + discountStatus + "\'),";

			}
			testList = testList.substring(0, testList.length() - 1);
			logger.info("testList"+testList);

		} 
			
		else {
			testList = "";
			logger.info("testListaaaa" + testList);
		}
			 
		}
		
		try {
			 if (packages=="packageWise" && testList=="") {
				 logger.info("packagesif"+packages);
				 logger.info("packagesif"+testList);
						List<Object[]> x= em.createNamedStoredProcedureQuery("lab_booking_package_add")
								.setParameter("packageList", packageList)
								.setParameter("labid", restVleTestBookingModel.getVleid())
								.setParameter("p_dob",DateFormatter.getStringDate(restVleTestBookingModel.getDtofbirth()))
								.setParameter("p_patid",restVleTestBookingModel.getPatientId())
								
								.getResultList();
						
					}else if (packageList=="" && tests=="testWise") {
						 logger.info("packagesifelse"+packageList);
						 logger.info("packagesifelse"+tests);
						List<Object[]> x= em.createNamedStoredProcedureQuery("lab_booking_package_test_add")
								.setParameter("testList", testList)
								.setParameter("labid", restVleTestBookingModel.getVleid())
								.setParameter("p_dob",DateFormatter.getStringDate(restVleTestBookingModel.getDtofbirth()))
								.setParameter("p_patid",restVleTestBookingModel.getPatientId())
								.getResultList();
						
					}	else if  (packages=="packageWise" || tests=="testWise") {
						logger.info("value = "+packages);
						logger.info("value = "+tests);
						
						List<Object[]> x= em.createNamedStoredProcedureQuery("lab_booking_test_add")
								.setParameter("packageList", packageList)
								.setParameter("testList", testList)
								.setParameter("labid", restVleTestBookingModel.getVleid())
								.setParameter("p_dob",DateFormatter.getStringDate(restVleTestBookingModel.getDtofbirth()))
								.setParameter("p_patid",restVleTestBookingModel.getPatientId())
								.getResultList();
						/*
													 * System.out.println("packageList"+packageList);
													 * System.out.println("testList"+testList);
													 * System.out.println("$$$$"+x);
													 */
						} 
					else {
						
					}
				
				
			
			
		} catch (Exception e) {
			logger.info("addSchemeToVle: " + e );
			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		logger.info("Method : addBookingTestVleDao ends"+resp);
		
		return resp;
	}
	// View AllTest Name
		@SuppressWarnings("unchecked")
		public JsonResponse<List<RestVleTestBookingModel>> getAllTestWiseListDao(String id,String pakId) {
			logger.info("Method : getAllTestWiseList Dao starts");
			List<RestVleTestBookingModel> patientdetails = new ArrayList<RestVleTestBookingModel>();

			JsonResponse<List<RestVleTestBookingModel>> resp = new JsonResponse<List<RestVleTestBookingModel>>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("lab_test_package_tests_list")
						.setParameter("idd", id).setParameter("pakId", pakId).getResultList();

				for (Object[] m : x) {

					RestVleTestBookingModel reqEdit = new RestVleTestBookingModel(m[0], m[1],m[2],m[3], m[4], m[5],null);
					patientdetails.add(reqEdit);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			resp.setBody(patientdetails);
			logger.info("Method : viewLabTestReportDao ends"+resp);

			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<DropDownModel>> getPrice(String id) {

			logger.info("Method : getPrice Dao starts"+id);
			DropDownModel purchaseOrder = new DropDownModel();
			JsonResponse<DropDownModel> resp = new JsonResponse<DropDownModel>();
			try {
			
				List<Object[] >x = em.createNamedStoredProcedureQuery("vlelab_price").setParameter("p_id", id)
						.getResultList();
				for (Object[] m : x) {
					DropDownModel so = new DropDownModel(m[0], m[1]);
				
					purchaseOrder=so;
							}
				

				resp.setBody(purchaseOrder);

			} catch (Exception e) {
				e.printStackTrace();
			}
			//resp.setBody(purchaseOrder);
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("MyResponseHeader", "MyValue");

			ResponseEntity<JsonResponse<DropDownModel>> response = new ResponseEntity<JsonResponse<DropDownModel>>(
					resp, responseHeaders, HttpStatus.CREATED);

			logger.info("Method : getPrice Dao ends"+response);
			System.out.println("getPrice+++++++"+response);

			return response;

		}
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> checktestnameDao(String packList, String testList) {
			logger.info("Method :  checktestname Dao starts");
			List<DropDownModel> aadhaarDetails = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			logger.info(packList);
			logger.info("testname"+testList);
			System.out.println(packList);
			
			
			try {
				
				
				List<Object[]> x =em.createNamedStoredProcedureQuery("check_testname_vlelab").setParameter("packList", packList)
								.setParameter("testList", testList).getResultList();
				
				for (Object[] m : x) {
					DropDownModel dropDownModel = new DropDownModel(m[0], m[1]);
					aadhaarDetails.add(dropDownModel);
				}
				System.out.println("$3333333$$$$"+aadhaarDetails);
				System.out.println("$$$$$$"+aadhaarDetails.size());

				if (aadhaarDetails.size() > 0) {
					logger.info("hyy"+aadhaarDetails.size());
					Util.setJsonResponse(resp, aadhaarDetails, ResponseStatus.success,
							ApiResponseMessage.DATA_FETCH_SUCCESS);
				} else {
					Util.setJsonResponse(resp, aadhaarDetails, ResponseStatus.failed, ApiResponseMessage.NO_DATA_FOUND);
				}

				
				

			} catch (Exception e) {
				try {
					String[] err = serverDao.errorProcedureCall(e);
					System.out.println(err);
					resp.setCode(err[0]);
					resp.setMessage(err[1]);

				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}

			logger.info("Method :  checktestname Dao ends"+resp);
			return resp;
		}	
}
