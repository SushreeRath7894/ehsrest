package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@Repository
public class GovtSchemeDao {
	Logger logger = LoggerFactory.getLogger(GovtSchemeDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	// Country list
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getCountryLists() {
		logger.info("Method : getCountryLists Dao starts");

		List<DropDownModel> getCountryList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("user_country_list").getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), m[2]);
				getCountryList.add(dropDownModel);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getCountryLists Dao ends");

		return getCountryList;
	}

	// State list
	@SuppressWarnings("unchecked")
	public JsonResponse<List<DropDownModel>> getStateListDao(Integer id) {

		logger.info("Method : getStateListDao starts");
		List<DropDownModel> stateList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("user_state_list").setParameter("country", id)
					.getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1].toString(), m[2].toString());
				stateList.add(dropDownModel);
			}

			resp.setBody(stateList);

		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : getStateListDao ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public List<DropDownModel> viewGovtScheme(String id) {
		logger.info("Method : viewGovtScheme Dao starts");

		List<DropDownModel> getCountryList = new ArrayList<DropDownModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("view_govt_scheme_content").setParameter("id", id)
					.getResultList();

			for (Object[] m : x) {

				DropDownModel dropDownModel = new DropDownModel(m[0], m[1]);
				getCountryList.add(dropDownModel);
				logger.info("viewGovtScheme: " + getCountryList);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewGovtScheme Dao ends");

		return getCountryList;
	}
}
