package nirmalya.aatithya.restmodule.patient.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.patient.model.RestInsuranceDocumentModel;
import nirmalya.aatithya.restmodule.patient.model.RestLiveStreamingModel;
import nirmalya.aatithya.restmodule.util.StringUtil;
@Repository
public class LiveStreamingDao {

	Logger logger = LoggerFactory.getLogger(LiveStreamingDao.class);

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;
	/************************** add live streaming**********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<Object> saveLiveStreamingDataDao(RestLiveStreamingModel employee) {
		logger.info("Method : saveLiveStreamingData Dao starts"+employee);
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			if (StringUtil.isNull(employee.getLiveStreamId())) {
				
				 List<Object[]> x = em.createNamedStoredProcedureQuery("live_streaming_add")
				  .setParameter("p_livestreamId", employee.getLiveStreamId())
				  .setParameter("p_lsName", employee.getLiveStreamName())
				  .setParameter("p_lstype", employee.getLiveStreamType())
				  .setParameter("p_liveStreamUrl", employee.getLiveStreamUrl())
				  .setParameter("p_lsStartDate", DateFormatter.getStringDate(employee.getStreamStartDate()))
				  .setParameter("p_lsEndDate", DateFormatter.getStringDate(employee.getStreamEndDate()))
				  .setParameter("p_lsStatus", employee.getLiveStreamStatus())
				  .setParameter("p_fromTime", employee.getFromTime())
				  .setParameter("p_toTime", employee.getToTime())
				  .setParameter("p_contentType", employee.getContentType())
				  .setParameter("p_createdBy", employee.getCreatedBy())
				  .setParameter("p_active", employee.getLiveStreamactive()).getResultList();
				
			}
			else {
				List<Object[]> x = em.createNamedStoredProcedureQuery("live_streaming_modify")
						  .setParameter("p_livestreamId", employee.getLiveStreamId())
						  .setParameter("p_lsName", employee.getLiveStreamName())
						  .setParameter("p_lstype", employee.getLiveStreamType())
						  .setParameter("p_liveStreamUrl", employee.getLiveStreamUrl())
						  .setParameter("p_lsStartDate", employee.getStreamStartDate())
						  .setParameter("p_lsEndDate", employee.getStreamEndDate())
						  .setParameter("p_lsStatus", employee.getLiveStreamStatus())
						  .setParameter("p_fromTime", employee.getFromTime())
						  .setParameter("p_toTime", employee.getToTime())
						  .setParameter("p_contentType", employee.getContentType())
						  .setParameter("p_createdBy", employee.getCreatedBy())
						  .setParameter("p_active", employee.getLiveStreamactive()).getResultList();
			}

			resp.setCode("success");
			resp.setMessage("Data Saved Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		logger.info("Method : saveLiveStreamingData Dao ends"+resp);
		return resp;
	}

	/************************** view live streaming**********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLiveStreamingModel>> getLiveStreamingData(String id) {
		logger.info("Method : getAllPatientInsuranceView Dao starts");

		List<RestLiveStreamingModel> getAllemployee = new ArrayList<RestLiveStreamingModel>();
		JsonResponse<List<RestLiveStreamingModel>> resp = new JsonResponse<List<RestLiveStreamingModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("live_streaming_view").setParameter("userid", id).getResultList();
			for (Object[] m : x) {
				Object startdate = null;
				Object enddate = null;
				if (m[7] != null) {
					startdate = m[7].toString();
				}
				if (m[8] != null) {
					enddate = m[8].toString();
				}
				
			RestLiveStreamingModel viewdemo = new RestLiveStreamingModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
					startdate ,enddate , m[9], m[10],m[11]);
			System.out.println("datttttaaaaaaaaaaaaaaaaaaa in daoooo------------"+viewdemo);
			 								
		getAllemployee.add(viewdemo);
				
				
			}
			resp.setCode("success");
			resp.setMessage("Data Feltched Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		resp.setBody(getAllemployee);
		System.out.println("DAOOOOOOOOOOOOOOOOOOOO"+resp);
		logger.info("Method : getAllPatientInsuranceView Dao ends");
		return resp;
	}
	/************************** edit live streaming**********************/
	@SuppressWarnings("unchecked")
	public JsonResponse<List<RestLiveStreamingModel>> editLiveStreamingData(String userId,String id) {
		logger.info("Method : editLiveStreamingData Dao starts");

		List<RestLiveStreamingModel> getAllemployee = new ArrayList<RestLiveStreamingModel>();
		JsonResponse<List<RestLiveStreamingModel>> resp = new JsonResponse<List<RestLiveStreamingModel>>();
		try {						
			List<Object[]> x = em.createNamedStoredProcedureQuery("live_streaming_edit")
					.setParameter("userid", userId).setParameter("id", id).getResultList();
			for (Object[] m : x) {
				Object startdate = null;
				Object enddate = null;
				if (m[7] != null) {
					startdate = m[7].toString();
				}
				if (m[8] != null) {
					enddate = m[8].toString();
				}
				
			RestLiveStreamingModel viewdemo = new RestLiveStreamingModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6],
					startdate ,enddate , m[9], m[10],m[11]);
			System.out.println("datttttaaaaaaaaaaaaaaaaaaa in editLiveStreamingData------------"+viewdemo);
			 								
			getAllemployee.add(viewdemo);
			}
			resp.setCode("success");
			resp.setMessage("Data Feltched Successfully");

		} catch (Exception e) {
			e.printStackTrace();
			resp.setCode("failed");
			resp.setMessage("Something went wrong");
		}
		resp.setBody(getAllemployee);
		System.out.println("editLiveStreamingData----------------"+resp);
		logger.info("Method : editLiveStreamingData Dao ends");
		return resp;
	}
	/************************** type dropdown live streaming**********************/
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<DropDownModel>>> getcontentList() {
		logger.info("Method : getcontentList Dao starts");

		List<DropDownModel> countryList = new ArrayList<DropDownModel>();
		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("live_streaming_type_dropdown").getResultList();
			for (Object[] m : x) {
				DropDownModel dropDownModel = new DropDownModel(m[0].toString(), m[1]);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);
			jsonResponse.setCode("success");
			jsonResponse.setMessage("Data Fetched Successfully");
		} catch (Exception e) {
			e.printStackTrace();
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<DropDownModel>>> response = new ResponseEntity<JsonResponse<List<DropDownModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : getcontentList Dao ends");

		return response;
	}

}
