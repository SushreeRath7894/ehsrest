package nirmalya.aatithya.restmodule.chemist.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.chemist.model.RestChemistManageMedicineModel;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDetailsNewModel;


@Repository
public class RestChemistManageMedicineDao {
	Logger logger = LoggerFactory.getLogger(RestChemistManageMedicineDao.class);
	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;
	
	/**
	 * 
	 * AutoSearch For Ambulance
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestChemistManageMedicineModel>>> getMedicineListAutoSearch(String id) {
		logger.info("Method : getMedicineListAutoSearch starts");
		List<RestChemistManageMedicineModel> itemNameList = new ArrayList<RestChemistManageMedicineModel>();
		JsonResponse<List<RestChemistManageMedicineModel>> resp = new JsonResponse<List<RestChemistManageMedicineModel>>();

		logger.info("getMedicineListAutoSearch: " + id);
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_chemist_medicinelist_autosearch")
					.setParameter("searchValue", id).getResultList();

			for (Object[] m : x) {

				RestChemistManageMedicineModel reqemp = new RestChemistManageMedicineModel(m[0], m[1]);
				itemNameList.add(reqemp);
			}
			resp.setBody(itemNameList);
			logger.info("getMedicineListAutoSearch: " + resp);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getMedicineListAutoSearch: " + e.getMessage());
		}
		ResponseEntity<JsonResponse<List<RestChemistManageMedicineModel>>> response = new ResponseEntity<JsonResponse<List<RestChemistManageMedicineModel>>>(
				resp, HttpStatus.CREATED);
		logger.info("Method : getAmbulanceListAutoSearch ends");
		return response;
	}

	/* view Medicine Stock details */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestChemistManageMedicineModel>> viewMedicineStockData(String id, String uid) {
		logger.info("Method in Dao: viewMedicineStockData ends");
		List<RestChemistManageMedicineModel> res = new ArrayList<RestChemistManageMedicineModel>();
		JsonResponse<List<RestChemistManageMedicineModel>> resp = new JsonResponse<List<RestChemistManageMedicineModel>>();

		logger.info("viewMedicineStockData: " + id);
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("view_medicine_stockdata").setParameter("id", id)
					.setParameter("uid", uid).getResultList();

			for (Object[] m : x) {

				RestChemistManageMedicineModel reqemp = new RestChemistManageMedicineModel(m[0], m[1], m[2], m[3], m[4],
						m[5], m[6], m[7], m[8]);
				res.add(reqemp);
			}
			resp.setBody(res);
			logger.info("viewMedicineStockData: " + resp);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("viewMedicineStockData: " + e.getMessage());
		}

		logger.info("Method in Dao: viewMedicineStockData ends");
		return resp;
	}

	/*
	 * chemist medicine save
	 */
	public ResponseEntity<JsonResponse<RestChemistManageMedicineModel>> manageMedicineSave(
			RestChemistManageMedicineModel restChemistManageMedicineModel) {
		logger.info("Method : manageMedicineSave starts");

		JsonResponse<RestChemistManageMedicineModel> resp = new JsonResponse<RestChemistManageMedicineModel>();
		try {
			logger.info("manageMedicineSave: " + restChemistManageMedicineModel);

			em.createNamedStoredProcedureQuery("save_medicine_details")
					.setParameter("pid", restChemistManageMedicineModel.getPharmacyId())
					.setParameter("mid", restChemistManageMedicineModel.getMedicineId())
					.setParameter("stripprice", restChemistManageMedicineModel.getStripPrice())
					.setParameter("disc", restChemistManageMedicineModel.getDiscount())
					.setParameter("batchno", restChemistManageMedicineModel.getBatchNo())
					.setParameter("manfacdt", restChemistManageMedicineModel.getManufacturingDate())
					.setParameter("expdt", restChemistManageMedicineModel.getExpiryDate())
					.setParameter("manfacno", restChemistManageMedicineModel.getManufacturingNo())
					.setParameter("stripqua", restChemistManageMedicineModel.getStripQuantity())
					.setParameter("medstock", restChemistManageMedicineModel.getMedicineStock()).execute();
			
		} catch (Exception e) {

			try {
				String[] err = serverDao.errorProcedureCall(e);

				resp.setCode(err[0]);
				resp.setMessage(err[1]);

			} catch (Exception e1) {
				e1.printStackTrace();
				logger.error("manageMedicineSave: " + e1.getMessage());
			}
		}
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		/*
		 * ResponseEntity<JsonResponse<RestChemistManageMedicineModel>> response = new
		 * ResponseEntity<JsonResponse<RestChemistManageMedicineModel>>(
		 * HttpStatus.CREATED);
		 */
		ResponseEntity<JsonResponse<RestChemistManageMedicineModel>> response = new ResponseEntity<JsonResponse<RestChemistManageMedicineModel>>(
				resp, responseHeaders, HttpStatus.CREATED);


		logger.info("Method : manageMedicineSave ends");
		return response;
	}
	

	/*
	 * view Medicine List
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestChemistManageMedicineModel>> viewMedicineList(String id) {
		logger.info("Method in Dao: viewMedicineList ends");
		List<RestChemistManageMedicineModel> res = new ArrayList<RestChemistManageMedicineModel>();
		JsonResponse<List<RestChemistManageMedicineModel>> resp = new JsonResponse<List<RestChemistManageMedicineModel>>();

		logger.info("viewMedicineList: " + id);
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("view_chemist_medicine_list").setParameter("id", id)
					.getResultList();

			for (Object[] m : x) {

				RestChemistManageMedicineModel reqemp = new RestChemistManageMedicineModel(m[0], m[1], m[2], m[3], m[4],
						m[5], m[6], m[7], m[8]);
				res.add(reqemp);
			}
			resp.setBody(res);
			logger.info("viewMedicineList: " + resp);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method in Dao: viewMedicineList ends");
		return resp;
	}
	
}
