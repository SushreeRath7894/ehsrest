package nirmalya.aatithya.restmodule.patient.dao;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;

import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestInsuranceDocumentModel;
import nirmalya.aatithya.restmodule.procurment.model.InventoryVendorDocumentModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.Util;;
@Repository
public class InsuranceRestDao {
	
	Logger logger = LoggerFactory.getLogger(InsuranceRestDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	@Autowired
	private EnvironmentVaribles env;
	/*
	 * For Patient Insurance View
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<InsuranceRestModel>> getAllPatientInsuranceView(String id) {
		logger.info("Method : getAllPatientInsuranceView Dao starts");
		
		List<InsuranceRestModel> getAllemployee = new ArrayList<InsuranceRestModel>();
		JsonResponse<List<InsuranceRestModel>> resp = new JsonResponse<List<InsuranceRestModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_insurance_view").setParameter("userid", id).getResultList();
			for (Object[] m : x) {
				Object PRMIUMDATE = null;
				if (m[5] != null) {
					PRMIUMDATE = m[5].toString();
				}			
				
				Integer totalAmount = null;
				if(m[4]!=null) {
					BigDecimal bd = (BigDecimal) m[4];
					totalAmount = bd.intValue();
				}
			InsuranceRestModel viewdemo = new InsuranceRestModel(m[0], m[1], m[2], null, m[3], null, null, null,
					null, null, totalAmount, null, PRMIUMDATE,m[6]);
			 								
		    getAllemployee.add(viewdemo);
				
				
			}
			resp.setBody(getAllemployee);
			if (x.toString().contentEquals("[null]")) {
				Util.setJsonResponse(resp, getAllemployee, ResponseStatus.success, ApiResponseMessage.NO_DATA_FOUND);
			} else {
				Util.setJsonResponse(resp, getAllemployee, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);

			}
		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.UNKNOWN_EXCEPTION);
		}

		resp.setBody(getAllemployee);
		
		logger.info("Method : getAllPatientInsuranceView Dao ends"+resp);
		return resp;
	}
	
	/*
	 * Edit Insurance
	 * 
	 * 
	 */
	
	// editAsset
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> editPatientInsurance(String id) {
		logger.info("Method : editPatientInsurance Dao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
		
			List<Object[]> x = em.createNamedStoredProcedureQuery("edit_patient_insurance").setParameter("insuranceID", id)
					.getResultList();
			resp.setBody(x.get(0));
			resp.setCode("success");
			resp.setMessage("Data Fetched successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : editPatientInsurance Dao ends"+resp);
		return resp;
	}
	
	/*
	 * Add Insurance
	 */
	
	public ResponseEntity<JsonResponse<List<InsuranceRestModel>>> addInsurance(
			List<InsuranceRestModel> av) {
		logger.info("Method : addIndentDetails dao starts");
		JsonResponse<List<InsuranceRestModel>> resp = new JsonResponse<List<InsuranceRestModel>>();
		
		
		JSONObject json = new JSONObject();
		
		logger.info("av===" + av);
			
		if (av.get(0).getDocumentList().size() > 0) {
			for (RestInsuranceDocumentModel a : av.get(0).getDocumentList()) {
				logger.info("NAME" + a.getDocumnentName());
				String delimiters = "\\.";
				String[] x = a.getFileName().split(delimiters);
				for (String s1 : a.getDocumentFile()) {
					if (s1 != null) {
						try {
							byte[] bytes = Base64.getDecoder().decode(s1);
							json = saveAllMediaDocuments(bytes, x[1].toString(), av.get(0).getCreatedBy());

						} catch (Exception e) {
							e.printStackTrace();
						}
						a.setDocumentURL(json.getString("fileurl"));
					}
				}
			}
		}

		//String values = GeneratePurchaseIndentParam.getAddPurchaseIndent(av);
		long nowTime = new Date().getTime();
		String orderid = av.get(0).getInsuranceCompany()  + nowTime;
		try {

		
				if (av.get(0).getInsuranceId() == null || av.get(0).getInsuranceId() == "") {
					@SuppressWarnings("unchecked")
					List<Object[]> x = em.createNamedStoredProcedureQuery("insurance_add")
							.setParameter("p_uniqueid", orderid)
							.setParameter("p_patientIds", av.get(0).getCreatedBy())
							.setParameter("p_insuranceCompany", av.get(0).getInsuranceCompany())
							.setParameter("p_insuranceType", av.get(0).getInsuranceType())
							.setParameter("p_healthInsuranceType", av.get(0).getHealthInsuranceType())
							.setParameter("p_thirdPartyAdmin", av.get(0).getThirdPartyAdmin())
							.setParameter("p_policyNo", av.get(0).getPolicyNo())
							.setParameter("p_premiumAmount", av.get(0).getPremiumAmount())
							.setParameter("p_policyStartDate",DateFormatter.getStringDate(av.get(0).getPolicyStartDate()))
							.setParameter("p_policyEndDate", DateFormatter.getStringDate(av.get(0).getPolicyEndDate()))
							.setParameter("p_totalInsuranceAmount", av.get(0).getTotalInsuranceAmount())
							.setParameter("p_sumAssuredAmount", av.get(0).getSumAssuredAmount())
							.setParameter("p_premiumDueDate", DateFormatter.getStringDate(av.get(0).getPremiumDueDate())).getResultList();
					
					
					
						if(x.get(0)[0] !=null) {
							List<RestInsuranceDocumentModel> docList = av.get(0).getDocumentList();
							
							String s = "";
							String sitem = "";
							
							for (InsuranceRestModel m : av.get(0).getItemList()) {
								sitem = sitem + "('"+x.get(0)[0]+"','" + m.getMemeberno() + "','" + m.getfNameNominee()+ "','" + m.getmNameNominee() + "','" + m.getlNameNominee() + "', '" + m.getTitleNominee() + "','" + DateFormatter.getStringDate(m.getDobNominee()) + "','" + m.getRelationNominee() + "','" + m.getMaritalStatusNominee() + "','" + m.getHeight() + "', '" + m.getWeight() + "','" + m.getOccupationNominee() +"','" + m.getPrimaryMember() + "','"+m.getSlNo()+"'),";

							}
							
							if (sitem != "") {
								sitem = sitem.substring(0, sitem.length() - 1);
							}
							for(RestInsuranceDocumentModel a:docList) {
								s = s+"('"+x.get(0)[0]+"','"+a.getFileName()+"','"+a.getDocumnentName()+"','"+a.getDocumentURL()+"'),";
							}
							if (s != "") {
								s = s.substring(0, s.length() - 1);
							}
							em.createNamedStoredProcedureQuery("insurance_add_nominee_dtls")
							.setParameter("p_uniqueid", sitem).execute();
							em.createNamedStoredProcedureQuery("insurance_add_document")
							.setParameter("p_uniqueid", s).execute();
							
							
						}
						


				resp.setCode("success");
				resp.setMessage("Data saved successfully");

			} else {
				String id =av.get(0).getInsuranceId();
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("insurance_modify")
						.setParameter("p_isurnceno", av.get(0).getInsuranceId())
						.setParameter("p_patientIds", av.get(0).getCreatedBy())
						.setParameter("p_insuranceCompany", av.get(0).getInsuranceCompany())
						.setParameter("p_insuranceType", av.get(0).getInsuranceType())
						.setParameter("p_healthInsuranceType", av.get(0).getHealthInsuranceType())
						.setParameter("p_thirdPartyAdmin", av.get(0).getThirdPartyAdmin())
						.setParameter("p_policyNo", av.get(0).getPolicyNo())
						.setParameter("p_premiumAmount", av.get(0).getPremiumAmount())
						.setParameter("p_policyStartDate",DateFormatter.getStringDate(av.get(0).getPolicyStartDate()))
						.setParameter("p_policyEndDate", DateFormatter.getStringDate(av.get(0).getPolicyEndDate()))
						.setParameter("p_totalInsuranceAmount", av.get(0).getTotalInsuranceAmount())
						.setParameter("p_sumAssuredAmount", av.get(0).getSumAssuredAmount())
						.setParameter("p_premiumDueDate", DateFormatter.getStringDate(av.get(0).getPremiumDueDate())).getResultList();
				
				
				
				if(id !=null) {
					List<RestInsuranceDocumentModel> docList = av.get(0).getDocumentList();
					
					String s = "";
					String sitem = "";
					for (InsuranceRestModel m : av.get(0).getItemList()) {
						sitem = sitem + "('"+id+"','" + m.getMemeberno() + "','" + m.getfNameNominee()+ "','" + m.getmNameNominee() + "','" + m.getlNameNominee() + "', '" + m.getTitleNominee() + "','" + DateFormatter.getStringDate(m.getDobNominee()) + "','" + m.getRelationNominee() + "','" + m.getMaritalStatusNominee() + "','" + m.getHeight() + "', '" + m.getWeight() + "','" + m.getOccupationNominee() +"','" + m.getPrimaryMember() + "','"+m.getSlNo()+"'),";

					}
					
					if (sitem != "") {
						sitem = sitem.substring(0, sitem.length() - 1);
					}
					for(RestInsuranceDocumentModel a:docList) {
						s = s+"('"+id+"','"+a.getFileName()+"','"+a.getDocumnentName()+"','"+a.getDocumentURL()+"'),";
					}
					if (s != "") {
						s = s.substring(0, s.length() - 1);
					}
					em.createNamedStoredProcedureQuery("insurance_modify_nominee_dtls")
					.setParameter("p_uniqueid", sitem).setParameter("p_insuranceID", id).execute();
					em.createNamedStoredProcedureQuery("insurance_modify_document")
					.setParameter("p_uniqueid", s).setParameter("p_insuranceID", id).execute();
					
					
				}
					


			resp.setCode("success");
			resp.setMessage("Data Modified successfully");
				
				
			}
				
		} catch (Exception e) {
			try {
				String[] err = serverDao.errorProcedureCall(e);
				e.printStackTrace();
				Util.setJsonResponse(resp, null, ResponseStatus.failed, err[1]);
			} catch (Exception e1) {
				e1.printStackTrace();
				e.printStackTrace();
				Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.UNKNOWN_EXCEPTION);
			}
			e.printStackTrace();
		}

		ResponseEntity<JsonResponse<List<InsuranceRestModel>>> response = new ResponseEntity<JsonResponse<List<InsuranceRestModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : addIndentDetails dao ends");
		return response;

	}

	public JSONObject saveAllMediaDocuments(byte[] imageBytes, String ext, String user_id) {
		logger.info("Method : saveAllMedicalDocuments starts");

		String imageName = null;
		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();

				if (ext.contentEquals("jpeg")) {
					imageName = user_id + "_" + nowTime + ".jpg";
				} else {
					imageName = user_id + "_" + nowTime + "." + ext;
				}
			}

			Path path = Paths.get(env.getInsuranceUpload() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}

		String url = env.getBaseURL() + "nirmalyaRest/document/insurance/" + imageName;


		JSONObject json = new JSONObject();

		try {
			json.put("filename", imageName);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			json.put("fileurl", url);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Method : saveAllMediaDocuments ends");
		return json;
	}
	
	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> addInsuranceDetails(InsuranceRestModel data) {
		logger.info("Method : addInsuranceDetails Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

			try {

				
				List<Object[]> x = em.createNamedStoredProcedureQuery("add_insurance_Details")
						.setParameter("p_patientId", data.getPatientId())
						.setParameter("p_policyNo", data.getPolicyNo())
						.setParameter("p_policyStartDate",DateFormatter.getStringDate(data.getPolicyStartDate()))
						.setParameter("p_policyEndDate", DateFormatter.getStringDate(data.getPolicyEndDate()))
						.setParameter("p_coiNumber", data.getCoiNumber())
						.setParameter("p_requestId", data.getRequestId())
						.setParameter("p_jsonData", data.getJsonData())
						.setParameter("p_policyOrigin",data.getPolicyOrigin())
						.getResultList();

				jsonResponse.setBody(x.get(0));
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data saved successfully");
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
			}
		
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : addInsuranceDetails Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addAdityaBirlaInsResponse(InsuranceRestModel data) {
		logger.info("Method : addAdityaBirlaInsResponse Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("add_insurance_Details")
					.setParameter("p_patientId", data.getPatientId()).setParameter("p_policyNo", data.getPolicyNo())
					.setParameter("p_policyStartDate", data.getPolicyStartDate())
					.setParameter("p_policyEndDate", data.getPolicyEndDate())
					.setParameter("p_coiNumber", data.getCoiNumber()).setParameter("p_requestId", data.getRequestId())
					.setParameter("p_jsonData", data.getJsonData())
					.setParameter("p_policyOrigin", data.getPolicyOrigin())
					.setParameter("p_sum_insured", data.getSum_insured()).getResultList();

			jsonResponse.setBody(x.get(0));
			jsonResponse.setCode("success");
			jsonResponse.setMessage("Data saved successfully");
		} catch (Exception e) {
			e.printStackTrace();
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(ApiResponseMessage.UNKNOWN_EXCEPTION);
		}

		logger.info("Method : addAdityaBirlaInsResponse Dao ends");
		return jsonResponse;
	}

	public JsonResponse<List<InsuranceRestModel>> viewAdityaBirlaInsResponse(String patid) {
		logger.info("Method : gethealthdaysdata Dao starts");

		List<InsuranceRestModel> getAllemployee = new ArrayList<InsuranceRestModel>();
		JsonResponse<List<InsuranceRestModel>> resp = new JsonResponse<List<InsuranceRestModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("insurance_view_by_id")
					.setParameter("p_patid", patid).getResultList();
			for (Object[] m : x) {
				Object sdate = null;
				Object edate = null;
				Object pdate = null;
				if (m[1] != null) {
					sdate = m[1].toString();
				}	
				if (m[2] != null) {
					edate = m[2].toString();
				}	
				if (m[14] != null) {
					pdate = m[14].toString();
				}	
				
				InsuranceRestModel viewdemo = new InsuranceRestModel(m[0],sdate, edate, m[3], m[4], m[5], m[6], m[7], m[8], m[9], m[10], m[11], m[12], m[13],pdate);
			System.out.println("gethealthdaysdata in daoooo------------"+viewdemo);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
			resp.setCode("success");
			resp.setMessage("Data Feltched Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		resp.setBody(getAllemployee);
		System.out.println("gethealthdaysdata  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : gethealthdaysdata Dao ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getInsuranceTermDetails() {
		logger.info("Method : getInsuranceTermDetails Dao starts");
		
		List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_all_insuranse_term_view")
					.getResultList();
			for (Object[] m : x) {
				
				DropDownModel viewdemo = new DropDownModel(m[0], m[1]);
			 								
		    getAllemployee.add(viewdemo);
				
				
			}
			resp.setBody(getAllemployee);
			if (x.toString().contentEquals("[null]")) {
				Util.setJsonResponse(resp, getAllemployee, ResponseStatus.success, ApiResponseMessage.NO_DATA_FOUND);
			} else {
				Util.setJsonResponse(resp, getAllemployee, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);

			}
		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.UNKNOWN_EXCEPTION);
		}

		resp.setBody(getAllemployee);
		
		logger.info("Method : getInsuranceTermDetails Dao ends"+resp);
		return resp;
	}
	
}
