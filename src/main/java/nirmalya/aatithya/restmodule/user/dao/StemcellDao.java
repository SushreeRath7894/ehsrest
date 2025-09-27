package nirmalya.aatithya.restmodule.user.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.patient.dao.HealthTipsDao;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.user.model.StemcellRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class StemcellDao {

	Logger logger = LoggerFactory.getLogger(HealthTipsDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	ServerDao serverDao;

	/************************** add Health Tips **********************/
	@SuppressWarnings({ "unchecked", "unused" })
	public JsonResponse<Object> stemcellpdadd(StemcellRestModel employee) {
		logger.info("Method : stemcellpdadd Dao starts" + employee);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("fn_stemcell_add")
					.setParameter("p_stemcellId", employee.getStemcell_Id())
					.setParameter("p_stemcelltitle", employee.getStemcell_title())
					.setParameter("p_stemcellcontent", employee.getStemcell_content())
					.setParameter("p_stemcellimg", employee.getStemcell_img())
					.setParameter("p_flag", employee.getFlag())
					.setParameter("p_createdBy", employee.getCreatedBy()).getResultList();

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : stemcellpdadd Dao ends" + resp);
		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<Object> getstemcell(Integer stemcellId) {
		logger.info("Method in Dao: getstemcellDao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("get_stem_list")
					.setParameter("p_stemcellId", stemcellId).getResultList();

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

		logger.info("Method in Dao: getstemcellDao ends");
		return jsonResponse;
	}

}
