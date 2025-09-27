package nirmalya.aatithya.restmodule.spiro.dao;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Base64;
import java.util.List;

import javax.persistence.EntityManager;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;

import java.net.URLEncoder;
import nirmalya.aatithya.restmodule.common.CommonUsed;


import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.spiro.model.SpiroGraphDataModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroMeasurementModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestDetailsModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTrialResultModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroVarianceModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.DocumentUpload;
import nirmalya.aatithya.restmodule.util.GenerateRandomValue;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;

@Repository
public class SpiroDao {

	Logger logger = LoggerFactory.getLogger(SpiroDao.class);

	@Autowired
	EntityManager em;
	@Autowired
	ServerDao serverDao;
	
	@Autowired
	DocumentUpload documentUpload;
	
	@Autowired
	EnvironmentVaribles env;
	
	/*
	 * @SuppressWarnings("unchecked") public ResponseEntity<JsonResponse<Object>>
	 * postTestReportSpiro(SpiroTestModel spiroDetails) {
	 * logger.info("Method : postTestReportSpiro DAO starts");
	 * 
	 * JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
	 * 
	 * String fullname = null; String mobile = null;
	 * 
	 * if (StringUtil.isNull(spiroDetails.getUserId())) {
	 * Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
	 * ApiResponseMessage.PATIENT_ID_REQUIRED); ResponseEntity<JsonResponse<Object>>
	 * response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
	 * HttpStatus.OK);
	 * 
	 * System.out.println("@@@@@ok"+response); return response; }
	 * 
	 * if(spiroDetails.getSpiroData().size() > 0) { for(SpiroTestDetailsModel m :
	 * spiroDetails.getSpiroData()) { String spiroId = null; if
	 * (!StringUtil.isNull(spiroDetails.getUserId())) { String random =
	 * GenerateRandomValue.generateRandom(12); spiroId =
	 * spiroDetails.getUserId().substring(0, 4).concat(random); }
	 * 
	 * String graphDetails = ""; String measurement = "";
	 * if(m.getTrialResult().size() > 0) { for(SpiroTrialResultModel a :
	 * m.getTrialResult()) { for(SpiroGraphDataModel p : a.getGraphDataList()) {
	 * graphDetails = graphDetails +"(\""+ spiroId + "\",\"" +
	 * spiroDetails.getUserId() + "\"," + p.getFlow() + "," + p.getVolume() + "," +
	 * p.getSecond() + "," + p.getDirection() + "," + a.getIsBest() + "," +
	 * a.getIsPost() + ",cntry,st,rev,cty),"; } for(SpiroMeasurementModel p :
	 * a.getMeasurement()) { measurement = measurement +"(\""+ spiroId + "\",\"" +
	 * spiroDetails.getUserId() + "\",\"" + p.getMeasurement() + "\"," +
	 * p.getMeasuredValue() + "," + p.getPredictedValue() + ",\"" + p.getUnit() +
	 * "\"," + p.getLln() + "," + p.getUln() + "," + p.getzScore() + "," +
	 * p.getPredictedPer() + "," + a.getIsBest() + "," + a.getIsPost() +
	 * ",cntry,st,rev,cty),"; } } if (graphDetails != "") { graphDetails =
	 * graphDetails.substring(0, graphDetails.length() - 1); } if (measurement !=
	 * "") { measurement = measurement.substring(0, measurement.length() - 1); } }
	 * 
	 * String varianceDetails = ""; if(m.getVariance().size() > 0) {
	 * for(SpiroVarianceModel a : m.getVariance()) { varianceDetails =
	 * varianceDetails +"(\""+ spiroId + "\",\"" + spiroDetails.getUserId() +
	 * "\",\"" + a.getMeasurement() + "\"," + a.getMeasurementValue() + "," +
	 * a.getPercentage() + ",cntry,st,rev,cty),"; } if (varianceDetails != "") {
	 * varianceDetails = varianceDetails.substring(0, varianceDetails.length() - 1);
	 * } }
	 * 
	 * try { List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("save_spiro_test_report_data")
	 * .setParameter("sp_id", spiroId) .setParameter("reg_no",
	 * spiroDetails.getUserId()) .setParameter("height", spiroDetails.getHeight())
	 * .setParameter("type", m.getType()) .setParameter("testtype", m.getTestType())
	 * .setParameter("createdat", m.getCreatedAt()) .setParameter("createddt",
	 * m.getCreatedDt()) .setParameter("testtime", m.getTestTime())
	 * .setParameter("active", m.getActive()) .setParameter("graphdetails",
	 * graphDetails) .setParameter("measurement", measurement)
	 * .setParameter("variancedetails", varianceDetails) .setParameter("jsondata",
	 * spiroDetails.toString()) .getResultList(); jsonResponse.setBody(x.get(0)[0]);
	 * fullname = x.get(0)[1].toString(); mobile = x.get(0)[0].toString();
	 * Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
	 * ApiResponseMessage.SAVED_SUCCESSFULLY); } catch (Exception e) {
	 * e.printStackTrace(); Util.setJsonResponse(jsonResponse, null,
	 * ResponseStatus.failed, ApiResponseMessage.UNKNOWN_EXCEPTION); } } } else {
	 * Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
	 * ApiResponseMessage.SPIRO_DETAILS_IS_EMPTY); }
	 * 
	 * ResponseEntity<JsonResponse<Object>> response = new
	 * ResponseEntity<JsonResponse<Object>>(jsonResponse, HttpStatus.OK);
	 * 
	 * logger.info("Method : postTestReportSpiro DAO ends"); return response; }
	 */
	
	
	/*
	 * @SuppressWarnings({ "unchecked", "unused" }) public
	 * ResponseEntity<JsonResponse<Object>> postTestReportSpiro(SpiroTestModel data)
	 * throws IOException { logger.info("Method : postTestReportSpiro Dao starts");
	 * 
	 * JsonResponse<Object> jsonResponse = new JsonResponse<Object>(); Boolean
	 * validation = true; if (data.getUserid() == null || data.getUserid() == "") {
	 * validation = false; jsonResponse.setMessage("User id Required"); }
	 * 
	 * 
	 * if (data.getDocType() != null) {
	 * 
	 * if (data.getDocType().contentEquals("pdf")) {
	 * 
	 * if (data.getDocType() != null) try { byte[] bytes =
	 * Base64.getDecoder().decode(data.getFileName()); String pdfName =
	 * documentUpload.saveAllPdf(bytes); data.setFileName(pdfName); } catch
	 * (Exception e) { e.printStackTrace(); }
	 * 
	 * } }try {
	 * 
	 * if (data.getUserId() != null || data.getUserId() != "") {
	 * 
	 * List<Object[]> x =
	 * em.createNamedStoredProcedureQuery("save_spiro_test_report_datas")
	 * .setParameter("p_uid", data.getUserId()).setParameter("p_docName",
	 * data.getDocName()) .setParameter("p_docType",
	 * data.getDocType()).setParameter("p_fileType", data.getFileName())
	 * .getResultList();
	 * 
	 * jsonResponse.setBody(x.get(0));
	 * 
	 * System.out.println(data);
	 * 
	 * } jsonResponse.setCode("success");
	 * jsonResponse.setMessage("User Updated Successfully"); }
	 * 
	 * catch (Exception e) { jsonResponse.setCode("failed");
	 * jsonResponse.setMessage(e.getMessage()); e.printStackTrace(); }
	 * 
	 * ResponseEntity<JsonResponse<Object>> response = new
	 * ResponseEntity<JsonResponse<Object>>(jsonResponse, HttpStatus.OK);
	 * 
	 * logger.info("Method : postTestReportSpiro Dao ends"); return response; }
	 */

	
	@SuppressWarnings({ "unchecked", "unused" })
	public ResponseEntity<JsonResponse<Object>> postTestReportSpiro(SpiroTestModel data) throws IOException {
		logger.info("Method : postTestReportSpiro Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		String jsondata = data.toString();
		String fullname = null;
		String mobile = null;

		Boolean validation = true;
		if (data.getUserid() == null || data.getUserid() == "") {
			validation = false;
			jsonResponse.setMessage("User id Required");
		}

		if (data.getDocType() != null) {

			if (data.getDocType().contentEquals("pdf")) {

				if (data.getDocType() != null)
					try {
						byte[] bytes = Base64.getDecoder().decode(data.getFileName());
						String pdfName = documentUpload.saveAllPdf(bytes);
						data.setFileName(pdfName);
					} catch (Exception e) {
						e.printStackTrace();
					}

			}
		}
		try {

			if (data.getUserId() != null || data.getUserId() != "") {

				List<Object[]> x = em.createNamedStoredProcedureQuery("save_spiro_test_report_datas")
						.setParameter("p_uid", data.getUserId()).setParameter("p_docName", data.getDocName())
						.setParameter("p_docType", data.getDocType()).setParameter("p_fileType", data.getFileName())
						.setParameter("createddt", data.getCreatedDt())
						.setParameter("createdtm", data.getCreatedTm())
						.setParameter("vendorid", data.getVendorId())
						.getResultList();

				
				jsonResponse.setBody(x.get(0));
				System.out.println("===>>>" + jsonResponse);

				mobile = x.get(0)[0].toString();
				fullname = x.get(0)[1].toString();

				Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
						ApiResponseMessage.SAVED_SUCCESSFULLY);

				System.out.println(data);

			}

			jsonResponse.setCode("success");
			jsonResponse.setMessage("User Updated Successfully");
		}

		catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
			e.printStackTrace();
		}

		if (jsonResponse.getCode().equals("success")) {
			byte[] pId = Base64.getEncoder().encode(data.getUserId().getBytes());

			String userid = new String(pId);

			String date = DateFormatter.returnStringDateNew(data.getCreatedDt());

			/*
			 * String Url = env.getWebURL() +
			 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
			 */

			String Url = env.getWebURL() + "document/spiro/" + data.getFileName();
			System.out.println(Url);
			
			JsonResponse<Object> json = new JsonResponse<Object>();
			json = viewUrl(Url);
			String link = (String) json.getBody();
			logger.info("url----------------" + json);
			logger.info("url" + link);
			String msg = "Dear User,\r\n"
					+ "\r\n"
					+ "Your Report has been generated successfully! Download from link "+ link +"\r\n"
					+ "\r\n"
					+ "Regards,\r\n"
					+ "eHealthSystem Team";
			String encodemsg = null;
			try {
				encodemsg = URLEncoder.encode(msg, "UTF-8");
			} catch (UnsupportedEncodingException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}

			Integer smsstatus = 0;
			try {
				smsstatus = CommonUsed.sendSMSReturnResponse(mobile, encodemsg);

			} catch (ClientProtocolException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}

		else {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.SPIRO_DETAILS_IS_EMPTY);
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postTestReportSpiro Dao ends");
		return response;
	}
	
	@SuppressWarnings("deprecation")
	public JsonResponse<Object> viewUrl(String url) {
		logger.info("Method : getcontentList Dao starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		try {

			HttpResponse<String> response = Unirest.post("https://cleanuri.com/api/v1/shorten")
					.header("Content-Type", "application/x-www-form-urlencoded")
					.field("url",
							url)
					.asString();
			System.out.println("response ===> " + response.getBody());
			String surl = null;
			if (response.getBody() != null) {
				JSONObject json = new JSONObject(response.getBody().toString());
				if (!json.isEmpty()) {
					surl = json.getString("result_url");
				}
			}
			
			  jsonResponse.setBody(surl); jsonResponse.setCode("success");
			  jsonResponse.setMessage("Data Fetched Successfully");
			 
		} catch (Exception e) {
			
			 e.printStackTrace(); jsonResponse.setCode("failed");
			 jsonResponse.setMessage(e.getMessage());
			 
		}
		
		logger.info("Method : getcontentList Dao ends");
		return jsonResponse;
	}
}
