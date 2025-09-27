package nirmalya.aatithya.restmodule.user.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.user.model.AppMasterModel;
import nirmalya.aatithya.restmodule.user.model.HeaderAccessModel;
import nirmalya.aatithya.restmodule.user.model.RestGovtSchemesModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class EHSGovtSChemeDao {

	@Autowired
	EntityManager em;

	Logger logger = LoggerFactory.getLogger(EHSGovtSChemeDao.class);

	@SuppressWarnings({ "unchecked", "unused" })
	public JsonResponse<Object> addGovtSchemesDao(RestGovtSchemesModel model) {
		logger.info("Method : addGovtSchemesDao Dao starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("govt_schemes_add")
					.setParameter("p_govt_scheme_type", model.getGovtSchemeType())
					.setParameter("p_state_id", model.getState()).setParameter("p_title", model.getTitle())
					.setParameter("p_icon", model.getAttachement()).setParameter("p_created_by", model.getCreatedBy())
					.setParameter("p_flag", model.getFlag()).setParameter("p_govtscheme_id", model.getGovtSchemeId())
					.getResultList();

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : addGovtSchemesDao Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	public JsonResponse<Object> addGovtSchemesDetailsDao(RestGovtSchemesModel model) {
		logger.info("Method : addGovtSchemesDetailsDao Dao starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		System.out.println(model);

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("govt_schemes_details_add")
					.setParameter("p_govtscheme_id", model.getGovtSchemeId()).setParameter("p_title", model.getTitle())
					.setParameter("p_content", model.getContent()).setParameter("p_image", model.getAttachement())
					.setParameter("p_created_by", model.getCreatedBy()).setParameter("p_flag", model.getFlag())
					.setParameter("p_schemedtls_id", model.getSchemeDtlsId()).getResultList();

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : addGovtSchemesDetailsDao Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> getGovtSchemeDao(Integer schemeId) {
		logger.info("Method in Dao: getGovtSchemeDao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_govt_scheme_list")
					.setParameter("p_scheme_id", schemeId).getResultList();

			if (x.size() > 0) {
				jsonResponse.setBody(x);
				jsonResponse.setCode("success");
				jsonResponse.setMessage(ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(ApiResponseMessage.NO_DATA_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
			logger.error(e.getMessage());
		}

		logger.info("Method in Dao: getGovtSchemeDao ends");
		return jsonResponse;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> getGovtSchemeDtlsDao(Integer schemeId) {
		logger.info("Method in Dao: getGovtSchemeDtlsDao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_govt_schemedetls_list")
					.setParameter("p_scheme_id", schemeId).getResultList();

			if (x.size() > 0) {
				jsonResponse.setBody(x);
				jsonResponse.setCode("success");
				jsonResponse.setMessage(ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage(ApiResponseMessage.NO_DATA_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
			logger.error(e.getMessage());
		}

		logger.info("Method in Dao: getGovtSchemeDtlsDao ends");
		return jsonResponse;
	}

	
}
