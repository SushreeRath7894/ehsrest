package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.GeneratePatientMedicalDataUploadParameter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDocumentModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicalUploadModel;

@Repository
public class RestPatientMedicalDataUploadDao {
	Logger logger = LoggerFactory.getLogger(RestPatientMedicalDataUploadDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	/*
	 * DAO Function to Add Document Upload
	 *
	 */

	@SuppressWarnings({ "unused" })
	public ResponseEntity<JsonResponse<List<RestPatientMedicalUploadModel>>> restaddPatientDataUpload(
			List<RestPatientMedicalUploadModel> patientMedicalUploadModel) {
		System.out.println(" restaddPatientDataUpload " + patientMedicalUploadModel);
		logger.info("Method : restaddPatientDataUpload starts");
		boolean validation = true;
		RestPatientMedicalUploadModel req = new RestPatientMedicalUploadModel();
		req = patientMedicalUploadModel.get(0);
		JsonResponse<List<RestPatientMedicalUploadModel>> resp = new JsonResponse<List<RestPatientMedicalUploadModel>>();

		List<RestPatientMedicalUploadModel> listData = new ArrayList<RestPatientMedicalUploadModel>();
		List<RestPatientMedicalUploadModel> docList = new ArrayList<RestPatientMedicalUploadModel>();
		resp.setMessage("");
		resp.setCode("");
		String errorCode = "Field Validation Error";

		if (validation) {

			try {

				String value = GeneratePatientMedicalDataUploadParameter.getpatientDataUpload(req);
				System.out.println("value" + value);
				if (patientMedicalUploadModel.get(0).getMedUpldId() != null) {

					System.out.println("patientmodel" + patientMedicalUploadModel.get(0).getMedUpldId());
					System.out.println("patientmodel" + patientMedicalUploadModel.get(0).getMedicationId());
					em.createNamedStoredProcedureQuery("patient_medical_data_upload_add")
					.setParameter("p_pid", patientMedicalUploadModel.get(0).getMedUpldId())
					.setParameter("p_type", patientMedicalUploadModel.get(0).getMedicationId())
					.setParameter("p_documentupload", value).execute();

				}

			} catch (Exception e) {
				try {
					String[] err = serverDao.errorProcedureCall(e);
					resp.setCode(err[0]);
					resp.setMessage(err[1]);
				} catch (Exception e1) {
					e1.printStackTrace();
				}
				e.printStackTrace();
			}
		}
		resp.setBody(listData);
		ResponseEntity<JsonResponse<List<RestPatientMedicalUploadModel>>> response = new ResponseEntity<JsonResponse<List<RestPatientMedicalUploadModel>>>(
				resp, HttpStatus.CREATED);
		logger.info("Method : restaddPatientDataUpload ends");
		return response;

	}

	/**
	 * DAO Function for Edit/View
	 *
	 */

	@SuppressWarnings({ "unchecked" })
	public JsonResponse<List<RestPatientMedicalUploadModel>> patientMedicalview(String id, String type) {
		logger.info("Method : patientMedicalview Dao starts");
		JsonResponse<List<RestPatientMedicalUploadModel>> resp = new JsonResponse<List<RestPatientMedicalUploadModel>>();
		List<RestPatientMedicalUploadModel> patientdetails = new ArrayList<RestPatientMedicalUploadModel>();

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_medicaldata_upload_view")
					.setParameter("patientid", id).setParameter("type", type).getResultList();

			for (Object[] m : x) {

				RestPatientMedicalUploadModel reqEdit = new RestPatientMedicalUploadModel(m[0], m[1].toString());
				patientdetails.add(reqEdit);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (patientdetails.isEmpty()==false) {
			List<RestPatientDocumentModel> doclist = new ArrayList<RestPatientDocumentModel>();
			String medType = patientdetails.get(0).getMedicationId();

			try {

				List<Object[]> x1 = em.createNamedStoredProcedureQuery("patient_medicaldata_upload_view_details")
						.setParameter("patientid", id).setParameter("type", medType).getResultList();
				for (Object[] m : x1) {

					RestPatientDocumentModel doc = new RestPatientDocumentModel(m[0], m[1], null, null);
					doclist.add(doc);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			patientdetails.get(0).setDocumentList(doclist);
		} /*
			 * else { resp.setMessage("Unsuccess"); }
			 */
		resp.setBody(patientdetails);

		System.out.println("resp========" + resp);

		logger.info("Method : patientMedicalview ends");
		return resp;

	}

}