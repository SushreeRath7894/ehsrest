package nirmalya.aatithya.restmodule.api.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import nirmalya.aatithya.restmodule.api.model.APIAdminModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.user.model.AppMasterModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class AdminDaoAPI {

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	Logger logger = LoggerFactory.getLogger(AdminDaoAPI.class);

	// Post for news and media data
	@SuppressWarnings({ "unchecked", "unused" })
	public ResponseEntity<JsonResponse<Object>> postDataForNewsAndMedia(APIAdminModel data) {
		logger.info("Method : postDataForNewsAndMedia Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		Boolean validation = true;
		String docdate = null;

		if (StringUtil.isNull(data.getAdmId())) {
			validation = false;
			jsonResponse.setMessage("Admin id Required");
		}
		// DataUpload Details list
		String dataUploadDetails = "('" + data.getTitle() + "','" + data.getSubTitle() + "','" + data.getVdoURL()
				+ "','" + data.getCountry() + "','" + data.getState() + "','" + data.getDistrict() + "','"
				+ data.getCity() + "','" + data.getAdmId() + "','" + data.getFileName() + "')";

		if (validation) {

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("post_news_media_data_api")
						.setParameter("dataUploaddetails", dataUploadDetails).getResultList();

				Util.setJsonResponse(jsonResponse, null, ResponseStatus.success, ApiResponseMessage.SAVED_SUCCESSFULLY);

			} catch (Exception e) {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());

			}
		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postDataForNewsAndMedia Dao ends");
		return response;
	}

	// Get News & Media Document details
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<APIAdminModel>>> getNewsMediaDetailsDao(String userid) {
		logger.info("Method : getNewsMediaDetailsDao Dao starts");

		List<APIAdminModel> newsMediaDetails = new ArrayList<APIAdminModel>();
		JsonResponse<List<APIAdminModel>> jsonResponse = new JsonResponse<List<APIAdminModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_news_media_details_api")
					.setParameter("patid", userid).getResultList();
			String fileName = null;
			for (Object[] m : x) {

				APIAdminModel dropDownModel = new APIAdminModel(m[0], m[1], m[2], m[3], m[4]);
				newsMediaDetails.add(dropDownModel);
			}
			for (APIAdminModel a : newsMediaDetails) {
				// fileName =
				// env.getBaseURL()+"nirmalyaRest/document/newsmedia/"+a.getFileName();
				fileName = env.getBaseURL() + "nirmalyaRest/document/newsmedia/" + a.getFileName();
				a.setFileName(fileName);

			}

			if (newsMediaDetails.size() > 0) {
				Util.setJsonResponse(jsonResponse, newsMediaDetails, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
			}

		} catch (Exception e) {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
		}
		ResponseEntity<JsonResponse<List<APIAdminModel>>> response = new ResponseEntity<JsonResponse<List<APIAdminModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : getNewsMediaDetailsDao Dao ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> deleteNewsDao(String id) {
		logger.info("Method : deleteNewsDao Dao starts");
		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		try {
			em.createNamedStoredProcedureQuery("delete_news_media_api").setParameter("p_id", id).execute();
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.success, ApiResponseMessage.UPDATED_SUCCESSFULLY);
		} catch (Exception e) {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
			logger.info("error :" + jsonResponse);
		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);
		logger.info("Method : deleteNewsDao Dao ends");
		// TODO Auto-generated method stub
		return response;
	}

	// Post for news and media data
	@SuppressWarnings({ "unchecked", "unused" })
	public ResponseEntity<JsonResponse<Object>> postDataForNewsAndMediaWeb(APIAdminModel data) {
		logger.info("Method : postDataForNewsAndMediaWeb Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		Boolean validation = true;
		String docdate = null;

		if (StringUtil.isNull(data.getAdmId())) {
			validation = false;
			jsonResponse.setMessage("Admin id Required");
		}
		// DataUpload Details list

		String dataUploadDetails = "('" + data.getTitle() + "','" + data.getSubTitle() + "','" + data.getVdoURL()
				+ "','" + data.getCountry() + "','" + data.getState() + "','" + data.getDistrict() + "','"
				+ data.getCity() + "','" + data.getAdmId() + "','" + data.getFileName() + "','" + data.getType() + "')";

		if (validation) {

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("post_news_media_data_web")
						.setParameter("dataUploaddetails", dataUploadDetails).getResultList();

				Util.setJsonResponse(jsonResponse, null, ResponseStatus.success, ApiResponseMessage.SAVED_SUCCESSFULLY);

			} catch (Exception e) {
				e.printStackTrace();
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());

			}
		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postDataForNewsAndMediaWeb Dao ends");
		return response;
	}
	// live streaming detals//

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<APIAdminModel>>> livestreamingdetailsApiDao(String id) {
		logger.info("Method : livestreamingdetailsApi Dao starts");

		List<APIAdminModel> livestreamingdetailsApi = new ArrayList<APIAdminModel>();
		JsonResponse<List<APIAdminModel>> jsonResponse = new JsonResponse<List<APIAdminModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("get_live_streaming_details_api")
					.setParameter("islive", id).getResultList();
			for (Object[] m : x) {

				APIAdminModel dropDownModel = new APIAdminModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6]);
				livestreamingdetailsApi.add(dropDownModel);
			}

			if (livestreamingdetailsApi.size() > 0) {
				Util.setJsonResponse(jsonResponse, livestreamingdetailsApi, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
			}

		} catch (Exception e) {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
		}
		ResponseEntity<JsonResponse<List<APIAdminModel>>> response = new ResponseEntity<JsonResponse<List<APIAdminModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : livestreamingdetailsApi Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getStemCellMob() {
		logger.info("Method : getStemCellMob starts");

		JsonResponse<List<AppMasterModel>> resp = new JsonResponse<List<AppMasterModel>>();
		resp.setMessage("");
		resp.setCode("");
		List<AppMasterModel> list = new ArrayList<AppMasterModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_govt_scheme_stem_cell")
					.setParameter("p_type", "STEMCELL").setParameter("p_govt_type", null).setParameter("p_id", null)
					.setParameter("p_state_id", null).getResultList();

			for (Object[] m : x) {

				AppMasterModel dropDownModel = new AppMasterModel(m[0], m[1], m[2], m[3]);
				list.add(dropDownModel);
			}

			if (list.size() > 0) {
				resp.setBody(list);
				resp.setCode("success");
				resp.setMessage("Data fetched successfully");
			} else {
				resp.setCode("failed");
				resp.setMessage("No data found");
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}

		ResponseEntity<JsonResponse<List<AppMasterModel>>> response = new ResponseEntity<JsonResponse<List<AppMasterModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : getStemCellMob ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getGovtSchemeApi(String govt_type, Integer state_id) {
		logger.info("Method : getGovtSchemeApi starts");

		JsonResponse<List<AppMasterModel>> resp = new JsonResponse<List<AppMasterModel>>();
		resp.setMessage("");
		resp.setCode("");
		List<AppMasterModel> list = new ArrayList<AppMasterModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_govt_scheme_stem_cell")
					.setParameter("p_type", "SCHEME").setParameter("p_govt_type", govt_type).setParameter("p_id", null)
					.setParameter("p_state_id", state_id).getResultList();

			for (Object[] m : x) {

				AppMasterModel dropDownModel = new AppMasterModel(m[0], m[1], m[2], m[3]);
				list.add(dropDownModel);
			}

			if (list.size() > 0) {
				resp.setBody(list);
				resp.setCode("success");
				resp.setMessage("Data fetched successfully");
			} else {
				resp.setCode("failed");
				resp.setMessage("No data found");
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}

		ResponseEntity<JsonResponse<List<AppMasterModel>>> response = new ResponseEntity<JsonResponse<List<AppMasterModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : getGovtSchemeApi ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getGovtSchemeDetailsApi(Integer scheme_id) {
		logger.info("Method : getGovtSchemeDetailsApi starts");

		JsonResponse<List<AppMasterModel>> resp = new JsonResponse<List<AppMasterModel>>();
		resp.setMessage("");
		resp.setCode("");
		List<AppMasterModel> list = new ArrayList<AppMasterModel>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_govt_scheme_stem_cell")
					.setParameter("p_type", "SCHDTLS").setParameter("p_govt_type", null).setParameter("p_id", scheme_id)
					.setParameter("p_state_id", null).getResultList();

			for (Object[] m : x) {

				AppMasterModel dropDownModel = new AppMasterModel(m[0], m[1], m[2], m[3]);
				list.add(dropDownModel);
			}

			if (list.size() > 0) {
				resp.setBody(list);
				resp.setCode("success");
				resp.setMessage("Data fetched successfully");
			} else {
				resp.setCode("failed");
				resp.setMessage("No data found");
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}

		ResponseEntity<JsonResponse<List<AppMasterModel>>> response = new ResponseEntity<JsonResponse<List<AppMasterModel>>>(
				resp, HttpStatus.CREATED);

		logger.info("Method : getGovtSchemeDetailsApi ends");
		return response;
	}

}
