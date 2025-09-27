package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.http.HttpStatus;
import nirmalya.aatithya.restmodule.api.model.MedicalDataUploadModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class HealthTipsDao {
	Logger logger = LoggerFactory.getLogger(HealthTipsDao.class);

	@Autowired
	EntityManager em;
	
	@Autowired
	EnvironmentVaribles env;

	@Autowired
	ServerDao serverDao;
	/************************** add  Health  Tips**********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> addHealthTips(RestHealthTipsModel employee) {
		logger.info("Method : addHealthTips Dao starts"+employee);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			if (StringUtil.isNull(employee.getId())) {
				
				 List<Object[]> x = em.createNamedStoredProcedureQuery("health_tips_add")
				  .setParameter("p_healthtipId", employee.getId())
				  .setParameter("p_title", employee.getTitle())
				  .setParameter("p_descr", employee.getDescription())
				  .setParameter("p_startdate", DateFormatter.getStringDate(employee.getStartDate()))
				  .setParameter("p_enddate", DateFormatter.getStringDate(employee.getEndDate()))
				  .setParameter("p_attachment", employee.getAttachment())
				  .setParameter("p_createdBy", employee.getCreatedBy())
					.setParameter("p_lang", employee.getLanguage()).getResultList();
				
			}
			else {
				List<Object[]> x = em.createNamedStoredProcedureQuery("health_tips_modify")
						.setParameter("p_healthtipId", employee.getId())
						  .setParameter("p_title", employee.getTitle())
						  .setParameter("p_descr", employee.getDescription())
						  .setParameter("p_startDate", DateFormatter.getStringDate(employee.getStartDate()))
						  .setParameter("p_endDate", DateFormatter.getStringDate(employee.getEndDate()))
						  .setParameter("p_attachment", employee.getAttachment())
						  .setParameter("p_createdBy", employee.getCreatedBy())
							.setParameter("p_lang", employee.getLanguage()).getResultList();
		//		System.out.println("@@@@@@@@@@@@@@@@@@@@@@       IN ELSE           @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
			}

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : addHealthTips Dao ends"+resp);
		return resp;
	}
	/************************** get  Health  Tips  Data  **********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestHealthTipsModel>> getHealthTipsData() {
		logger.info("Method : getHealthTipsData Dao starts");

		List<RestHealthTipsModel> getAllemployee = new ArrayList<RestHealthTipsModel>();
		JsonResponse<List<RestHealthTipsModel>> resp = new JsonResponse<List<RestHealthTipsModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("health_tips_view").getResultList();
			for (Object[] m : x) {
				Object startdate = null;
				Object enddate = null;
				if (m[3] != null) {
					startdate = m[3].toString();
				}
				if (m[4] != null) {
					enddate = m[4].toString();
				}
				String catagoryImg = null;
				
				  if (m[5] != null && m[5] != "" && m[5] != " " && !m[5].toString().equals(" ")
						  && !m[5].toString().equals(null) && !m[5].toString().equals("")) {
					  catagoryImg = env.getWebURL() +  "document/document/" + m[5].toString();
				  }
				  else { catagoryImg = ""; 
				  }
				 
				
				logger.info("catagoryImg==== "+catagoryImg);				
			RestHealthTipsModel viewdemo = new RestHealthTipsModel(m[0], m[1], m[2],
					startdate ,enddate ,catagoryImg,m[6]);
			System.out.println("datttttaaaaaaaaaaaaaaaaaaa in daoooo------------"+viewdemo);
			 								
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
		System.out.println("getHealthTipsData  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : getHealthTipsData Dao ends");
		return resp;
	}
	
	/************************** edit  Health  Tips  **********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestHealthTipsModel>> editHealthTipsData(String id) {
		logger.info("Method : editHealthTipsData Dao starts"+id);

		List<RestHealthTipsModel> getAllemployee = new ArrayList<RestHealthTipsModel>();
		JsonResponse<List<RestHealthTipsModel>> resp = new JsonResponse<List<RestHealthTipsModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("health_tips_edit")
					.setParameter("id", id).getResultList();
			for (Object[] m : x) {
				Object startdate = null;
				Object enddate = null;
				if (m[3] != null) {
					startdate = m[3].toString();
				}
				if (m[4] != null) {
					enddate = m[4].toString();
				}
				String catagoryImg = null;
				if (m[5] != null && m[5] != "" && m[5] != " " && !m[5].toString().equals(" ")
						&& !m[5].toString().equals(null) && !m[5].toString().equals("")) {
					catagoryImg = env.getWebURL() + "document/document/" + m[5].toString();
				} else {
					catagoryImg = "";
				}
			RestHealthTipsModel viewdemo = new RestHealthTipsModel(m[0], m[1], m[2],
					startdate ,enddate , catagoryImg,m[6]);
			System.out.println("datttttaaaaaaaaaaaaaaaaaaa in editHealthTipsData------------"+viewdemo);
			 								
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
		System.out.println("editHealthTipsData----------------"+resp);
		logger.info("Method : editHealthTipsData Dao ends");
		return resp;
	}
	
	///////MY ALBUM DATAAAAA///////////////////////////
	
	//ADD
	public ResponseEntity<JsonResponse<Object>> addMyAlbumData(MedicalDataUploadModel data) {
		logger.info("Method : medicalDataUpload Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		Boolean validation = true;
		String docdate = null;
		if (data.getUploadDate() != null && data.getUploadDate() != "") {
			docdate = DateFormatter.getStringDateNew(data.getUploadDate());
		}
		if (StringUtil.isNull(data.getUserid())) {
			validation = false;
			jsonResponse.setMessage("Patient id Required");
		}
		/*
		 * if(data.getUploadedBy().equals("1")) { data.setUploadedBy("user"); }else
		 * if(data.getUploadedBy().equals("2")) { data.setUploadedBy("doctor"); }else {
		 * data.setUploadedBy("other"); }
		 */
		
		// DataUpload Details list
		String dataUploadDetails = "('" + data.getUserid() + "','" + data.getDocName() + "','"
				+ data.getDocType() + "','"+ data.getFileName() + "')";
		
		logger.info("sdfghjkhgfd"+dataUploadDetails);

		if (validation) {

			try {
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("add_My_Album_Data")
						.setParameter("dataUploaddetails", dataUploadDetails).getResultList();
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.success,ApiResponseMessage.UPLOADED_SUCCESSFULLY);

			} catch (Exception e) {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,e.getMessage());
				
			}
		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : medicalDataUpload Dao ends");
		return response;
	}
	
	//VIEW
	public JsonResponse<List<MedicalDataUploadModel>> getMyAlbumData(String type, String id) {
		logger.info("Method : getHealthTipsData Dao starts");

		List<MedicalDataUploadModel> getAllemployee = new ArrayList<MedicalDataUploadModel>();
		JsonResponse<List<MedicalDataUploadModel>> resp = new JsonResponse<List<MedicalDataUploadModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_My_Album_Data")
					.setParameter("p_type", type).setParameter("p_id", id).getResultList();
			for (Object[] m : x) {
				String catagoryImg = null;
				
				  if (m[3] != null && m[3] != "" && m[3] != " " && !m[3].toString().equals(" ")
						  && !m[3].toString().equals(null) && !m[3].toString().equals("")) {
					  catagoryImg = env.getWebURL() +  "document/document/" + m[3].toString();
				  }
				  else { catagoryImg = ""; 
				  }
				 
				
				logger.info("catagoryImg==== "+catagoryImg);	
								
			MedicalDataUploadModel viewdemo = new MedicalDataUploadModel(m[0], m[1],m[2], catagoryImg, m[4]);
			System.out.println("datttttaaaaaaaaaaaaaaaaaaa in daoooo------------"+viewdemo);
			 								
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
		System.out.println("getHealthTipsData  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : getHealthTipsData Dao ends");
		return resp;
	}
	public JsonResponse<List<RestHealthTipsModel>> getHealthTipsDataFilterLang(String id) {
		logger.info("Method : getHealthTipsDataFilterLang Dao starts");

		List<RestHealthTipsModel> getAllemployee = new ArrayList<RestHealthTipsModel>();
		JsonResponse<List<RestHealthTipsModel>> resp = new JsonResponse<List<RestHealthTipsModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("health_tips_lang_view")
					.setParameter("p_lang", id).getResultList();
			for (Object[] m : x) {
				Object startdate = null;
				Object enddate = null;
				if (m[3] != null) {
					startdate = m[3].toString();
				}
				if (m[4] != null) {
					enddate = m[4].toString();
				}
				String catagoryImg = null;
				
				  if (m[5] != null && m[5] != "" && m[5] != " " && !m[5].toString().equals(" ")
						  && !m[5].toString().equals(null) && !m[5].toString().equals("")) {
					  catagoryImg = env.getWebURL() +  "document/document/" + m[5].toString();
				  }
				  else { catagoryImg = ""; 
				  }
				 
				
				logger.info("catagoryImg==== "+catagoryImg);				
			RestHealthTipsModel viewdemo = new RestHealthTipsModel(m[0], m[1], m[2],
					startdate ,enddate ,catagoryImg,m[6]);
			System.out.println("getHealthTipsDataFilterLang in daoooo------------"+viewdemo);
			 								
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
		System.out.println("getHealthTipsDataFilterLang  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
		logger.info("Method : getHealthTipsDataFilterLang Dao ends");
		return resp;
	}

}
