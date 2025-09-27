package nirmalya.aatithya.restmodule.patient.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestOrganDonationModel;

@Repository
public class OrganDonationDao {
	Logger logger = LoggerFactory.getLogger(OrganDonationDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	
	/** For Blood Group DropDown **/
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getBloodGroupList() {
		// TODO Auto-generated method stub
		List<DropDownModel> list = new ArrayList<DropDownModel>();
		List<Object[]> x = em.createNamedStoredProcedureQuery("user_bloodGroup_list").getResultList();
		try {
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				list.add(dropDownModel);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	/** For Relation DropDown **/
	@SuppressWarnings("unchecked")
	public List<DropDownModel> getRelationList() {
		// TODO Auto-generated method stub
		List<DropDownModel> list = new ArrayList<DropDownModel>();
		List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_emercontact_drpdwn_details")
				.getResultList();
		try {
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				System.out.println("@@@@@@@@@@@@" + dropDownModel);
				list.add(dropDownModel);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	/*
	 * Save Organ Donor Details
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<RestOrganDonationModel> saveOrganDonorDetails(RestOrganDonationModel organDonorModel) {
		logger.info("Method : addOrganDonorDetails Dao starts");

		JsonResponse<RestOrganDonationModel> resp = new JsonResponse<RestOrganDonationModel>();

		String date = null;

		if (organDonorModel.getDob() != null && organDonorModel.getDob() != "") {
			date = organDonorModel.getDob();
		}
		// donor details list

		String donorDetails = "('" + organDonorModel.getDonorName() + "','" + organDonorModel.getDonorType() + "','"
				+ organDonorModel.getTypeUserName() + "','" + date + "'," + organDonorModel.getAge() + ","
				+ organDonorModel.getBldGr() + ",'" + organDonorModel.getMob() + "','" + organDonorModel.getEmail()
				+ "','" + organDonorModel.getAddress() + "','" + organDonorModel.getPatientId() + "')";


		Boolean validation = true;

		String organList = "";
		// Organ or Tissue List
		if (organDonorModel.getOrganList().size() > 0 || organDonorModel.getTissueList().size() > 0) {

			for (String m : organDonorModel.getOrganList()) {
				organList = organList + "(var_donorid," + m + ",pat_id),";

			}

			for (String m : organDonorModel.getTissueList()) {
				organList = organList + "(var_donorid," + m + ",pat_id),";

			}
			organList = organList.substring(0, organList.length() - 1);

		} else {
			resp.setCode("failed");
			resp.setMessage("Tissue List Or Organ List Required");
			validation = false;
		}
		System.out.println("organList@" + organList);

		// witness List
		String witnessList = "";
		System.out.println("Witness Size" + organDonorModel.getWitnessList().size());
		if (organDonorModel.getWitnessList().size() > 0) {
			for (RestOrganDonationModel m : organDonorModel.getWitnessList()) {
				witnessList = witnessList + "(var_donorid,pat_id,\'" + m.getDonorName() + "\',\'" + m.getDonorType()
						+ "\',\'" + m.getTypeUserName() + "\',\'" + m.getMob() + "\',\'" + m.getEmail() + "\',"
						+ m.getAge() + ",\'" + m.getAddress() + "\',pat_id," + m.getRelation() + "),";
			}
			witnessList = witnessList.substring(0, witnessList.length() - 1);

		} else {
			resp.setCode("failed");
			resp.setMessage("Witness List Required");
			validation = false;
		}

		System.out.println("witnessList#" + witnessList);
		if (validation) {
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("post_organ_details")
						.setParameter("donordetails", donorDetails)
						.setParameter("organlist", organList)
						.setParameter("witnesslist", witnessList)
						.setParameter("patient_id", organDonorModel.getPatientId()).getResultList();
				resp.setCode("success");
					System.out.println("EWEWG"+witnessList);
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
		}else {
			try {			
				List<Object[]> x = em.createNamedStoredProcedureQuery("post_organ_details_modify")
					.setParameter("donordetails", donorDetails)
					.setParameter("organlist", organList)
					.setParameter("witnesslist", witnessList)
					.setParameter("patient_id", organDonorModel.getPatientId()).getResultList();
			resp.setCode("success");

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
		logger.info("Method : addOrganDonorDetails Dao ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	public RestOrganDonationModel getOrganDobationPdf(String id) {
		logger.info("Method : getOrganDobationPdf starts");
		RestOrganDonationModel patientdetails = new RestOrganDonationModel();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("view_organDonor_details")
					.setParameter("userid", id).getResultList();
			for (Object[] m : x) {

				RestOrganDonationModel reqemp = new RestOrganDonationModel(m[0], m[1], m[2], m[3], m[4], m[5],
						m[6], m[7], m[8],m[9],m[10],m[11]);
				patientdetails = reqemp;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("getOrganDobationPdf------"+patientdetails);
		logger.info("Method : getOrganDobationPdf ends");

		return patientdetails;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getOrganLists(String id) {
		logger.info("Method : getOrganLists Dao starts");

		List<DropDownModel> testnameList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("organ_list_id").setParameter("userid", id)
					.getResultList();
		
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				testnameList.add(dropDownModel);
			}
			jsonResponse.setBody(testnameList);
			
		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<DropDownModel>>> response = new ResponseEntity<JsonResponse<List<DropDownModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println("testnameList------"+testnameList);
		logger.info("Method : getOrganLists Dao ends");

		return response;
	}

	
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getTissueLists(String id) {
		logger.info("Method : getTissueLists Dao starts");

		List<DropDownModel> testnameList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("tissue_list_id").setParameter("userid", id)
					.getResultList();
			
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				testnameList.add(dropDownModel);
			}
			jsonResponse.setBody(testnameList);
			
		
		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<DropDownModel>>> response = new ResponseEntity<JsonResponse<List<DropDownModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println("testnameList------"+testnameList);
		logger.info("Method : getTissueLists Dao ends");

		return response;
	}
	
	/*
	 * view Vitals
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<RestOrganDonationModel>> viewOrganDonation(String id) {
		logger.info("Method : viewOrganDonation starts"+id);

		RestOrganDonationModel req = new RestOrganDonationModel();
		JsonResponse<RestOrganDonationModel> resp = new JsonResponse<RestOrganDonationModel>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_organDonor_details")
					.setParameter("userid", id).getResultList();
			for (Object[] m : x) {

				RestOrganDonationModel reqemp = new RestOrganDonationModel(m[0], m[1], m[2], m[3], m[4], m[5],
						m[6], m[7], m[8],m[9],m[10],m[11]);
				req = reqemp;
			}
			resp.setBody(req);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("cfcfc"+resp);
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<RestOrganDonationModel>> response = new ResponseEntity<JsonResponse<RestOrganDonationModel>>(
				resp, responseHeaders, HttpStatus.CREATED);
		
		logger.info("Method : viewOrganDonation ends");
		return response;
	}
	
	/*
	 * view Witness
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<RestOrganDonationModel>>> viewOrganDonationWitness(String id) {
		logger.info("Method : viewOrganDonationWitness starts");

		List<RestOrganDonationModel> req = new ArrayList<RestOrganDonationModel>();
		JsonResponse<List<RestOrganDonationModel>> resp = new JsonResponse<List<RestOrganDonationModel>>();

		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("view_organDonor_witness")
					.setParameter("userid", id).getResultList();
			for (Object[] m : x) {

				RestOrganDonationModel reqemp = new RestOrganDonationModel(null, null, null, null, null, null,
						null, null, m[0], m[1], null ,m[2], m[4], m[3], m[5], m[6], m[7]);
				
				
				/*
				 * Object donorName,Object dob,Object age,Object bldGr,Object email,Object
				 * mob,Object address,Object fullAddress, Object wittness1NameId,Object
				 * wittness1PersonId,Object relationid,Object wittness1ageId,Object
				 * wittness1emailId,Object wittness1mobileNoId,Object wittness1addressId, Object
				 * donorId,Object organId
				 */
				req.add(reqemp);
			}
			
			resp.setBody(req);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("MyResponseHeader", "MyValue");

		ResponseEntity<JsonResponse<List<RestOrganDonationModel>>> response = new ResponseEntity<JsonResponse<List<RestOrganDonationModel>>>(
				resp, responseHeaders, HttpStatus.CREATED);
		logger.info("Method : viewOrganDonationWitness ends"+response);
		return response;
	}
}
