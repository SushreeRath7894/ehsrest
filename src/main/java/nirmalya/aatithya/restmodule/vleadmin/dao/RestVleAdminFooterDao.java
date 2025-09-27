package nirmalya.aatithya.restmodule.vleadmin.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.user.model.RestUserRegistrationModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleHeaderModel;

@Repository
public class RestVleAdminFooterDao {
	Logger logger = LoggerFactory.getLogger(RestVleAdminFooterDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	//for save vle admin header
	public JsonResponse<Object> addVleAdminHeaderDao(RestVleHeaderModel restVleHeaderModel) {
		logger.info("Method : addDoctorContactDetails starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			if (restVleHeaderModel.getVleadminheader() == null) {
				em.createNamedStoredProcedureQuery("vleadmin_header_add")
				.setParameter("p_vleId", restVleHeaderModel.getVleId())
				.setParameter("p_title", restVleHeaderModel.getTitle())
				.setParameter("p_image", restVleHeaderModel.getImage())
				

				.execute();

			} else {

				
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
		logger.info("Method : addDoctorContactDetails ends");
		return resp;
	}
	
	// AutoSearch
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> getVleheaderListDao(String id) {
			logger.info("Method : getVleheaderList Dao starts");
			List<DropDownModel> orgNameList = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {
				
				List<Object[]> x = em.createNamedStoredProcedureQuery("user_vle_header_list")
						.setParameter("searchValue", id).getResultList();
				for (Object[] m : x) {
					DropDownModel dropDownModel = new DropDownModel(m[0], m[1],m[2]);
					orgNameList.add(dropDownModel);
				}
				resp.setBody(orgNameList);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("getOrganizationAutoSearchListDao" + resp);
			logger.info("Method : getVleheaderList Dao ends");
			return resp;
		}
}
