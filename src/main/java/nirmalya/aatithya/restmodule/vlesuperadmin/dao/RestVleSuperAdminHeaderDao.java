package nirmalya.aatithya.restmodule.vlesuperadmin.dao;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleHeaderModel;

@Repository
public class RestVleSuperAdminHeaderDao {
	Logger logger = LoggerFactory.getLogger(RestVleSuperAdminHeaderDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	//for save vle admin header
	public JsonResponse<Object> addVleAdminFooterDao(RestVleHeaderModel restVleFooterModel) {
		logger.info("Method : addDoctorContactDetails starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			if (restVleFooterModel.getVleadminheader() == null) {
				em.createNamedStoredProcedureQuery("vlesuperadmin_footer_add")
				.setParameter("p_schemeId", restVleFooterModel.getVleId())
				.setParameter("p_title", restVleFooterModel.getTitle())
				.setParameter("p_image", restVleFooterModel.getImage())
				//.setParameter("p_notes", restVleFooterModel.getNotes())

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
}
