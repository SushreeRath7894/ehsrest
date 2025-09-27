package nirmalya.aatithya.restmodule.vle.dao;

import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import nirmalya.aatithya.restmodule.ambulance.model.RestAmbulaneProfileModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.vle.model.VleProfileModel;
@Repository
public class VleProfileDao {
	
	Logger logger = LoggerFactory.getLogger(VleProfileDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@SuppressWarnings("unchecked")
	public JsonResponse<VleProfileModel> viewvleHomeAdressDao(String id) {
		logger.info("Method : viewvleHomeAdressDao starts");

		VleProfileModel req = new VleProfileModel();
		JsonResponse<VleProfileModel> resp = new JsonResponse<VleProfileModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_view_home_address")
					.setParameter("doctOrId", id).getResultList();

			for (Object[] m : x) {
				VleProfileModel reqEdit = new VleProfileModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
						m[7], m[8], m[9], m[10], m[11], m[12], m[13], m[14], m[15], m[16]);

				req = reqEdit;

			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : viewvleHomeAdressDao ends");

		return resp;
	}

	@SuppressWarnings("unchecked")
	public JsonResponse<VleProfileModel> editvleHomeAdressDao(String id) {
		logger.info("Method : editvleHomeAdressDao starts");

		VleProfileModel req = new VleProfileModel();
		JsonResponse<VleProfileModel> resp = new JsonResponse<VleProfileModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("vle_edit_home_address")
					.setParameter("doctOrId", id).getResultList();

			for (Object[] m : x) {
				VleProfileModel reqEdit = new VleProfileModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
						m[7], m[8], m[9], m[10], m[11], m[12], m[13], m[14], m[15], m[16]);

				req = reqEdit;

			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : editvleHomeAdressDao ends");

		return resp;
	}
	
	public JsonResponse<Object> addVleContactDetailsDao(VleProfileModel VveProfileModel) {
		logger.info("Method : addVleContactDetailsDao starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		try {
			if (VveProfileModel.getDoctorId() == null) {
				em.createNamedStoredProcedureQuery("doctor_profile_add")

						.setParameter("p_insuranceCompany", VveProfileModel.getAddress())

						.execute();
			} else {
				System.out.println("VveProfileModel========"+VveProfileModel);
				em.createNamedStoredProcedureQuery("vle_contact_details_modify")
						.setParameter("p_doctorId", VveProfileModel.getDoctorId())
						.setParameter("p_country", VveProfileModel.getCountry())
						.setParameter("p_state", VveProfileModel.getState())
						.setParameter("p_district", VveProfileModel.getDistrict())
						.setParameter("p_city", VveProfileModel.getCity())
						.setParameter("p_address", VveProfileModel.getAddress())
						.setParameter("p_zipCode", VveProfileModel.getZipCode())
						.setParameter("p_mobile", VveProfileModel.getMobile())
						.setParameter("p_office", VveProfileModel.getOffice())
						.setParameter("p_email", VveProfileModel.getEmail())
						
						.setParameter("p_village", VveProfileModel.getVillageName())
						.setParameter("p_block", VveProfileModel.getBlockName())
						.setParameter("p_location", VveProfileModel.getLocationName())

						.execute();
				
				System.out.println("VveProfileModel"+VveProfileModel);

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
		logger.info("Method : addVleContactDetailsDao ends");
		return resp;
	}
	
}
