package nirmalya.aatithya.restmodule.patient.dao;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.persistence.EntityManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.common.utils.LabTestGenerateParameter;
import nirmalya.aatithya.restmodule.lab.model.HealthCheckUpRestModel;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.patient.model.PatientDashboardRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestMedicationCemistModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientBloodBankModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientDetailsNewModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientRequestAmbulanceModel;
import nirmalya.aatithya.restmodule.util.StringUtil;
@Repository
public class PatientDashboardDao {
	Logger logger = LoggerFactory.getLogger(PatientDashboardDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	
	
	/*
	 * For DashBoard Profile
	 */
	@SuppressWarnings("unchecked")
	public JsonResponse<PatientDashboardRestModel> editDashBoardProfile(String id) {
		logger.info("Method : editDashBoardProfile starts");

		PatientDashboardRestModel req = new PatientDashboardRestModel();
		JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();
		

		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("patient_dashboard_profile_bloodgroup")
					.setParameter("dashboardID", id)
					.getResultList();
			for (Object[] m : x) {
				
				PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(null,m[0],m[1],m[2],m[3],m[4]
						,m[5],m[6],m[7],null);
				req=reqEdit;	
				
			}
			resp.setBody(req);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : editDashBoardProfile ends");
		
		return resp;
	}
	  //Dashboard Insurance
	  
		@SuppressWarnings("unchecked")
		public JsonResponse<PatientDashboardRestModel> dashboardInsurance(String id) {
			logger.info("Method : dashboardInsurance starts");

			PatientDashboardRestModel req = new PatientDashboardRestModel();
			JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_Insurancet")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {

					PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(m[0], m[1],m[2]);
					req = reqEdit;

				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : dashboardInsurance ends");

			return resp;
		}
		 //Dashboard Allergy
		  
		@SuppressWarnings("unchecked")
		public JsonResponse<PatientDashboardRestModel> dashboardAllergy(String id) {
			logger.info("Method : dashboardAllergy starts");

			PatientDashboardRestModel req = new PatientDashboardRestModel();
			JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("patient_dash_board_allergy")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {

					PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(m[0], m[1],m[2],null);
					req = reqEdit;

				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : dashboardAllergy ends");

			return resp;
		}
		
		
		@SuppressWarnings("unchecked")
		public JsonResponse<PatientDashboardRestModel> editDashBoardEmergencyContact(String id) {
			logger.info("Method : editDashBoardEmergencyContact starts");

			PatientDashboardRestModel req = new PatientDashboardRestModel();
			JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("patient_editDashBoardEmergencyContact")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {

					PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(m[0],m[1],m[2],m[3],null,null);
					req = reqEdit;


				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : editDashBoardProfile ends");

			return resp;
		}
		
	
		@SuppressWarnings("unchecked")
		public JsonResponse<List<PatientDashboardRestModel>> dashboardTestReportn(String id) {
			logger.info("Method : dashboardTestReportn starts");

			List<PatientDashboardRestModel> req = new ArrayList<PatientDashboardRestModel>();
			JsonResponse<List<PatientDashboardRestModel>> resp = new JsonResponse<List<PatientDashboardRestModel>>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_test_report")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {
					PatientDashboardRestModel reqEdit =  new  PatientDashboardRestModel(m[0].toString(),m[1]);
					req.add(reqEdit);

				}
				resp.setBody(req);

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : dashboardTestReportn ends");
			return resp;
		}
		/**
		 * for Medication list
		 *
		 * @return
		 */
		@SuppressWarnings("unchecked")
		public List<PatientDashboardRestModel> getBooking1(String id) {

			logger.info("Method : getBooking starts");

			List<PatientDashboardRestModel> employmentList = new ArrayList<PatientDashboardRestModel>();

			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_medication")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {
					
					PatientDashboardRestModel dropDownModel = new PatientDashboardRestModel(m[0],m[1],m[2],m[3],m[4]);
					employmentList.add(dropDownModel);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : getBooking ends");
			return employmentList;
		} 
		
		//Dashboard Appointment
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<PatientDashboardRestModel>> dashboardAppointment(String id) {
			logger.info("Method : dashboardAppointment starts");
			List<PatientDashboardRestModel> req = new ArrayList<PatientDashboardRestModel>();
			JsonResponse<List<PatientDashboardRestModel>> resp = new JsonResponse<List<PatientDashboardRestModel>>();

			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_appointment")
						.setParameter("dashboardID", id).getResultList();
				for (Object[] m : x) {

					PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(m[0], m[1].toString(), m[2], m[3],
							m[4],null, null,null,null);
					req.add(reqEdit);

				}
				resp.setBody(req);
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : dashboardAppointment ends");

			return resp;
		}
		
		
		//Dashboard Family Doctors
				@SuppressWarnings("unchecked")
				public JsonResponse<PatientDashboardRestModel> dashboardFamilyDoctors(String id) {
					logger.info("Method : dashboardFamilyDoctors starts");

					PatientDashboardRestModel req = new PatientDashboardRestModel();
					JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();
					

					try {

						List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_family_doctors").setParameter("dashboardID", id)
								.getResultList();
						for (Object[] m : x) {	
							
							PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(m[0],m[1],m[2],null,null,
									null,null,null,null,null,null,null);
							req=reqEdit;				
							
						}
						resp.setBody(req);
					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : dashboardFamilyDoctors ends");
					
					return resp;
				}	
				
				
				
				
				//Dashboard Medical Condition Name
				@SuppressWarnings("unchecked")
				public JsonResponse<PatientDashboardRestModel> dashboardMedCondtnName(String id) {
					logger.info("Method : dashboardFamilyDoctors starts");

					PatientDashboardRestModel req = new PatientDashboardRestModel();
					JsonResponse<PatientDashboardRestModel> resp = new JsonResponse<PatientDashboardRestModel>();
					

					try {

						List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_medical_condition").setParameter("dashboardID", id)
								.getResultList();
						for (Object[] m : x) {	
							
							PatientDashboardRestModel reqEdit = new PatientDashboardRestModel(null,null,null,null,null,
									null,null,null,null,null,m[0],m[1]);
							req=reqEdit;				
							
							
						}
						resp.setBody(req);
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					logger.info("Method : dashboardMedCondtnName ends");
					
					return resp;
				}			
				/**
				 * Dao Appointment
				 *
				 * @return
				 */
				
				@SuppressWarnings("unchecked")
				public List<PatientDashboardRestModel> appointmentCount(String id) {

					logger.info("Method : appointmentCount starts");

					List<PatientDashboardRestModel> employmentList = new ArrayList<PatientDashboardRestModel>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_count_appointment")
								.setParameter("dashboardid", id).getResultList();
						for (Object[] m : x) {
							PatientDashboardRestModel dropDownModel = new PatientDashboardRestModel(m[0], m[1], null,
									m[2], m[3], m[4], null, null, null, null, null, null, null);
							employmentList.add(dropDownModel);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : appointmentCount ends");

					return employmentList;
				}
				/*
				 * View Allergy
				 * 
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientDetailsNewModel>> allergyDashboardViewDao(String id) {
					logger.info("Method : allergyDashboardViewDao starts");

					List<RestPatientDetailsNewModel> getAllemployee = new ArrayList<RestPatientDetailsNewModel>();
					JsonResponse<List<RestPatientDetailsNewModel>> resp = new JsonResponse<List<RestPatientDetailsNewModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_view_patient_details_alergy")
								.setParameter("userid", id).getResultList();

						for (Object[] m : x) {

							RestPatientDetailsNewModel reqemp = new RestPatientDetailsNewModel(null, m[0], null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, m[1], null, m[2],
									null, m[3], null, m[4], m[5], null, null, null, null, null, null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null,null,null,null);
							getAllemployee.add(reqemp);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}

					resp.setBody(getAllemployee);
					logger.info("Method : allergyDashboardViewDao ends");
					return resp;
				}
				/*
				 * drop down for allergyName
				 */
				@SuppressWarnings("unchecked")
				public List<DropDownModel> getallerNamelistDashboardDao() {
					logger.info("Method : getallerNamelist starts");

					List<DropDownModel> alernameList = new ArrayList<DropDownModel>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_allername_drpdwn_details")
								.getResultList();

						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
							alernameList.add(dropDownModel);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getallerNamelist ends");
					return alernameList;
				}

				/*
				 * drop down for allergyType
				 */
				@SuppressWarnings("unchecked")
				public List<DropDownModel> getallertypelistDashboardDao() {
					logger.info("Method : getallertypelist starts");

					List<DropDownModel> alernameList = new ArrayList<DropDownModel>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_patient_allertype_drpdwn_details")
								.getResultList();

						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
							alernameList.add(dropDownModel);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}

					logger.info("Method : getallertypelist ends");
					return alernameList;
				}	
				
				/*
				 * save patient allergy
				 * 
				 */

				public ResponseEntity<JsonResponse<RestPatientDetailsNewModel>> savedpatallergyDashboardDao(
						RestPatientDetailsNewModel restPatientDetailsNewModel) {
					logger.info("Method : savedpatallergy starts");

					JsonResponse<RestPatientDetailsNewModel> resp = new JsonResponse<RestPatientDetailsNewModel>();
					try {

						if (restPatientDetailsNewModel.getUserId() != null) {

							em.createNamedStoredProcedureQuery("user_patient_details_alergy_add")
									.setParameter("p_id", restPatientDetailsNewModel.getUserId())
									.setParameter("p_alernm", restPatientDetailsNewModel.getAllerNameId())
									.setParameter("p_alertype", restPatientDetailsNewModel.getAlergenTypeId())
									.setParameter("p_alerseverty", restPatientDetailsNewModel.getAllerSeverity())
									.setParameter("p_alerrect", restPatientDetailsNewModel.getAllerRection())
									.setParameter("p_alerupdatedby", restPatientDetailsNewModel.getDrUpdatedby())

									.execute();

						}

					} catch (Exception e) {
						try {
							String[] err = serverDao.errorProcedureCall(e);

							resp.setCode(err[0]);
							resp.setMessage(err[1]);

						} catch (Exception e1) {
							e1.printStackTrace();
						}
					}

					HttpHeaders responseHeaders = new HttpHeaders();
					responseHeaders.set("MyResponseHeader", "MyValue");

					ResponseEntity<JsonResponse<RestPatientDetailsNewModel>> response = new ResponseEntity<JsonResponse<RestPatientDetailsNewModel>>(
							resp, responseHeaders, HttpStatus.CREATED);

					logger.info("Method : savedpatallergy ends");
					return response;
				}		
				
				/*
				 * view Vitals
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientDetailsNewModel>> editpatientvitalsignnewdashboardDao(String id) {
					logger.info("Method : editpatientvitalsignnew starts");

					List<RestPatientDetailsNewModel> getAllemployee = new ArrayList<RestPatientDetailsNewModel>();
					JsonResponse<List<RestPatientDetailsNewModel>> resp = new JsonResponse<List<RestPatientDetailsNewModel>>();

					try {

						// Integer id2 = Integer.parseInt(id);
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_edit_patient_vitalsign_details")
								.setParameter("userid", id).getResultList();

						for (Object[] m : x) {
							
							RestPatientDetailsNewModel reqemp = new RestPatientDetailsNewModel(null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null,null, m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], m[9], null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null,
									null, null, null,null,null,null);
							getAllemployee .add(reqemp);
								
							}

						
						resp.setBody(getAllemployee);
					} catch (Exception e) {
						e.printStackTrace();
					}

					HttpHeaders responseHeaders = new HttpHeaders();
					responseHeaders.set("MyResponseHeader", "MyValue");

					resp.setBody(getAllemployee);
					logger.info("Method : allergyDashboardViewDao ends");
					return resp;
				}
				/*
				 * save patient vitals
				 * 
				 */

				public ResponseEntity<JsonResponse<RestPatientDetailsNewModel>> savevitalsDashboardDao(
						RestPatientDetailsNewModel restPatientDetailsNewModel) {
					logger.info("Method : savedpatallergy starts");

					JsonResponse<RestPatientDetailsNewModel> resp = new JsonResponse<RestPatientDetailsNewModel>();
					try {

						if (restPatientDetailsNewModel.getUserId() == null) {

							em.createNamedStoredProcedureQuery("patient_details_vitals_add")

									.setParameter("actual_value1", restPatientDetailsNewModel.getHeightId())

									.setParameter("actual_value2", restPatientDetailsNewModel.getWeightid())

									.setParameter("actual_value3", restPatientDetailsNewModel.getBmi())

									.setParameter("actual_value4", restPatientDetailsNewModel.getTempCs())

									.setParameter("actual_value5", restPatientDetailsNewModel.getBldpsr())

									.setParameter("actual_value6", restPatientDetailsNewModel.getSysDis())

									.setParameter("actual_value7", restPatientDetailsNewModel.getPulseMin())

									.setParameter("actual_value8", restPatientDetailsNewModel.getRespBpm())

									.setParameter("actual_value9", restPatientDetailsNewModel.getOxygenPer())
									
									.setParameter("actual_value10", restPatientDetailsNewModel.getTempFah())

									.execute();

						} else {

							em.createNamedStoredProcedureQuery("patient_details_vitals_modify")
									.setParameter("p_id", restPatientDetailsNewModel.getUserId())
									.setParameter("actual_value1", restPatientDetailsNewModel.getHeightId())

									.setParameter("actual_value2", restPatientDetailsNewModel.getWeightid())

									.setParameter("actual_value3", restPatientDetailsNewModel.getBmi())

									.setParameter("actual_value4", restPatientDetailsNewModel.getTempCs())

									.setParameter("actual_value5", restPatientDetailsNewModel.getBldpsr())

									.setParameter("actual_value6", restPatientDetailsNewModel.getSysDis())

									.setParameter("actual_value7", restPatientDetailsNewModel.getPulseMin())

									.setParameter("actual_value8", restPatientDetailsNewModel.getRespBpm())

									.setParameter("actual_value9", restPatientDetailsNewModel.getOxygenPer())
									
									.setParameter("actual_value10", restPatientDetailsNewModel.getTempFah())
									
									.getResultList();
							
						}

					} catch (Exception e) {
						try {
							String[] err = serverDao.errorProcedureCall(e);

							resp.setCode(err[0]);
							resp.setMessage(err[1]);

						} catch (Exception e1) {
							e1.printStackTrace();
						}
					}

					HttpHeaders responseHeaders = new HttpHeaders();
					responseHeaders.set("MyResponseHeader", "MyValue");

					ResponseEntity<JsonResponse<RestPatientDetailsNewModel>> response = new ResponseEntity<JsonResponse<RestPatientDetailsNewModel>>(
							resp, responseHeaders, HttpStatus.CREATED);
					logger.info("Method : savedpatallergy ends");
					return response;
				}		
		
				
				/*
				 * AutoSearch for Family Details	
				 */
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<RestPatientRequestAmbulanceModel>>> getAmbulanceListAutoSearch(String id) {
					logger.info("Method : getAmbulanceListAutoSearch starts");
					List<RestPatientRequestAmbulanceModel> itemNameList = new ArrayList<RestPatientRequestAmbulanceModel>();
					JsonResponse<List<RestPatientRequestAmbulanceModel>> resp = new JsonResponse<List<RestPatientRequestAmbulanceModel>>();
				

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_autoserach_ambulance_owner").setParameter("searchValue", id)
								.getResultList();
						
						for (Object[] m : x) {
							
							RestPatientRequestAmbulanceModel reqemp = new RestPatientRequestAmbulanceModel(m[0],m[1]);
							itemNameList.add(reqemp);
						}
						resp.setBody(itemNameList);
					} catch (Exception e) {
						e.printStackTrace();
					}
					ResponseEntity<JsonResponse<List<RestPatientRequestAmbulanceModel>>> response = new ResponseEntity<JsonResponse<List<RestPatientRequestAmbulanceModel>>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : getAmbulanceListAutoSearch ends");
					return response;
				}
				/*
				 * DAO Function to Add Ambulance Request
				 *
				 */

				@SuppressWarnings({ "unused" })
				public ResponseEntity<JsonResponse<RestPatientRequestAmbulanceModel>> savepatientAmbulanceRequestDao(
						RestPatientRequestAmbulanceModel restPatientRequestAmbulanceModel) {
					logger.info("Method : restadddrDocumentUpload starts"+restPatientRequestAmbulanceModel);
					
					JsonResponse<RestPatientRequestAmbulanceModel> resp = new JsonResponse<RestPatientRequestAmbulanceModel>();

						try {
							
							
							  if (restPatientRequestAmbulanceModel.getPatientId() != null) {
							 String id2 = DateFormatter.getStringDate(restPatientRequestAmbulanceModel.getDateId());							 System.out.println("dateeeeeeeeeeeeeeeeeeeeeeeeeee---------------"+id2);
							  em.createNamedStoredProcedureQuery("patient_ambulance_request_save")
							  .setParameter("p_pid", restPatientRequestAmbulanceModel.getPatientId())
							  .setParameter("p_ambid", restPatientRequestAmbulanceModel.getAmbulanceId())
							  .setParameter("p_ambname",restPatientRequestAmbulanceModel.getAmbulaneOwnerName())
							  .setParameter("p_ftmdest", restPatientRequestAmbulanceModel.getFrmDestination())
							  .setParameter("p_todest", restPatientRequestAmbulanceModel.getToDestination())
							  .setParameter("p_patnote", restPatientRequestAmbulanceModel.getPatientNote())
							  .setParameter("p_dateid", id2) 
							 // .setParameter("p_status", restPatientRequestAmbulanceModel.getStatus())
							  
							  .execute();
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
					
						HttpHeaders responseHeaders = new HttpHeaders();
						responseHeaders.set("MyResponseHeader", "MyValue");
;
					ResponseEntity<JsonResponse<RestPatientRequestAmbulanceModel>> response = new ResponseEntity<JsonResponse<RestPatientRequestAmbulanceModel>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : restadddrDocumentUpload ends");
					return response;

				}
/*
 * view Ambulance Requests
 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientRequestAmbulanceModel>> viewAmbulancaRequestDao(String id,String place) {
					logger.info("Method :viewAmbulancaRequest Dao Starts");

					List<RestPatientRequestAmbulanceModel> getAllemployee = new ArrayList<RestPatientRequestAmbulanceModel>();
					JsonResponse<List<RestPatientRequestAmbulanceModel>> resp = new JsonResponse<List<RestPatientRequestAmbulanceModel>>();

					try {
						String userid = null;
						if (id != null) {
							userid = new String(id);
						}
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_ambulance_request_view")
								.setParameter("userid", userid).setParameter("place", place).getResultList();

						for (Object[] m : x) {
							String data = null;
							if (m[6] != null) {
								data = m[6].toString();
							}
							RestPatientRequestAmbulanceModel reqemp = new RestPatientRequestAmbulanceModel(null,m[0],m[1],m[2],m[3],m[4],m[5],data,m[7]);
							getAllemployee.add(reqemp);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					resp.setBody(getAllemployee);
					logger.info("Method : viewAmbulancaRequest Dao Ends");
					return resp;
				}	
				
				/*
				 * View data for emergency contact
				 */
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientDetailsNewModel>> patientemercontactDashboardDao(String id) {
					logger.info("Method : Patient Emergency contact Dao Starts");

					List<RestPatientDetailsNewModel> getAllemployee = new ArrayList<RestPatientDetailsNewModel>();
					JsonResponse<List<RestPatientDetailsNewModel>> resp = new JsonResponse<List<RestPatientDetailsNewModel>>();

					try {
						//BigInteger userId = null;
						
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_edit_patient_emercontact_details")
								.setParameter("userid", id).getResultList();

						for (Object[] m : x) {

							RestPatientDetailsNewModel reqemp = new RestPatientDetailsNewModel(m[0], m[1], m[2], m[3], m[4], m[5]);
							getAllemployee.add(reqemp);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					resp.setBody(getAllemployee);
					logger.info("Method : Patient emergency contact Dao Ends");
					return resp;
				}
				/*
				 * View data for Family Doctor
				 */

				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientDetailsNewModel>> editpatientfamdocDashboardDao(String id) {
					logger.info("Method : editpatientfamdocDashboardDao starts");

					List<RestPatientDetailsNewModel> getAllemployee = new ArrayList<RestPatientDetailsNewModel>();
					JsonResponse<List<RestPatientDetailsNewModel>> resp = new JsonResponse<List<RestPatientDetailsNewModel>>();

					try {
						//BigInteger userId = null;
						
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_edit_patient_famdoc_details")
								.setParameter("userid", id).getResultList();

						for (Object[] m : x) {

							RestPatientDetailsNewModel reqemp = new RestPatientDetailsNewModel(m[0], m[1], m[2], m[3], m[4], m[5],
									null);
							getAllemployee.add(reqemp);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}

					resp.setBody(getAllemployee);
					logger.info("Method : editpatientfamdocDashboardDao ends");
					return resp;
				}	
				
				/*
				 * getBloodBankAutoSearchDao for Family Details
				 */
				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> getBloodBankAutoSearchDao(String id) {
					logger.info("Method : getBloodBankAutoSearchDao starts");
					List<RestPatientBloodBankModel> itemNameList = new ArrayList<RestPatientBloodBankModel>();
					JsonResponse<List<RestPatientBloodBankModel>> resp = new JsonResponse<List<RestPatientBloodBankModel>>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_autoserach_bloodbank_owner")
								.setParameter("searchValue", id).getResultList();

						for (Object[] m : x) {

							RestPatientBloodBankModel reqemp = new RestPatientBloodBankModel(m[0], m[1]);
							itemNameList.add(reqemp);
						}
						resp.setBody(itemNameList);
					} catch (Exception e) {
						e.printStackTrace();
					}
					ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> response = new ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : getBloodBankAutoSearchDao ends");
					return response;
				}
				/*
				 * DAO Function to Add Blood Request
				 *
				 */
				public static String generateRandom(int length) {
					Random random = new Random();
					char[] digits = new char[length];
					digits[0] = (char) (random.nextInt(9) + '1');
					for (int i = 1; i < length; i++) {
						digits[i] = (char) (random.nextInt(10) + '0');
					}
					return new String(digits);
				}
				@SuppressWarnings({ "unused", "unchecked" })
				public ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> savepatientBloodRequestDao(
						RestPatientBloodBankModel restPatientBloodBankModel) {
					logger.info("Method : savepatientBloodRequestDao starts");

					JsonResponse<List<RestPatientBloodBankModel>> resp = new JsonResponse<List<RestPatientBloodBankModel>>();
					List<RestPatientBloodBankModel> blood = new ArrayList<RestPatientBloodBankModel>();
					try {
						
						String s ="";
						//String orderid = "ORDR" + generateRandom(12);
						long nowTime = new Date().getTime();
						String orderId = "ORDR" + generateRandom(5)  + nowTime;
						s = "(" + restPatientBloodBankModel.getId() + "," + 7 + ",'" + restPatientBloodBankModel.getPatientId()+ "','" + restPatientBloodBankModel.getNote() +
								"','" + restPatientBloodBankModel.getDate() + "','" + restPatientBloodBankModel.getDate() + "','" +orderId + "', "+restPatientBloodBankModel.getBloodId()+")";
						 em.createNamedStoredProcedureQuery("patient_bloodBank_request_save")
								.setParameter("values", s).execute();
						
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

					HttpHeaders responseHeaders = new HttpHeaders();
					responseHeaders.set("MyResponseHeader", "MyValue");
					;
					ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> response = new ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : savepatientBloodRequestDao ends");
					return response;

				}

				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> viewBloodRequestDao(String userId) {
					// TODO Auto-generated method stub
					logger.info("Method : viewBloodRequestDao starts");
					JsonResponse<List<RestPatientBloodBankModel>> resp = new JsonResponse<List<RestPatientBloodBankModel>>();
					List<RestPatientBloodBankModel> blood = new ArrayList<RestPatientBloodBankModel>();
					try {
						List<Object []> x = em.createNamedStoredProcedureQuery("patient_bloodBank_request_view")
								.setParameter("patientid", userId).getResultList();
						for(Object[] m:x) {
							RestPatientBloodBankModel newlist =new RestPatientBloodBankModel(m[0], m[1], m[2],m[3],m[4]);
							blood.add(newlist);
						}
						resp.setBody(blood);
					}catch (Exception e) {
						try {
							String[] err = serverDao.errorProcedureCall(e);
							resp.setCode(err[0]);
							resp.setMessage(err[1]);
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						e.printStackTrace();
					}
					HttpHeaders responseHeaders = new HttpHeaders();
					responseHeaders.set("MyResponseHeader", "MyValue");
					;
					ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>> response = new ResponseEntity<JsonResponse<List<RestPatientBloodBankModel>>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : viewBloodRequestDao ends");
					return response;
				}
				
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestPatientDetailsNewModel>> getPatientTimeline(String id) {
					logger.info("Method : getPatientTimeline starts");

					List<RestPatientDetailsNewModel> req = new ArrayList<RestPatientDetailsNewModel>();
					JsonResponse<List<RestPatientDetailsNewModel>> resp = new JsonResponse<List<RestPatientDetailsNewModel>>();

					try {

						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_dashboard_timeline")
								.setParameter("patientid", id).getResultList();
						for (Object[] m : x) {
							RestPatientDetailsNewModel reqEdit =  new  RestPatientDetailsNewModel( null,m[0], m[1], m[2], null, null,
									null);
							req.add(reqEdit);

						}
						resp.setBody(req);

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : RestPatientDetailsNewModel ends");
					
					return resp;
				}
				
				@SuppressWarnings("unchecked")
				public JsonResponse<List<DropDownModel>> getFullAddresssDao(String drid,String type,String place) {
					logger.info("Method : getFullAddresssDao starts");
                   
			         JsonResponse<List<DropDownModel>> res = new JsonResponse<List<DropDownModel>>();
			         List<DropDownModel> getFullAddress = new ArrayList<DropDownModel> ();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("get_full_address")
								.setParameter("provider_id", drid)
								.setParameter("doctype", type)
								.setParameter("place", place).getResultList();
						
						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1],null,m[2],null);
							getFullAddress.add(dropDownModel);
						}
						
					} catch (Exception e) {
						try {
							String[] err = serverDao.errorProcedureCall(e);
							res.setCode(err[0]);
							res.setMessage(err[1]);
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						e.printStackTrace();
					}
					res.setBody(getFullAddress);
					logger.info("Method : getFullAddresssDao ends");
					
					return res;
				}
				
				@SuppressWarnings("unchecked")
				public List<DropDownModel> getDoctorList() {
					logger.info("Method : getDoctorList starts");

					List<DropDownModel> getDoctorList = new ArrayList<DropDownModel>();

					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_get_doctor_list").getResultList();
						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
							getDoctorList.add(dropDownModel);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : getDoctorList ends");
					return getDoctorList;
				}
				
				@SuppressWarnings("unchecked")
				public JsonResponse<List<DropDownModel>> getPropertyTypeDao(String id) {
					logger.info("Method : getPropertyTypeDao starts");

			         JsonResponse<List<DropDownModel>> res = new JsonResponse<List<DropDownModel>>();
			         List<DropDownModel> getSublist = new ArrayList<DropDownModel> ();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("user_get_doctor_sublistlist").setParameter("id", id).getResultList();
						
						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
							getSublist.add(dropDownModel);
						}						
					} catch (Exception e) {
						e.printStackTrace();
					}
					res.setBody(getSublist);
					logger.info("Method : getPropertyTypeDao ends");
					
					return res;
				}
				
				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestLabManageTestModel>> viewPackageLists(Integer id) {

					logger.info("Method : viewPackageLists starts");
					List<RestLabManageTestModel> stateList = new ArrayList<RestLabManageTestModel>();
					JsonResponse<List<RestLabManageTestModel>> resp = new JsonResponse<List<RestLabManageTestModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_packagelist_view").setParameter("userid", id)
								.getResultList();
						for (Object[] m : x) {
							RestLabManageTestModel dropDownModel = new RestLabManageTestModel(null, null, null, m[0].toString(), null,
									null, m[1].toString(), m[2].toString(), null, null, null, null, null, m[3].toString());
							stateList.add(dropDownModel);
						}

						resp.setBody(stateList);

					} catch (Exception e) {
						e.printStackTrace();
					}
					logger.info("Method : viewPackageLists ends"+resp);
					return resp;
				}
				// AutoSearch
				@SuppressWarnings("unchecked")
				public JsonResponse<List<HealthCheckUpRestModel>> getDashboardSearchList(String id) {
					logger.info("Method : getDashboardSearchList starts");
					List<HealthCheckUpRestModel> orgNameList = new ArrayList<HealthCheckUpRestModel>();
					JsonResponse<List<HealthCheckUpRestModel>> resp = new JsonResponse<List<HealthCheckUpRestModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("lab_uhidno_autosearch")
								.setParameter("searchValue", id).getResultList();
						for (Object[] m : x) {

							HealthCheckUpRestModel dropDownModel = new HealthCheckUpRestModel(null, null, m[0].toString(), m[1],
									m[2], m[3], null, null, null, null, null);
							orgNameList.add(dropDownModel);
						}
						resp.setBody(orgNameList);
					} catch (Exception e) {
						e.printStackTrace();
						logger.error("getDashboardSearchList: " + e.getMessage());
					}
					logger.info("Method : getDashboardSearchList ends");
					return resp;
				}

				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestMedicationCemistModel>> labLists(String place) {
					logger.info("Method : labLists starts"+place);
					List<RestMedicationCemistModel> req = new ArrayList<RestMedicationCemistModel>();
					JsonResponse<List<RestMedicationCemistModel>> resp = new JsonResponse<List<RestMedicationCemistModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_get_Lab_list").setParameter("p_place", place)
								.getResultList();
						for (Object[] m : x) {
							RestMedicationCemistModel list = new RestMedicationCemistModel(m[0], m[1], m[2], m[3]);
							req.add(list);
						}
						resp.setBody(req);
					} catch (Exception e) {
						e.printStackTrace();
						logger.error("labLists: " + e.getMessage());
					}
					logger.info("Method : labLists ends");
					return resp;
				}

				@SuppressWarnings("unchecked")
				public List<DropDownModel> ehealthUserName(String id) {
					logger.info("Method : ehealthUserName starts");
					List<DropDownModel> employmentList = new ArrayList<DropDownModel>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_health_username")
								.setParameter("dashboardID", id).getResultList();
						for (Object[] m : x) {
							DropDownModel dropDownModel = new DropDownModel(m[0], m[1], null);
							employmentList.add(dropDownModel);
						}
					} catch (Exception e) {
						e.printStackTrace();
						logger.error("ehealthUserName: " + e.getMessage());
					}
					logger.info("Method : ehealthUserName ends");
					return employmentList;
				}

				@SuppressWarnings("unchecked")
				public ResponseEntity<JsonResponse<List<RestLabManageTestModel>>> addhealthPrevent(
						List<RestLabManageTestModel> restQuotationNewModel) {
					logger.info("Method : addhealthPrevent starts");
					JsonResponse<List<RestLabManageTestModel>> resp = new JsonResponse<List<RestLabManageTestModel>>();
					List<RestLabManageTestModel> listData = new ArrayList<RestLabManageTestModel>();
					try {
						String value = LabTestGenerateParameter.getHealthPreventParam(restQuotationNewModel);
						if (StringUtil.isNull(restQuotationNewModel.get(0).getTestId())) {
							em.createNamedStoredProcedureQuery("health_prevent_add").setParameter("value", value).execute();
						} else {
						}
					} catch (Exception e) {
						e.printStackTrace();
						try {
							String[] err = serverDao.errorProcedureCall(e);
							resp.setCode(err[0]);
							resp.setMessage(err[1]);
						} catch (Exception e1) {
							e1.printStackTrace();
							logger.error("getlab: " + e.getMessage());
						}
					}
					resp.setBody(listData);
					ResponseEntity<JsonResponse<List<RestLabManageTestModel>>> response = new ResponseEntity<JsonResponse<List<RestLabManageTestModel>>>(
							resp, HttpStatus.CREATED);
					logger.info("Method : addhealthPrevent ends");
					return response;
				}

				@SuppressWarnings("unchecked")
				public List<RestMedicationCemistModel> getlab(String id) {
					logger.info("Method : getlab starts");
					List<RestMedicationCemistModel> employmentList = new ArrayList<RestMedicationCemistModel>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("patient_get_lab").setParameter("p_place", id)
								.getResultList();
						for (Object[] m : x) {

							RestMedicationCemistModel dropDownModel = new RestMedicationCemistModel(m[0], m[1], null, null);
							employmentList.add(dropDownModel);
						}
					} catch (Exception e) {
						e.printStackTrace();
						logger.error("getlab: " + e.getMessage());
					}
					logger.info("Method : getlab ends");
					return employmentList;
				}

				@SuppressWarnings("unchecked")
				public JsonResponse<List<RestLabManageTestModel>> healthPreventFamily(String id) {
					logger.info("Method : healthPreventFamily starts");
					List<RestLabManageTestModel> req = new ArrayList<RestLabManageTestModel>();
					JsonResponse<List<RestLabManageTestModel>> resp = new JsonResponse<List<RestLabManageTestModel>>();
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("dashboard_health_username")
								.setParameter("dashboardID", id).getResultList();
						for (Object[] m : x) {
							RestLabManageTestModel reqEdit = new RestLabManageTestModel(null, null, null, null, null, null, null,
									null, m[0], m[1], null, null, null, null);
							req.add(reqEdit);
						}
						resp.setBody(req);

					} catch (Exception e) {
						e.printStackTrace();
						logger.error("healthPreventFamily: " + e.getMessage());
					}
					logger.info("Method : healthPreventFamily ends");
					return resp;
				}

				
}
