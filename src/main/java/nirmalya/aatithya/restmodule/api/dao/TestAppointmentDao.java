package nirmalya.aatithya.restmodule.api.dao;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.Response;

import javax.persistence.EntityManager;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;

import nirmalya.aatithya.restmodule.api.model.APIAiplMasterNadiModel;
import nirmalya.aatithya.restmodule.api.model.AppointmentModel;
import nirmalya.aatithya.restmodule.api.model.HealthDaysApiModel;
import nirmalya.aatithya.restmodule.api.model.MedTelModel;
import nirmalya.aatithya.restmodule.api.model.SearchModel;
import nirmalya.aatithya.restmodule.api.model.StethescopeSubModel;
import nirmalya.aatithya.restmodule.api.model.SthescopeTestModel;
import nirmalya.aatithya.restmodule.api.model.TestGroupModel;
import nirmalya.aatithya.restmodule.api.model.TestModel;
import nirmalya.aatithya.restmodule.api.model.TestReportAPIModel;
import nirmalya.aatithya.restmodule.api.model.WritzoTestModel;
import nirmalya.aatithya.restmodule.common.CommonUsed;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.ServerDao;
import nirmalya.aatithya.restmodule.common.utils.DateFormatter;
import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.enums.ResponseStatus;
import nirmalya.aatithya.restmodule.lab.model.RestStressQuantificationModel;
import nirmalya.aatithya.restmodule.patient.model.RestHealthTipsModel;
import nirmalya.aatithya.restmodule.spiro.model.SpiroTestModel;
import nirmalya.aatithya.restmodule.util.ApiResponseMessage;
import nirmalya.aatithya.restmodule.util.CurrentDateTime;
import nirmalya.aatithya.restmodule.util.DocumentUpload;
import nirmalya.aatithya.restmodule.util.FileWrite;
import nirmalya.aatithya.restmodule.util.StringUtil;
import nirmalya.aatithya.restmodule.util.Util;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;

@Repository
public class TestAppointmentDao {

	@Autowired
	EntityManager em;

	@Autowired
	ServerDao serverDao;

	@Autowired
	PasswordEncoder passEncoder;

	@Autowired
	EnvironmentVaribles env;
	

	@Autowired
	DocumentUpload documentUpload;

	Logger logger = LoggerFactory.getLogger(TestAppointmentDao.class);

	private static final DecimalFormat df = new DecimalFormat("0.00");

	public static ByteBuffer getAsByteArray(URL url) throws IOException {
		ByteArrayOutputStream tmpOut = new ByteArrayOutputStream();

		URLConnection connection = url.openConnection();
		int contentLength = connection.getContentLength();
		InputStream in = url.openStream();
		byte[] buf = new byte[512];
		int len;
		while (true) {
			len = in.read(buf);
			if (len == -1) {
				break;
			}
			tmpOut.write(buf, 0, len);
		}
		tmpOut.close();
		ByteBuffer bb = ByteBuffer.wrap(tmpOut.toByteArray(), 0, tmpOut.size());
		// Lines below used to test if file is corrupt
		// FileOutputStream fos = new FileOutputStream("C:\\abc.pdf");
		// fos.write(tmpOut.toByteArray());
		return bb;
	}

	public ResponseEntity<JsonResponse<Object>> screeningReportByMedTel(MedTelModel data) {
		logger.info("Method : screeningReportByMedTel DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		if (data != null) {

			String jsondata = data.toString();
			System.out.println(jsondata);

			if (data.getScreening_details().size() > 0) {
				JSONArray jsArray = new JSONArray(data.getScreening_details());
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					JSONObject m = null;
					try {
						m = jsonObj.getJSONObject("pocResult");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String k = (String) jsonObj.keys().next();

					Iterator<?> keys = m.keys();

					while (keys.hasNext()) {
						String key = (String) keys.next();

						// System.out.println("Info, Key: " + k + ", value: " + jsonObj.getString(k) + "
						// * " + key + "---" + m.get(key) + " ///// ");

						try {
							if (jsonObj.getString(k) != null && jsonObj.getString(k) != "" && m.get(key) != null
									&& m.get(key) != "") {
								try {

									if (jsonObj.getString(k).equals("ECG")) {
										System.out.println(key + "-----" + m.get(key).toString());
										String url = m.get(key).toString();
										if (key.equals("url") && url != null && url != "") {
											String sdate = data.getScreening_date();
											String data1 = null;
											String[] arr1 = sdate.split("-");
											data1 = arr1[0] + arr1[1] + arr1[2];
											String filedata = data.getPatient_uniqueid() + "_" + data1 + ".pdf";
											System.out.println(env.getEcgUrl() + filedata);
											Path path = Paths.get(env.getEcgUrl() + filedata);
											URL url1 = new URL(url);
											ByteBuffer bb = getAsByteArray(url1);
											byte[] arr = bb.array();
											try {
												Files.write(path, arr);
											} catch (Exception e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										}
									}

									@SuppressWarnings("unchecked")
									List<Object[]> x = em.createNamedStoredProcedureQuery("saveMedTelApiData")
											.setParameter("regNo", data.getPatient_uniqueid())
											.setParameter("medTelId", data.getMedteluniqueid())
											.setParameter("thpId", data.getThp_id())
											.setParameter("thpName", data.getThp_name())
											.setParameter("pName", data.getName())
											.setParameter("pMobile", data.getMobile())
											.setParameter("pGender", data.getGender())
											.setParameter("pAge", data.getAge())
											.setParameter("screeningDate", data.getScreening_date())
											.setParameter("reportUrl", data.getReport_url())
											.setParameter("testGroup", jsonObj.getString(k))
											.setParameter("testName", key).setParameter("testResult", m.get(key))
											.setParameter("jsondata", jsondata).getResultList();
									jsonResponse.setBody(x.get(0));
									jsonResponse.setCode("success");
									jsonResponse.setMessage("Data Saved Successfully");

								} catch (Exception e) {
									e.printStackTrace();
									jsonResponse.setCode("failed");
									jsonResponse.setMessage("Something went wrong.");
								}
							}
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

					}

				}

				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(data.getPatient_uniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(data.getScreening_date());

					/*
					 * String Url = env.getWebURL() +
					 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
				//	json = viewUrl(Url);
				//	String link = (String) json.getBody();
				//	logger.info("url----------------" + json);
				//	logger.info("url" + link);
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						smsstatus = CommonUsed.sendSMSReturnResponse(data.getMobile(), encodemsg);

					} catch (ClientProtocolException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : screeningReportByMedTel DAO ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> manualScreeningReportByMedTel(MedTelModel data) {
		logger.info("Method : manualScreeningReportByMedTel DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		if (data != null) {
			
			String jsondata = data.toString();
			System.out.println(jsondata);
			
			if (data.getScreening_details().size() > 0) {
				JSONArray jsArray = new JSONArray(data.getScreening_details());
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}
					JSONObject m = null;
					try {
						m = jsonObj.getJSONObject("pocResult");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String k = (String) jsonObj.keys().next();

					Iterator<?> keys = m.keys();

					while (keys.hasNext()) {
						String key = (String) keys.next();

						// System.out.println("Info, Key: " + k + ", value: " + jsonObj.getString(k) + "
						// * " + key + "---" + m.get(key) + " ///// ");

						try {
							if (jsonObj.getString(k) != null && jsonObj.getString(k) != "" && m.get(key) != null
									&& m.get(key) != "") {
								try {

									@SuppressWarnings("unchecked")
									/*
									 * List<Object[]> x = em.createNamedStoredProcedureQuery("saveMedTelApiData")
									 * .setParameter("regNo", data.getPatient_uniqueid()) .setParameter("medTelId",
									 * data.getMedteluniqueid()) .setParameter("thpId", data.getThp_id())
									 * .setParameter("thpName", data.getThp_name()) .setParameter("pName",
									 * data.getName()) .setParameter("pMobile", data.getMobile())
									 * .setParameter("pGender", data.getGender()) .setParameter("pAge",
									 * data.getAge()) .setParameter("screeningDate", data.getScreening_date())
									 * .setParameter("reportUrl", data.getReport_url()) .setParameter("testGroup",
									 * jsonObj.getString(k)) .setParameter("testName",
									 * key).setParameter("testResult", m.get(key)) .getResultList();
									 * jsonResponse.setBody(x.get(0)); jsonResponse.setCode("success");
									 * jsonResponse.setMessage("Data Saved Successfully");
									 */
									
									List<Object[]> x = em.createNamedStoredProcedureQuery("saveMedTelApiData")
											.setParameter("regNo", data.getPatient_uniqueid())
											.setParameter("medTelId", data.getMedteluniqueid())
											.setParameter("thpId", data.getThp_id())
											.setParameter("thpName", data.getThp_name())
											.setParameter("pName", data.getName())
											.setParameter("pMobile", data.getMobile())
											.setParameter("pGender", data.getGender())
											.setParameter("pAge", data.getAge())
											.setParameter("screeningDate", data.getScreening_date())
											.setParameter("reportUrl", data.getReport_url())
											.setParameter("testGroup", jsonObj.getString(k))
											.setParameter("testName", key).setParameter("testResult", m.get(key))
											.setParameter("jsondata", jsondata).getResultList();
									jsonResponse.setBody(x.get(0));
									jsonResponse.setCode("success");
									jsonResponse.setMessage("Data Saved Successfully");
									
									
								} catch (Exception e) {
									e.printStackTrace();
									jsonResponse.setCode("failed");
									jsonResponse.setMessage("Something went wrong.");
								}
							}
						} catch (JSONException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

					}
				}
				
				
				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(data.getPatient_uniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(data.getScreening_date());

					/*
					 * String Url = env.getWebURL() +
					 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					
					logger.info("messgar"+msg);			
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						smsstatus = CommonUsed.sendSMSReturnResponse(data.getMobile(), encodemsg);

					} catch (ClientProtocolException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : manualScreeningReportByMedTel DAO ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> systemScreeningReport(MedTelModel data) {
		logger.info("Method : systemScreeningReport DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		if (data != null) {

			String jsondata = data.toString();

			String dbilresult = null;
			String tbilresult = null;
			String tpresult = null;
			String abresult = null;
			String chresult = null;
			String tgresult = null;

			String fullname = null;
			String mobile = null;

			if (data.getScreening_details().size() > 0) {
				JSONArray jsArray = new JSONArray(data.getScreening_details());
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					String testId = null;
					try {
						testId = jsonObj.getString("Test ID");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
//					String testName = jsonObj.getString("TestName");
					String testResult = null;
					try {
						testResult = jsonObj.getString("result");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String unit = null;
					try {
						unit = jsonObj.getString("Unit");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String sampleNo = null;
					try {
						sampleNo = jsonObj.getString("sample number");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String refRange = null;
					try {
						refRange = jsonObj.getString("Reference range");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					if (testId.equals("3")) {
						tbilresult = testResult;
					}
					if (testId.equals("4")) {
						dbilresult = testResult;
					}
					if (testId.equals("5")) {
						tpresult = testResult;
					}
					if (testId.equals("6")) {
						abresult = testResult;
					}
					if (testId.equals("13")) {
						chresult = testResult;
					}
					if (testId.equals("16")) {
						tgresult = testResult;
					}

					try {

						@SuppressWarnings("unchecked")
						List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIData")
								.setParameter("regNo", data.getUniqueid()).setParameter("pName", data.getName())
								.setParameter("pMobile", data.getMobile())
								.setParameter("screeningDate", data.getScreening_date())
								.setParameter("testResult", testResult).setParameter("testUnit", unit)
								.setParameter("testId", testId).setParameter("refRange", refRange)
								.setParameter("sampleNo", sampleNo).setParameter("jsondata", jsondata).getResultList();
						jsonResponse.setBody(x.get(0)[0]);
						fullname = x.get(0)[1].toString();
						mobile = x.get(0)[0].toString();
						jsonResponse.setCode("success");
						jsonResponse.setMessage("Data Saved Successfully");
					} catch (Exception e) {
						e.printStackTrace();
						jsonResponse.setCode("failed");
						jsonResponse.setMessage("Something went wrong.");
					}

				}
				Boolean booleanval = true;
				if (booleanval) {

					try {

						for (int j = 0; j < 7; j++) {

							String idbil = null;
							String test_id = null;
							if (j == 0) {
								if (tbilresult != null && tbilresult != "" && dbilresult != null && dbilresult != "") {
									Double res = Double.valueOf(tbilresult) - Double.valueOf(dbilresult);
									idbil = df.format(res);
									test_id = "40";
								} else {
									idbil = null;
									test_id = "40";
								}

							}
							if (j == 1) {
								if (tpresult != null && tpresult != "" && abresult != null && abresult != "") {
									Double res = Double.valueOf(tpresult) - Double.valueOf(abresult);
									idbil = df.format(res);
									test_id = "38";
								} else {
									idbil = null;
									test_id = "38";
								}
							}
							if (j == 2) {
								if (tpresult != null && tpresult != "" && abresult != null && abresult != "") {
									Double res = Double.valueOf(abresult)
											/ (Double.valueOf(tpresult) - Double.valueOf(abresult));
									idbil = df.format(res);
									test_id = "39";
								} else {
									idbil = null;
									test_id = "39";
								}
							}
							if (j == 3) {
								if (chresult != null && chresult != "") {
									Double res = Double.valueOf(chresult) / 4;
									idbil = df.format(res);
									test_id = "14";
								} else {
									idbil = null;
									test_id = "14";
								}
							}
							if (j == 4) {
								if (chresult != null && chresult != "") {
									Double res = Double.valueOf(chresult) / (Double.valueOf(chresult) / 4);
									idbil = df.format(res);
									test_id = "105";
								} else {
									idbil = null;
									test_id = "105";
								}
							}
							if (j == 5) {
								if (tgresult != null && tgresult != "") {
									Double res = Double.valueOf(tgresult) / 5;
									idbil = df.format(res);
									test_id = "106";
								} else {
									idbil = null;
									test_id = "106";
								}
							}
							if (j == 6) {
								if (chresult != null && chresult != "" && tgresult != null && tgresult != "") {
									Double res = Double.valueOf(chresult) - (Double.valueOf(chresult) / 4)
											- (Double.valueOf(tgresult) / 5);
									idbil = df.format(res);
									test_id = "15";
								} else {
									idbil = null;
									test_id = "15";
								}
							}

							@SuppressWarnings("unchecked")
							List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIData")
									.setParameter("regNo", data.getUniqueid()).setParameter("pName", data.getName())
									.setParameter("pMobile", data.getMobile())
									.setParameter("screeningDate", data.getScreening_date())
									.setParameter("testResult", idbil).setParameter("testUnit", null)
									.setParameter("testId", test_id).setParameter("refRange", null)
									.setParameter("sampleNo", null).setParameter("jsondata", jsondata).getResultList();
							jsonResponse.setBody(x.get(0)[0]);
							jsonResponse.setCode("success");
							jsonResponse.setMessage("Data Saved Successfully");
						}

					} catch (Exception e) {
						e.printStackTrace();
						jsonResponse.setCode("failed");
						jsonResponse.setMessage("Something went wrong.");
					}
				}

				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(data.getUniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(data.getScreening_date());

					/*
					 * String Url = env.getWebURL() +
					 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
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
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : systemScreeningReport DAO ends");
		return response;
	}
//	public ResponseEntity<JsonResponse<Object>> systemScreeningReport(MedTelModel data) {
//		logger.info("Method : systemScreeningReport DAO starts");
//		
//		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
//		if (data != null) {
//			
//			String jsondata = data.toString();
//			
//			if (data.getScreening_details().size() > 0) {
//				JSONArray jsArray = new JSONArray(data.getScreening_details());
//				for (int i = 0; i < jsArray.length(); i++) {
//					JSONObject jsonObj = null;
//					try {
//						jsonObj = jsArray.getJSONObject(i);
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					
//					String testId = null;
//					try {
//						testId = jsonObj.getString("Test ID");
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
////					String testName = jsonObj.getString("TestName");
//					String testResult = null;
//					try {
//						testResult = jsonObj.getString("result");
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					String unit = null;
//					try {
//						unit = jsonObj.getString("Unit");
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					String sampleNo = null;
//					try {
//						sampleNo = jsonObj.getString("sample number");
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					String refRange = null;
//					try {
//						refRange = jsonObj.getString("Reference range");
//					} catch (JSONException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					
//					try {
//						
//						@SuppressWarnings("unchecked")
//						List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIData")
//						.setParameter("regNo", data.getUniqueid()).setParameter("pName", data.getName())
//						.setParameter("pMobile", data.getMobile())
//						.setParameter("screeningDate", data.getScreening_date())
//						.setParameter("testResult", testResult).setParameter("testUnit", unit)
//						.setParameter("testId", testId).setParameter("refRange", refRange)
//						.setParameter("sampleNo", sampleNo)
//						.setParameter("jsondata", jsondata)
//						.getResultList();
//						jsonResponse.setBody(x.get(0));
//						jsonResponse.setCode("success");
//						jsonResponse.setMessage("Data Saved Successfully");
//					} catch (Exception e) {
//						e.printStackTrace();
//						jsonResponse.setCode("failed");
//						jsonResponse.setMessage("Something went wrong.");
//					}
//					
//				}
//				
//				if(jsonResponse.getCode().equals("success")) {
//					byte[] pId = Base64.getEncoder().encode(data.getUniqueid().getBytes());
//					
//					String userid = new String(pId);
//					
//					String date = DateFormatter.returnStringDateNew(data.getScreening_date());
//					
//					String Url = "https://ehealthsystem.com/user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
//					
//					String msg = "Dear " + data.getName() + ",\n"
//							+ "\n"
//							+ "Your Report has been generated successfully! Download from link " + Url
//							+ "\n\n"
//							+ "Regards,\r\n"
//							+ "eHealthSystem Team";
//					String encodemsg = null;
//					try {
//						encodemsg = URLEncoder.encode(msg, "UTF-8");
//					} catch (UnsupportedEncodingException e2) {
//						// TODO Auto-generated catch block
//						e2.printStackTrace();
//					}
//					
//					Integer smsstatus = 0;
//					try {
//						smsstatus = CommonUsed.sendSMSReturnResponse(data.getMobile(), encodemsg);
//						
//					} catch (ClientProtocolException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					} catch (IOException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//				}
//			}
//		}
//		
//		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
//				HttpStatus.OK);
//		
//		logger.info("Method : systemScreeningReport DAO ends");
//		return response;
//	}

	public ResponseEntity<JsonResponse<Object>> systemScreeningReportUKD(MedTelModel data) {
		logger.info("Method : systemScreeningReportUKD DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		if (data != null) {

			String jsondata = data.toString();

			String dbilresult = null;
			String tbilresult = null;
			String tpresult = null;
			String abresult = null;
			String chresult = null;
			String tgresult = null;

			String fullname = null;
			String mobile = null;

			if (data.getScreening_details().size() > 0) {
				JSONArray jsArray = new JSONArray(data.getScreening_details());
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					String testId = null;
					try {
						testId = jsonObj.getString("Test ID");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
//					String testName = jsonObj.getString("TestName");
					String testResult = null;
					try {
						testResult = jsonObj.getString("result");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String unit = null;
					try {
						unit = jsonObj.getString("Unit");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String sampleNo = null;
					try {
						sampleNo = jsonObj.getString("sample number");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					String refRange = null;
					try {
						refRange = jsonObj.getString("Reference range");
					} catch (JSONException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					if (testId.equals("3")) {
						tbilresult = testResult;
					}
					if (testId.equals("4")) {
						dbilresult = testResult;
					}
					if (testId.equals("5")) {
						tpresult = testResult;
					}
					if (testId.equals("6")) {
						abresult = testResult;
					}
					if (testId.equals("13")) {
						chresult = testResult;
					}
					if (testId.equals("16")) {
						tgresult = testResult;
					}

					try {

						@SuppressWarnings("unchecked")
						List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIDataUKD")
								.setParameter("regNo", data.getUniqueid()).setParameter("pName", data.getName())
//						.setParameter("pMobile", data.getMobile())
								.setParameter("screeningDate", data.getScreening_date())
								.setParameter("testResult", testResult).setParameter("testUnit", unit)
								.setParameter("testId", testId).setParameter("refRange", refRange)
								.setParameter("sampleNo", sampleNo).setParameter("jsondata", jsondata).getResultList();
						jsonResponse.setBody(x.get(0)[0]);
						fullname = x.get(0)[1].toString();
						mobile = x.get(0)[0].toString();
						jsonResponse.setCode("success");
						jsonResponse.setMessage("Data Saved Successfully");
					} catch (Exception e) {
						e.printStackTrace();
						jsonResponse.setCode("failed");
						jsonResponse.setMessage("Something went wrong.");
					}

				}

				Boolean booleanval = true;
				if (booleanval) {

					try {

						for (int j = 0; j < 7; j++) {

							String idbil = null;
							String test_id = null;
							if (j == 0) {
								if (tbilresult != null && tbilresult != "" && dbilresult != null && dbilresult != "") {
									Double res = Double.valueOf(tbilresult) - Double.valueOf(dbilresult);
									idbil = df.format(res);
									test_id = "40";
								} else {
									idbil = null;
									test_id = "40";
								}

							}
							if (j == 1) {
								if (tpresult != null && tpresult != "" && abresult != null && abresult != "") {
									Double res = Double.valueOf(tpresult) - Double.valueOf(abresult);
									idbil = df.format(res);
									test_id = "38";
								} else {
									idbil = null;
									test_id = "38";
								}
							}
							if (j == 2) {
								if (tpresult != null && tpresult != "" && abresult != null && abresult != "") {
									Double res = Double.valueOf(abresult)
											/ (Double.valueOf(tpresult) - Double.valueOf(abresult));
									idbil = df.format(res);
									test_id = "39";
								} else {
									idbil = null;
									test_id = "39";
								}
							}
							if (j == 3) {
								if (chresult != null && chresult != "") {
									Double res = Double.valueOf(chresult) / 4;
									idbil = df.format(res);
									test_id = "14";
								} else {
									idbil = null;
									test_id = "14";
								}
							}
							if (j == 4) {
								if (chresult != null && chresult != "") {
									Double res = Double.valueOf(chresult) / (Double.valueOf(chresult) / 4);
									idbil = df.format(res);
									test_id = "105";
								} else {
									idbil = null;
									test_id = "105";
								}
							}
							if (j == 5) {
								if (tgresult != null && tgresult != "") {
									Double res = Double.valueOf(tgresult) / 5;
									idbil = df.format(res);
									test_id = "106";
								} else {
									idbil = null;
									test_id = "106";
								}
							}
							if (j == 6) {
								if (chresult != null && chresult != "" && tgresult != null && tgresult != "") {
									Double res = Double.valueOf(chresult) - (Double.valueOf(chresult) / 4)
											- (Double.valueOf(tgresult) / 5);
									idbil = df.format(res);
									test_id = "15";
								} else {
									idbil = null;
									test_id = "15";
								}
							}

							@SuppressWarnings("unchecked")
							List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIDataUKD")
									.setParameter("regNo", data.getUniqueid()).setParameter("pName", data.getName())
									.setParameter("screeningDate", data.getScreening_date())
									.setParameter("testResult", idbil).setParameter("testUnit", null)
									.setParameter("testId", test_id).setParameter("refRange", null)
									.setParameter("sampleNo", null).setParameter("jsondata", jsondata).getResultList();
							jsonResponse.setBody(x.get(0)[0]);
							jsonResponse.setCode("success");
							jsonResponse.setMessage("Data Saved Successfully");
						}

					} catch (Exception e) {
						e.printStackTrace();
						jsonResponse.setCode("failed");
						jsonResponse.setMessage("Something went wrong.");
					}
				}

				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(data.getUniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(data.getScreening_date());

					/*
					 * String Url = env.getWebURL() +
					 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						System.out.println(mobile);
						smsstatus = CommonUsed.sendSMSReturnResponse(mobile, encodemsg);

					} catch (ClientProtocolException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : systemScreeningReportUKD DAO ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> saveTestReport(TestReportAPIModel data) {
		logger.info("Method : saveTestReport DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		if (data != null) {
			if (data.getScreentestreportlist().size() > 0) {

				String sdate = null;
				String cdate = null;

				sdate = DateFormatter.getStringDateNew(data.getScreentestdate());
				cdate = DateFormatter.getStringDateNew(data.getCreateddate());

				for (int i = 0; i < data.getScreentestreportlist().size(); i++) {

					try {

						@SuppressWarnings("unchecked")
						List<Object[]> x = em.createNamedStoredProcedureQuery("save_screen_test_report_data")
								.setParameter("uniqueid", data.getUniqueid()).setParameter("name", data.getName())
								.setParameter("mobile", data.getMobile()).setParameter("aadhaar", data.getAadhaar())
								.setParameter("gender", data.getGender()).setParameter("age", data.getAge())
								.setParameter("address", data.getAddress()).setParameter("phc", data.getPhc())
								.setParameter("screentestdate", sdate).setParameter("createddate", cdate)
								.setParameter("testgroup", data.getScreentestreportlist().get(i).getTestgroup())
								.setParameter("testname", data.getScreentestreportlist().get(i).getTestname())
								.setParameter("testresult", data.getScreentestreportlist().get(i).getTestresult())
								.setParameter("unit", data.getScreentestreportlist().get(i).getUnit())
								.setParameter("fromrange", data.getScreentestreportlist().get(i).getFromrange())
								.setParameter("torange", data.getScreentestreportlist().get(i).getTorange())
								.setParameter("refrange", data.getScreentestreportlist().get(i).getRefrange())
								.setParameter("status", data.getScreentestreportlist().get(i).getStatus())
								.getResultList();
						jsonResponse.setBody(x.get(0));
						jsonResponse.setCode("success");
						jsonResponse.setMessage("Data Saved Successfully");
					} catch (Exception e) {
						e.printStackTrace();
						jsonResponse.setCode("failed");
						jsonResponse.setMessage("Something went wrong.");
					}

				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : systemScreeningReport DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<SearchModel>>> getDataByPatId(String regNo) {
		logger.info("Method : getDataByPatId Dao starts");

		System.out.println(regNo);

		List<SearchModel> countryList = new ArrayList<SearchModel>();
		JsonResponse<List<SearchModel>> jsonResponse = new JsonResponse<List<SearchModel>>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("searchByPatientId").setParameter("regNo", regNo)
					.getResultList();
			for (Object[] m : x) {

				String gender = null;

				/*
				 * if (m[4] != null) { if (m[4].toString().contentEquals("1")) { gender =
				 * "Male"; } else if (m[4].toString().contentEquals("2")) { gender = "Female"; }
				 * else { gender = "Others"; } }
				 */

				SearchModel dropDownModel = new SearchModel(m[0], m[1], m[2], m[3], m[4]);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<SearchModel>>> response = new ResponseEntity<JsonResponse<List<SearchModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : getDataByPatId Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> screenTestEntry(TestModel data) {
		logger.info("Method : screenTestEntry DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;
		if (data.getRegNo() == null || data.getRegNo() == "") {
			jsonResponse.setMessage("Registration Number Required");
			validity = false;
		} else if (data.getAppontdt() == null || data.getAppontdt() == "") {
			jsonResponse.setMessage("Appointment Date Required");
			validity = false;
		} else if (data.getApponttime() == null || data.getApponttime() == "") {
			jsonResponse.setMessage("Appointment Time Required");
			validity = false;
		}

		if (validity) {
			try {
				String date = null;
				if (data.getAppontdt() != null && data.getAppontdt() != "") {
					date = DateFormatter.getStringDateNew(data.getAppontdt());
				}

				List<Object[]> x = em.createNamedStoredProcedureQuery("screeningTestAppointment")
						.setParameter("regNo", data.getRegNo()).setParameter("testDate", date)
						.setParameter("testTime", data.getApponttime()).getResultList();
				jsonResponse.setBody(x.get(0));
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Appointment Successfully");
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong. Appointment failed.");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : screenTestEntry DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> screenCheckUpEntry(TestModel data) {
		logger.info("Method : screenCheckUpEntry DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;
		if (data.getRegNo() == null || data.getRegNo() == "") {
			jsonResponse.setMessage("Registration Number Required");
			validity = false;
		} else if (data.getAppontdt() == null || data.getAppontdt() == "") {
			jsonResponse.setMessage("Appointment Date Required");
			validity = false;
		} else if (data.getApponttime() == null || data.getApponttime() == "") {
			jsonResponse.setMessage("Appointment Time Required");
			validity = false;
		}

		if (validity) {
			try {
				String date = null;
				if (data.getAppontdt() != null && data.getAppontdt() != "") {
					date = DateFormatter.getStringDateNew(data.getAppontdt());
				}

				List<Object[]> x = em.createNamedStoredProcedureQuery("screeningChkUpAppointment")
						.setParameter("regNo", data.getRegNo()).setParameter("testDate", date)
						.setParameter("testTime", data.getApponttime()).getResultList();
				jsonResponse.setBody(x.get(0));
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Appointment Successfully");
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong. Appointment failed.");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : screenCheckUpEntry DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> getScreeningTestListAppointmentByDate(
			String appointDate, String labid) {
		logger.info("Method : getScreeningTestListAppointmentByDate Dao starts");

		logger.info("labid" + labid);

		List<AppointmentModel> countryList = new ArrayList<AppointmentModel>();
		JsonResponse<List<AppointmentModel>> jsonResponse = new JsonResponse<List<AppointmentModel>>();
		try {

			if (appointDate != null && appointDate != "") {
				appointDate = DateFormatter.getStringDateNew(appointDate);
			}

			List<Object[]> x = em.createNamedStoredProcedureQuery("appointmentScreenTestListData")
					.setParameter("appointDate", appointDate).setParameter("labid", labid).getResultList();
			for (Object[] m : x) {

				String gender = null;
				if (m[4] != null) {
					if (m[4].toString().contentEquals("1")) {
						gender = "Male";
					} else if (m[4].toString().contentEquals("2")) {
						gender = "Female";
					} else {
						gender = "Others";
					}
				}

				String appStatusName = null;
				if (m[8] != null) {
					if (m[8].toString().contentEquals("0")) {
						appStatusName = "Booked";
					} else if (m[8].toString().contentEquals("1")) {
						appStatusName = "In Progress";
					} else {
						appStatusName = "Completed";
					}
				}

				AppointmentModel dropDownModel = new AppointmentModel(m[0], m[1], m[2], m[3], gender, m[5], m[6], m[7],
						m[8], appStatusName, null);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				Util.setJsonResponse(jsonResponse, countryList, ResponseStatus.success,
						ApiResponseMessage.DATA_FETCH_SUCCESS);
			} else {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.NO_DATA_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
		}
		ResponseEntity<JsonResponse<List<AppointmentModel>>> response = new ResponseEntity<JsonResponse<List<AppointmentModel>>>(
				jsonResponse, HttpStatus.OK);
		logger.info("Method : getScreeningTestListAppointmentByDate Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<AppointmentModel>>> getScreeningCheckUpListAppointmentByDate(
			String appointDate) {
		logger.info("Method : getScreeningCheckUpListAppointmentByDate Dao starts");

		List<AppointmentModel> countryList = new ArrayList<AppointmentModel>();
		JsonResponse<List<AppointmentModel>> jsonResponse = new JsonResponse<List<AppointmentModel>>();
		try {

			if (appointDate != null && appointDate != "") {
				appointDate = DateFormatter.getStringDateNew(appointDate);
			}

			List<Object[]> x = em.createNamedStoredProcedureQuery("appointmentScreenChkUpListData")
					.setParameter("appointDate", appointDate).getResultList();
			for (Object[] m : x) {

				String gender = null;
				if (m[4] != null) {
					if (m[4].toString().contentEquals("1")) {
						gender = "Male";
					} else if (m[4].toString().contentEquals("2")) {
						gender = "Female";
					} else {
						gender = "Others";
					}
				}

				String appStatusName = null;
				if (m[8] != null) {
					if (m[8].toString().contentEquals("0")) {
						appStatusName = "Booked";
					} else if (m[8].toString().contentEquals("1")) {
						appStatusName = "In Progress";
					} else {
						appStatusName = "Completed";
					}
				}

				AppointmentModel dropDownModel = new AppointmentModel(m[0], m[1], m[2], m[3], gender, m[5], m[6], m[7],
						m[8], appStatusName, null);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<AppointmentModel>>> response = new ResponseEntity<JsonResponse<List<AppointmentModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : getScreeningCheckUpListAppointmentByDate Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> changeScreentTestStatus(TestModel data) {
		logger.info("Method : changeScreentTestStatus DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;
		if (data.getId() == null || data.getId() == "") {
			jsonResponse.setMessage("Screening Test ID Required");
			validity = false;
		} else if (data.getAppontstatus() == null || data.getAppontstatus() == "") {
			jsonResponse.setMessage("Appointment Status Required");
			validity = false;
		}

		if (validity) {
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("changeScreeningTestStatus")
						.setParameter("screenTestId", data.getId())
						.setParameter("screenTestStatus", data.getAppontstatus()).getResultList();
				jsonResponse.setBody(x.get(0));
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Status Changed Successfully");
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong.");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : changeScreentTestStatus DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> changeCheckUpStatus(TestModel data) {
		logger.info("Method : changeCheckUpStatus DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;
		if (data.getId() == null || data.getId() == "") {
			jsonResponse.setMessage("Health Check Up ID Required");
			validity = false;
		} else if (data.getAppontstatus() == null || data.getAppontstatus() == "") {
			jsonResponse.setMessage("Appointment Status Required");
			validity = false;
		}

		if (validity) {
			try {

				List<Object[]> x = em.createNamedStoredProcedureQuery("changeCheckUpStatus")
						.setParameter("screenTestId", data.getId())
						.setParameter("screenTestStatus", data.getAppontstatus()).getResultList();
				jsonResponse.setBody(x.get(0));
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Status Changed Successfully");
			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong.");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : changeCheckUpStatus DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> updateSMSStatus(List<MedTelModel> data) {
		logger.info("Method : updateSMSStatus DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;
		if (validity) {
			try {

				for (MedTelModel m : data) {

					byte[] pId = Base64.getEncoder().encode(m.getPatient_uniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(m.getScreening_date());

					/*
					 * String Url = env.getWebURL() +
					 * "user/view-patient-test-report-pdf-download?id=" + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						// TODO Auto-generated catch block
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						smsstatus = CommonUsed.sendSMSReturnResponse(m.getMobile(), encodemsg);

					} catch (ClientProtocolException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					if (smsstatus == 200) {
						try {
							String status = "Yes";

							List<Object[]> x = em.createNamedStoredProcedureQuery("lab_update_sms_status")
									.setParameter("patientid", m.getPatient_uniqueid())
									.setParameter("testdate", m.getScreening_date()).setParameter("smsstatus", status)
									.getResultList();

							jsonResponse.setCode("success");
							jsonResponse.setMessage("Status Changed Successfully");
						} catch (Exception e) {
							e.printStackTrace();
							jsonResponse.setCode("failed");
							jsonResponse.setMessage("Something went wrong.");
						}

					}
				}

			} catch (Exception e) {
				e.printStackTrace();
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Something went wrong.");
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : updateSMSStatus DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<MedTelModel>>> viewMedTeltestListdata(String userid, String page,
			String search) {
		logger.info("Method : viewMedTeltestListdata Dao starts");

		List<MedTelModel> countryList = new ArrayList<MedTelModel>();
		JsonResponse<List<MedTelModel>> jsonResponse = new JsonResponse<List<MedTelModel>>();
		try {
			Integer pageno = Integer.parseInt(page);
			System.out.println(pageno + "------" + userid + "-----------" + search);
			List<Object[]> x = em.createNamedStoredProcedureQuery("viewMedTeltestList").setParameter("userid", userid)
					.setParameter("start", pageno).setParameter("search", search).getResultList();
			for (Object[] m : x) {

				System.out.println(m[7]);

				String url = null;
				if (m[8] != null) {
					byte[] encodeId = Base64.getEncoder().encode(m[8].toString().getBytes());
					String id = new String(encodeId);
					String ndate = null;
					if (m[7] != null) {
						ndate = DateFormatter.returnStringDateNew(m[7].toString());
					}
					// url = env.getWebURL() + "user/view-patient-test-report-pdf-download?id=" + id
					// + "&id2=" + ndate;

					url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + id + "&id2=" + ndate;
//					url = "http://ehealthsystem.com/user/view-patient-test-report-pdf-download?id="+id;
				}

				MedTelModel dropDownModel = new MedTelModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], url,
						m[10]);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<MedTelModel>>> response = new ResponseEntity<JsonResponse<List<MedTelModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : viewMedTeltestListdata Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<MedTelModel>>> userViewTestListdata(String page, String search) {
		logger.info("Method : userViewTestListdata Dao starts");

		List<MedTelModel> countryList = new ArrayList<MedTelModel>();
		JsonResponse<List<MedTelModel>> jsonResponse = new JsonResponse<List<MedTelModel>>();
		try {
			Integer pageno = Integer.parseInt(page);
			System.out.println(pageno);
			List<Object[]> x = em.createNamedStoredProcedureQuery("userViewTestList").setParameter("start", pageno)
					.setParameter("search", search).getResultList();
			for (Object[] m : x) {

				String url = null;
				if (m[0] != null) {
					byte[] encodeId = Base64.getEncoder().encode(m[0].toString().getBytes());
					String id = new String(encodeId);
					Object date = null;
					String ndate = null;
					if (m[2] != null) {
						// date = DateFormatter.returnStringDate(m[2]);
						ndate = m[2].toString();
					}
					/*
					 * url = env.getWebURL() + "user/view-patient-test-report-pdf-download?id=" + id
					 * + "&id2=" + ndate;
					 */

					url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + id + "&id2=" + ndate;

//					url = "http://ehealthsystem.com/user/view-patient-test-report-pdf-download?id="+id;
				}

				MedTelModel dropDownModel = new MedTelModel(m[0], m[1], m[2], m[3], url, m[4]);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<MedTelModel>>> response = new ResponseEntity<JsonResponse<List<MedTelModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : userViewTestListdata Dao ends");
		return response;
	}

	/*
	 * (through user id)
	 */
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<List<MedTelModel>>> viewMedTeltestListdataId(String regno) {
		logger.info("Method : viewMedTeltestListdataId Dao starts");

		List<MedTelModel> countryList = new ArrayList<MedTelModel>();
		JsonResponse<List<MedTelModel>> jsonResponse = new JsonResponse<List<MedTelModel>>();
		try {
			// String regno1="9121448674403477" ;
			List<Object[]> x = em.createNamedStoredProcedureQuery("viewMedTeltestListId").setParameter("regno", regno)
					.getResultList();
			for (Object[] m : x) {
				String url = null;
				if (m[8] != null) {
					byte[] encodeId = Base64.getEncoder().encode(m[8].toString().getBytes());
					String id = new String(encodeId);
					Object date = null;
					String ndate = null;
					if (m[7] != null) {
						// date = DateFormatter.returnStringDate(m[7]);
						ndate = m[7].toString();
					}
					/*
					 * url =env.getWebURL()+"user/view-patient-test-report-pdf-download?id=" + id +
					 * "&id2=" + ndate;
					 */

					url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + id + "&id2=" + ndate;
//					url = "http://ehealthsystem.com/user/view-patient-test-report-pdf-download?id="+id;
				}

				MedTelModel dropDownModel = new MedTelModel(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8], url,
						m[10]);
				countryList.add(dropDownModel);
			}
			jsonResponse.setBody(countryList);

			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<List<MedTelModel>>> response = new ResponseEntity<JsonResponse<List<MedTelModel>>>(
				jsonResponse, HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : viewMedTeltestListdataId Dao ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> viewMedTelTestDetails(String medtelid) {
		logger.info("Method : viewMedTelTestDetails Dao starts");

		List<TestGroupModel> countryList = new ArrayList<TestGroupModel>();
		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		try {
			List<Object[]> x = em.createNamedStoredProcedureQuery("viewMedTeltestDetails")
					.setParameter("medteluniqueid", medtelid).getResultList();
			for (Object[] m : x) {
				TestGroupModel dropDownModel = new TestGroupModel(m[0], m[1], m[2]);
				countryList.add(dropDownModel);
			}
			List<String> groupList = new ArrayList<String>();
			for (TestGroupModel m : countryList) {
				groupList.add(m.getTestgroup());
			}
			HashSet<String> hset = new HashSet<String>(groupList);
			System.out.println(hset);

			HashMap<String, HashMap<String, String>> map = new HashMap<>();

			for (String m : hset) {
				HashMap<String, String> map1 = new HashMap<>();
				for (TestGroupModel a : countryList) {
					if (m.contentEquals(a.getTestgroup())) {
						map1.put(a.getTestname(), a.getTestresult());
					}
				}
				map.put(m, map1);
			}

			System.out.println(map);
			jsonResponse.setBody(map);
			if (countryList.size() > 0) {
				jsonResponse.setCode("success");
				jsonResponse.setMessage("Data Fetched Successfully");
			} else {
				jsonResponse.setCode("failed");
				jsonResponse.setMessage("Data not found");
			}

		} catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
		}
		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);
		System.out.println(response);
		logger.info("Method : viewMedTelTestDetails Dao ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> systemScreeningReportWithECG(String data, String patientId,
			String screenDate, JSONArray jsArray) {
		logger.info("Method : systemScreeningReportWithECG DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		if (!StringUtil.isNull(patientId)) {

			String dbilresult = null;
			String tbilresult = null;
			String tpresult = null;
			String abresult = null;
			String chresult = null;
			String tgresult = null;

			String fullname = null;
			String mobile = null;

			if (jsArray.length() > 0) {
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String testId = null;
					try {
						testId = jsonObj.getString("Test ID");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String testResult = null;
					try {
						testResult = jsonObj.getString("result");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String unit = null;
					try {
						unit = jsonObj.getString("Unit");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String sampleNo = null;
					try {
						sampleNo = jsonObj.getString("sample number");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String refRange = null;
					try {
						refRange = jsonObj.getString("Reference range");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					if (testId.equals("3")) {
						tbilresult = testResult;
					}
					if (testId.equals("4")) {
						dbilresult = testResult;
					}
					if (testId.equals("5")) {
						tpresult = testResult;
					}
					if (testId.equals("6")) {
						abresult = testResult;
					}
					if (testId.equals("13")) {
						chresult = testResult;
					}
					if (testId.equals("16")) {
						tgresult = testResult;
					}

					try {

						logger.info(i + "  " + testId + " ** " + testResult);

						@SuppressWarnings("unchecked")
						List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIDataUKD")
								.setParameter("regNo", patientId).setParameter("pName", null)
								.setParameter("screeningDate", screenDate).setParameter("testResult", testResult)
								.setParameter("testUnit", unit).setParameter("testId", testId)
								.setParameter("refRange", refRange).setParameter("sampleNo", sampleNo)
								.setParameter("jsondata", data).getResultList();
						fullname = x.get(0)[1].toString();
						mobile = x.get(0)[0].toString();
						Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
								ApiResponseMessage.SAVED_SUCCESSFULLY);
					} catch (Exception e) {
						e.printStackTrace();
						Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
								ApiResponseMessage.UNKNOWN_EXCEPTION);
					}

				}
				Boolean booleanval = true;
				if (booleanval) {

					try {

						for (int j = 0; j < 7; j++) {

							String idbil = null;
							String test_id = null;
							if (j == 0) {
								if (!StringUtil.isNull(tbilresult) && !StringUtil.isNull(dbilresult)) {
									Double res = Double.valueOf(tbilresult) - Double.valueOf(dbilresult);
									idbil = df.format(res);
									test_id = "40";
								} else {
									idbil = null;
									test_id = "40";
								}

							}
							if (j == 1) {
								if (!StringUtil.isNull(tpresult) && !StringUtil.isNull(abresult)) {
									Double res = Double.valueOf(tpresult) - Double.valueOf(abresult);
									idbil = df.format(res);
									test_id = "38";
								} else {
									idbil = null;
									test_id = "38";
								}
							}
							if (j == 2) {
								if (!StringUtil.isNull(tpresult) && !StringUtil.isNull(abresult)) {
									Double res = Double.valueOf(abresult)
											/ (Double.valueOf(tpresult) - Double.valueOf(abresult));
									idbil = df.format(res);
									test_id = "39";
								} else {
									idbil = null;
									test_id = "39";
								}
							}
							if (j == 3) {
								if (!StringUtil.isNull(chresult)) {
									Double res = Double.valueOf(chresult) / 4;
									idbil = df.format(res);
									test_id = "14";
								} else {
									idbil = null;
									test_id = "14";
								}
							}
							if (j == 4) {
								if (!StringUtil.isNull(chresult)) {
									Double res = Double.valueOf(chresult) / (Double.valueOf(chresult) / 4);
									idbil = df.format(res);
									test_id = "105";
								} else {
									idbil = null;
									test_id = "105";
								}
							}
							if (j == 5) {
								if (!StringUtil.isNull(tgresult)) {
									Double res = Double.valueOf(tgresult) / 5;
									idbil = df.format(res);
									test_id = "106";
								} else {
									idbil = null;
									test_id = "106";
								}
							}
							if (j == 6) {
								if (!StringUtil.isNull(chresult) && !StringUtil.isNull(tgresult)) {
									Double res = Double.valueOf(chresult) - (Double.valueOf(chresult) / 4)
											- (Double.valueOf(tgresult) / 5);
									idbil = df.format(res);
									test_id = "15";
								} else {
									idbil = null;
									test_id = "15";
								}
							}

							logger.info(j + "  " + test_id + "  **  " + idbil);

							@SuppressWarnings("unchecked")
							List<Object[]> x = em.createNamedStoredProcedureQuery("saveOtherSystemAPIDataUKD")
									.setParameter("regNo", patientId).setParameter("pName", null)
									.setParameter("screeningDate", screenDate).setParameter("testResult", idbil)
									.setParameter("testUnit", null).setParameter("testId", test_id)
									.setParameter("refRange", null).setParameter("sampleNo", null)
									.setParameter("jsondata", data).getResultList();
							Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
									ApiResponseMessage.SAVED_SUCCESSFULLY);
						}

					} catch (Exception e) {
						e.printStackTrace();
						Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
								ApiResponseMessage.UNKNOWN_EXCEPTION);
					}
				}

				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(patientId.getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(screenDate);

					/*
					 * String Url = env.getWebURL()+"user/view-patient-test-report-pdf-download?id="
					 * + userid + "&id2=" + date;
					 */

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						smsstatus = CommonUsed.sendSMSReturnResponse(mobile, encodemsg);

					} catch (ClientProtocolException e1) {
						e1.printStackTrace();
					} catch (IOException e1) {
						e1.printStackTrace();
					}
				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : systemScreeningReportWithECG DAO ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> postECGTestReportNasan(String data, String patientId, String screenDate,
			Map<String, Object> obj) {
		logger.info("Method : postECGTestReportNasan DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		Boolean validity = true;

		String filePath = env.getLogfiles() + "ecg_log.txt";

		if (!StringUtil.isNull(patientId)) {

			if (validity) {
				try {

					logger.info(data + "  " + patientId + " ** " + screenDate);

					@SuppressWarnings("unchecked")
					List<Object[]> x = em.createNamedStoredProcedureQuery("save_nasan_test_report_data")
							.setParameter("regNo", patientId).setParameter("screeningDate", screenDate)
							.setParameter("testResult", data).setParameter("testUnit", null)
							.setParameter("testId", "1000").setParameter("refRange", null)
							.setParameter("sampleNo", null).setParameter("jsondata", obj.toString()).getResultList();

					FileWrite.ecgLogWrite(filePath, patientId, ApiResponseMessage.SAVED_SUCCESSFULLY);
					Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
							ApiResponseMessage.SAVED_SUCCESSFULLY);
				} catch (Exception e) {
					e.printStackTrace();
					FileWrite.ecgLogWrite(filePath, patientId, e.getMessage());
					Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
							ApiResponseMessage.UNKNOWN_EXCEPTION);
				}
			}

		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postECGTestReportNasan DAO ends");
		return response;
	}

	public ResponseEntity<JsonResponse<Object>> postTestReportNasan(MedTelModel data) {
		logger.info("Method : postTestReportNasan DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		if (data != null) {

			String jsondata = data.toString();

			String fullname = null;
			String mobile = null;

			String bpSys = null;
			String bpDia = null;

			if (data.getScreening_details().size() > 0) {
				JSONArray jsArray = new JSONArray(data.getScreening_details());
				for (int i = 0; i < jsArray.length(); i++) {
					JSONObject jsonObj = null;
					try {
						jsonObj = jsArray.getJSONObject(i);
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String testId = null;
					try {
						testId = jsonObj.getString("testId");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String testResult = null;
					try {
						testResult = jsonObj.getString("testResult");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String unit = null;
					try {
						unit = jsonObj.getString("testUnit");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String sampleNo = null;
					try {
						sampleNo = jsonObj.getString("sampleNumber");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					String refRange = null;
					try {
						refRange = jsonObj.getString("refRange");
					} catch (JSONException e1) {
						e1.printStackTrace();
					}

					if (testId.equals("3")) {
						bpSys = testResult;
					}
					if (testId.equals("4")) {
						bpDia = testResult;
					}

					try {

						@SuppressWarnings("unchecked")
						List<Object[]> x = em.createNamedStoredProcedureQuery("save_nasan_test_report_data")
								.setParameter("regNo", data.getUniqueid())
								.setParameter("screeningDate", data.getScreening_date())
								.setParameter("testResult", testResult).setParameter("testUnit", unit)
								.setParameter("testId", testId).setParameter("refRange", refRange)
								.setParameter("sampleNo", sampleNo).setParameter("jsondata", jsondata).getResultList();
						jsonResponse.setBody(x.get(0)[0]);
						fullname = x.get(0)[1].toString();
						mobile = x.get(0)[0].toString();
						Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
								ApiResponseMessage.SAVED_SUCCESSFULLY);
//						jsonResponse.setCode("success");
//						jsonResponse.setMessage("Data Saved Successfully");
					} catch (Exception e) {
						e.printStackTrace();
						Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
//						jsonResponse.setCode("failed");
//						jsonResponse.setMessage("Something went wrong.");
					}

				}

				try {

					String testResult = bpSys + "/" + bpDia;

					@SuppressWarnings("unchecked")
					List<Object[]> x = em.createNamedStoredProcedureQuery("save_nasan_test_report_data")
							.setParameter("regNo", data.getUniqueid())
							.setParameter("screeningDate", data.getScreening_date())
							.setParameter("testResult", testResult).setParameter("testUnit", "mmHg")
							.setParameter("testId", "999").setParameter("refRange", "> 120/80")
							.setParameter("sampleNo", "1").setParameter("jsondata", jsondata).getResultList();
					jsonResponse.setBody(x.get(0)[0]);
					fullname = x.get(0)[1].toString();
					mobile = x.get(0)[0].toString();
					Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
							ApiResponseMessage.SAVED_SUCCESSFULLY);
//					jsonResponse.setCode("success");
//					jsonResponse.setMessage("Data Saved Successfully");
				} catch (Exception e) {
					e.printStackTrace();
					Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, e.getMessage());
//					jsonResponse.setCode("failed");
//					jsonResponse.setMessage("Something went wrong.");
				}

				if (jsonResponse.getCode().equals("success")) {
					byte[] pId = Base64.getEncoder().encode(data.getUniqueid().getBytes());

					String userid = new String(pId);

					String date = DateFormatter.returnStringDateNew(data.getScreening_date());

					String Url = env.getWebURL() + "user/view-patient-test-report-merge?id=" + userid + "&id2=" + date;

					JsonResponse<Object> json = new JsonResponse<Object>();
					/*
					 * json = viewUrl(Url); String link = (String) json.getBody();
					 * logger.info("url----------------" + json); logger.info("url" + link);
					 */
					
					String msg = "Dear User,\r\n" + "\r\n"
							+ "Your Report has been generated successfully! Download from link " + Url + "\r\n" + "\r\n"
							+ "Regards,\r\n" + "eHealthSystem Team";
					String encodemsg = null;
					try {
						encodemsg = URLEncoder.encode(msg, "UTF-8");
					} catch (UnsupportedEncodingException e2) {
						e2.printStackTrace();
					}

					Integer smsstatus = 0;
					try {
						smsstatus = CommonUsed.sendSMSReturnResponse(mobile, encodemsg);

					} catch (ClientProtocolException e1) {
						e1.printStackTrace();
					} catch (IOException e1) {
						e1.printStackTrace();
					}
				}
			}
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postTestReportNasan DAO ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> postTestReportWrizto(WritzoTestModel writzoTestModel) {
		logger.info("Method : postTestReportWrizto DAO starts");

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();

		String fullname = null;
		String mobile = null;

		if (StringUtil.isNull(writzoTestModel.getPatientId())) {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.PATIENT_ID_REQUIRED);
			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);
			return response;
		}
		if (StringUtil.isNull(writzoTestModel.getScreeningDate())) {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.SCREENING_DATE_REQUIRED);
			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);
			return response;
		}

		if (writzoTestModel.getScreeningDetails().size() > 0) {
			JSONArray jsonArray = new JSONArray(writzoTestModel.getScreeningDetails());

			for (int i = 0; i < jsonArray.length(); i++) {
				JSONObject jsonObj = null;
				try {
					jsonObj = jsonArray.getJSONObject(i);
				} catch (JSONException e1) {
					e1.printStackTrace();
				}

				String testName = null;
				String testResult = null;
//				String typeOfResult = null;

				try {
					testName = jsonObj.getString("vitalName");
					testResult = jsonObj.getString("result");
//					typeOfResult = jsonObj.getString("type");
				} catch (JSONException e) {
					e.printStackTrace();
				}

				/***
				 * if(typeOfResult.equals("file")) { // do something }
				 ***/
				if (!StringUtil.isNull(testResult)) {
					try {
						List<Object[]> x = em.createNamedStoredProcedureQuery("save_wrizto_test_report_data")
								.setParameter("regNo", writzoTestModel.getPatientId())
								.setParameter("screeningDate", writzoTestModel.getScreeningDate())
								.setParameter("testName", testName).setParameter("testResult", testResult)
								.setParameter("jsondata", writzoTestModel.toString()).getResultList();
						jsonResponse.setBody(x.get(0)[0]);
						fullname = x.get(0)[1].toString();
						mobile = x.get(0)[0].toString();
						Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
								ApiResponseMessage.SAVED_SUCCESSFULLY);
					} catch (Exception e) {
						e.printStackTrace();
						Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
								ApiResponseMessage.UNKNOWN_EXCEPTION);
					}
				} else {
					Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed,
							ApiResponseMessage.TEST_RESULT_IS_NULL);
				}
			}

		} else {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.TEST_DETAILS_IS_EMPTY);
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postTestReportWrizto DAO ends");
		return response;
	}

	@SuppressWarnings({ "unchecked", "unused" })

	public ResponseEntity<JsonResponse<Object>> postTestReportNadi(APIAiplMasterNadiModel data) {
		logger.info("Method : postTestReportNadi Dao starts" + data);

		JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
		String jsondata = data.toString();
		String fullname = null;
		String mobile = null;
		String createdDate = null;

		Boolean validation = true;
		if (data.getEhsJsonReport().getUh_Id() == null || data.getEhsJsonReport().getUh_Id() == "") {
			validation = false;
			jsonResponse.setMessage("User id Required");
		}
		logger.info("api " + data.getEhsJsonReport().getBdate());

		String datecreted = DateFormatter.getStringDate(data.getEhsJsonReport().getCreatedDt());
		logger.info("datecreted" + datecreted);

		String dateb = DateFormatter.getStringDate(data.getEhsJsonReport().getBdate());

		logger.info("daooo" + dateb);
		try {

			List<Object[]> x = em.createNamedStoredProcedureQuery("save_nadi_test_report_datas")
					.setParameter("p_UHId", data.getEhsJsonReport().getUh_Id())
					.setParameter("p_pType", data.getEhsJsonReport().getPrakruti_Type())
					.setParameter("jsondata", data.getEhsJsonReport().getPrakruti_Detail())
					.setParameter("p_pVata", data.getEhsJsonReport().getPrakruti_Vata())
					.setParameter("p_pPitta", data.getEhsJsonReport().getPrakruti_Pitta())
					.setParameter("p_pKapha", data.getEhsJsonReport().getPrakruti_Kapha())
					.setParameter("p_pDosha", data.getEhsJsonReport().getDosha())
					.setParameter("p_pPulse", data.getEhsJsonReport().getPulse_Rate())
					.setParameter("p_pRhytm", data.getEhsJsonReport().getRhythm())
					.setParameter("p_pDscore", data.getEhsJsonReport().getDigestion_Score())
					.setParameter("p_pSscore", data.getEhsJsonReport().getStress_Score())
					.setParameter("p_TSscore", data.getEhsJsonReport().getToxins_Score())
					.setParameter("p_Bimunity", data.getEhsJsonReport().getBody_Immunity())
					.setParameter("p_Hscore", data.getEhsJsonReport().getHydration_Score())
					.setParameter("p_bala", data.getEhsJsonReport().getBala())
					.setParameter("p_agni", data.getEhsJsonReport().getAgni())
					.setParameter("p_Bdesc", data.getEhsJsonReport().getBala_Description())
					.setParameter("p_Adesc", data.getEhsJsonReport().getAgni_Description())
					.setParameter("p_Laghu", data.getEhsJsonReport().getLaghu())
					.setParameter("p_Guru", data.getEhsJsonReport().getGuru())
					.setParameter("p_LGdesc", data.getEhsJsonReport().getLaghu_Guru_Description())
					.setParameter("p_kathina", data.getEhsJsonReport().getKathina())
					.setParameter("p_murdu", data.getEhsJsonReport().getMrudu())
					.setParameter("p_Mdesc", data.getEhsJsonReport().getKathina_Mrudu_Description())
					.setParameter("p_Sthula", data.getEhsJsonReport().getSthula())
					.setParameter("p_Sukshma", data.getEhsJsonReport().getSukshma())
					.setParameter("p_SSDesc", data.getEhsJsonReport().getSthula_Sukshma_Description())
					.setParameter("p_Tikshna", data.getEhsJsonReport().getTikshna())
					.setParameter("p_Manda", data.getEhsJsonReport().getManda())
					.setParameter("p_BalaDesc", data.getEhsJsonReport().getBala_Description())
					.setParameter("p_Snigdha", data.getEhsJsonReport().getSnigdha())
					.setParameter("p_Ruksha", data.getEhsJsonReport().getRuksha())
					.setParameter("p_SRDesc", data.getEhsJsonReport().getSnigdha_Ruksha_Description())
					.setParameter("p_WPDesc", data.getEhsJsonReport().getWellnessParameter_Description())
					.setParameter("p_Thoughts", data.getEhsJsonReport().getThoughts())
					.setParameter("p_TDesc", data.getEhsJsonReport().getThought_Description())
					.setParameter("p_Stress", data.getEhsJsonReport().getStress())
					.setParameter("p_SDesc", data.getEhsJsonReport().getStress_Description())
					.setParameter("p_Summary", data.getEhsJsonReport().getSummary())
					.setParameter("p_CreatedDt", datecreted)
					.setParameter("p_CreatedTm", data.getEhsJsonReport().getCreatedTm())
					.setParameter("p_VendorId", data.getEhsJsonReport().getVendorId())
					.setParameter("p_vikrutiVataScore", data.getEhsJsonReport().getVikrutiVataScore())
					.setParameter("p_vikrutiPittaScore", data.getEhsJsonReport().getVikrutiPittaScore())
					.setParameter("p_vikrutiKaphaScore", data.getEhsJsonReport().getVikrutiKaphaScore())
					.setParameter("p_appetite", data.getEhsJsonReport().getAppetite())
					.setParameter("p_digestion", data.getEhsJsonReport().getDigestion())
					.setParameter("p_positiveEmotions", data.getEhsJsonReport().getPositiveEmotions())
					.setParameter("p_negativeEmotions", data.getEhsJsonReport().getNegativeEmotions())
					.setParameter("p_activity", data.getEhsJsonReport().getActivity())
					.setParameter("p_strength", data.getEhsJsonReport().getStrength())
					.setParameter("p_attention", data.getEhsJsonReport().getAttention())
					.setParameter("p_sleep", data.getEhsJsonReport().getSleep())
					.setParameter("p_currentDosha", data.getEhsJsonReport().getCurrentDosha())
					.setParameter("p_bodyImmunityDescr", data.getEhsJsonReport().getBodyImmunityDescr())
					.setParameter("p_digestionScoreDescr", data.getEhsJsonReport().getDigestionScoreDescr())
					.setParameter("p_hydrationScoreDescr", data.getEhsJsonReport().getHydrationScoreDescr())
					.setParameter("p_stressScoreDescr", data.getEhsJsonReport().getStressScoreDescr())
					.setParameter("p_grainsDos", data.getEhsJsonReport().getGrainsDos())
					.setParameter("p_grainsDonts", data.getEhsJsonReport().getGrainsDonts())
					.setParameter("p_legumeDos", data.getEhsJsonReport().getLegumeDos())
					.setParameter("p_legumeDonts", data.getEhsJsonReport().getLegumeDonts())
					.setParameter("p_vegDos", data.getEhsJsonReport().getVegDos())
					.setParameter("p_vegDonts", data.getEhsJsonReport().getVegDonts())
					.setParameter("p_spicesDos", data.getEhsJsonReport().getSpicesDos())
					.setParameter("p_spicesDonts", data.getEhsJsonReport().getSpicesDonts())
					.setParameter("p_leafyDos", data.getEhsJsonReport().getLeafyDos())
					.setParameter("p_leafyDonts", data.getEhsJsonReport().getLeafyDonts())
					.setParameter("p_oilDos", data.getEhsJsonReport().getOilDos())
					.setParameter("p_oilDonts", data.getEhsJsonReport().getOilDonts())
					.setParameter("p_nonvegDos", data.getEhsJsonReport().getNonvegDos())
					.setParameter("p_nonvegDonts", data.getEhsJsonReport().getNonvegDonts())
					.setParameter("p_fruitsDos", data.getEhsJsonReport().getFruitsDos())
					.setParameter("p_fruitsDonts", data.getEhsJsonReport().getFruitsDonts())
					.setParameter("p_nutsnDFDos", data.getEhsJsonReport().getNutsnDFDos())
					.setParameter("p_nutsnDFDonts", data.getEhsJsonReport().getNutsnDFDonts())
					.setParameter("p_milkproductDos", data.getEhsJsonReport().getMilkproductDos())
					.setParameter("p_milkproductDonts", data.getEhsJsonReport().getMilkproductDonts())
					.setParameter("p_recipeDos", data.getEhsJsonReport().getRecipeDos())
					.setParameter("p_recipeDonts", data.getEhsJsonReport().getRecipeDonts())
					.setParameter("p_yogaDos", data.getEhsJsonReport().getYogaDos())
					.setParameter("p_yogaDonts", data.getEhsJsonReport().getYogaDonts())
					.setParameter("p_fitnessDos", data.getEhsJsonReport().getFitnessDos())
					.setParameter("p_fitnessDonts", data.getEhsJsonReport().getFitnessDonts())
					.setParameter("p_symptoms", data.getEhsJsonReport().getSymptoms())
					.setParameter("p_prvata", data.getEhsJsonReport().getVataNadiSignal())
					.setParameter("p_prpitta", data.getEhsJsonReport().getKaphaNadiSignal())
					.setParameter("p_prkapha", data.getEhsJsonReport().getPittaNadiSignal())
					.setParameter("p_jsondata", data.getEhsJsonReport().getJsondata())
					.setParameter("p_height", data.getEhsJsonReport().getHeight())
					.setParameter("p_weight", data.getEhsJsonReport().getWeight()).setParameter("p_dob", dateb)
					.setParameter("p_bmi", data.getEhsJsonReport().getBmi())
					.setParameter("p_age", data.getEhsJsonReport().getAge())

					.getResultList();

			logger.info("vatttaaa" + data.getEhsJsonReport().getVataNadiSignal());
			logger.info("jjjjjj" + x.get(0));
			jsonResponse.setBody(x.get(0));
			System.out.println("===>>>" + jsonResponse);

			mobile = x.get(0)[0].toString();
			fullname = x.get(0)[1].toString();
			createdDate = x.get(0)[2].toString();
			logger.info("createdDate" + createdDate);

			Util.setJsonResponse(jsonResponse, x.get(0)[0], ResponseStatus.success,
					ApiResponseMessage.SAVED_SUCCESSFULLY);

			System.out.println(data);

			jsonResponse.setCode("success");
			jsonResponse.setMessage("User Updated Successfully");
		}

		catch (Exception e) {
			jsonResponse.setCode("failed");
			jsonResponse.setMessage(e.getMessage());
			e.printStackTrace();
		}

		if (jsonResponse.getCode().equals("success")) {
			logger.info("jjjgggshsh" + jsonResponse.getCode());
			byte[] pId = Base64.getEncoder().encode(data.getEhsJsonReport().getUh_Id().getBytes());

			String userid = new String(pId);
			String dateUser = DateFormatter.returnStringDateNew(createdDate);

			logger.info("dateUser" + dateUser);

			String Url = env.getWebURL() + "user/view-patient-test-report-nadi-download?id=" + userid + "&id2="
					+ dateUser;
			JsonResponse<Object> json = new JsonResponse<Object>();
			/*
			 * json = viewUrl(Url); String link = (String) json.getBody();
			 * logger.info("url----------------" + json); logger.info("url" + link);
			 */

			/*
			 * String Url =
			 * "http://localhost:4051/user/view-patient-test-report-nadi-download?id=" +
			 * userid + "&id2=" + dateUser;
			 */

			String msg = "Dear User,\r\n" + "\r\n" + "Your Report has been generated successfully! Download from link "
					+ Url + "\r\n" + "\r\n" + "Regards,\r\n" + "eHealthSystem Team";

			logger.info("msg====" + msg);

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
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.TEST_DETAILS_IS_EMPTY);
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postTestReportNadi Dao ends");
		return response;
	}

/// postTestReportBrScanpostTestReportBrScanpostTestReportBrScanpostTestReportBrScan
	@SuppressWarnings("unchecked")
	public ResponseEntity<JsonResponse<Object>> postTestReportBrScan(SpiroTestModel data) {
		logger.info("Method : postTestReportBrScan Dao starts");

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

				List<Object[]> x = em.createNamedStoredProcedureQuery("save_brscan_test_report_datas")
						.setParameter("p_uid", data.getUserId()).
						// setParameter("p_docName", data.getDocName())
						// .setParameter("p_docType", data.getDocType()).
						setParameter("p_fileType", data.getFileName())
						// .setParameter("createddt", data.getCreatedDt())
						// .setParameter("createdtm", data.getCreatedTm())
						// .setParameter("vendorid", data.getVendorId())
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

//			String Url = env.getWebURL() + "document/brscan/" + data.getFileName();
//			System.out.println(Url);
//			String msg = "Dear " + fullname + ",\n" + "\n"
//					+ "Your Report has been generated successfully! Download from link " + Url + "\n\n" + "Regards,\r\n"
//					+ "eHealthSystem Team";
//			String encodemsg = null;
//			try {
//				encodemsg = URLEncoder.encode(msg, "UTF-8");
//			} catch (UnsupportedEncodingException e2) {
//				// TODO Auto-generated catch block
//				e2.printStackTrace();
//			}
//
//			Integer smsstatus = 0;
//			try {
//				smsstatus = CommonUsed.sendSMSReturnResponse(mobile, encodemsg);
//
//			} catch (ClientProtocolException e1) {
//				// TODO Auto-generated catch block
//				e1.printStackTrace();
//			} catch (IOException e1) {
//				// TODO Auto-generated catch block
//				e1.printStackTrace();
//			}
		}

		else {
			Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.BRSCAN_DETAILS_IS_EMPTY);
		}

		ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
				HttpStatus.OK);

		logger.info("Method : postTestReportBrScan Dao ends");
		return response;

	}

	/*
	 * @SuppressWarnings("deprecation") public JsonResponse<Object> viewUrl(String
	 * url) { logger.info("Method : viewUrl Dao starts");
	 * 
	 * JsonResponse<Object> jsonResponse = new JsonResponse<Object>(); try {
	 * 
	 * HttpResponse<String> response =
	 * Unirest.post("https://cleanuri.com/api/v1/shorten") .header("Content-Type",
	 * "application/x-www-form-urlencoded") .field("url", url) .asString();
	 * System.out.println("response ===> " + response.getBody()); String surl =
	 * null; if (response.getBody() != null) { JSONObject json = new
	 * JSONObject(response.getBody().toString()); if (!json.isEmpty()) { surl =
	 * json.getString("result_url"); } }
	 * 
	 * jsonResponse.setBody(surl); jsonResponse.setCode("success");
	 * jsonResponse.setMessage("Data Fetched Successfully");
	 * 
	 * } catch (Exception e) {
	 * 
	 * e.printStackTrace(); jsonResponse.setCode("failed");
	 * jsonResponse.setMessage(e.getMessage());
	 * 
	 * }
	 * 
	 * logger.info("Method : viewUrl Dao ends"); return jsonResponse; }
	 */
	
	
	//update height weight
	
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<Object>> updateheightweightDao(MedTelModel data) {
			logger.info("Method : updateheightweight DAO starts");

			JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
	         
			
			
			
				try {
					logger.info("id" + data.getPatientId());
					List<Object[]> x = em.createNamedStoredProcedureQuery("update_height_weight")
							.setParameter("p_pid", data.getPatientId())
							.setParameter("p_height", data.getHeight()).setParameter("p_weight", data.getWeight())
							.setParameter("p_dob", data.getDob())
							.setParameter("p_age", data.getAge())
							

							.getResultList();
					jsonResponse.setBody(x.get(0));
					// logger.info("return"+x.get(0)[1].toString());
					jsonResponse.setCode("success");
					jsonResponse.setMessage("Updated  Successfully");
				} catch (Exception e) {
					e.printStackTrace();
					jsonResponse.setCode("failed");
					jsonResponse.setMessage("Something went wrong.");
				}
		

			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);

			logger.info("Method : updateheightweight DAO ends");
			return response;
		}
		
		/// postTestReportBrScanpostTestReportBrScanpostTestReportBrScanpostTestReportBrScan
		@SuppressWarnings("unchecked")
		public ResponseEntity<JsonResponse<Object>> postTestReportSthescope(SthescopeTestModel data) {
			
			logger.info("Method : postTestReportSthescope Dao starts"+data);

			JsonResponse<Object> jsonResponse = new JsonResponse<Object>();
			/*
			 * String jsondata = data.toString(); String fullname = null; String mobile =
			 * null;
			 * 
			 * Boolean validation = true;
			 */
			String stethscopereading = "";

			if (data.getData() != null) {
				
						stethscopereading = stethscopereading + "(\'" + data.getData().getAortic() + "\',\'" +data.getData().getPulmonic() + "\',\'"
								+ data.getData().getTricuspid() + "\',\'" + data.getData().getMitral()+ "\',\'" + data.getRequest_id() + "\'),";

					
					stethscopereading = stethscopereading.substring(0, stethscopereading.length() - 1);
				
			}else {
				stethscopereading = "";
				}


			try {

				if (data.getRequest_id() != null || data.getRequest_id() != "") {

					System.out.println("data.getUserid()---------"+data.getRequest_id());
					System.out.println("stethscopereading---------"+stethscopereading);
					List<Object[]> x = em.createNamedStoredProcedureQuery("save_stethescope_test_report_datas")
							.setParameter("p_uid", data.getRequest_id())
							.setParameter("stethscopereading", stethscopereading)
							.getResultList();

					jsonResponse.setBody(x.get(0));
					System.out.println("===>>>" + jsonResponse);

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
				byte[] pId = Base64.getEncoder().encode(data.getRequest_id().getBytes());

				String userid = new String(pId);

			
			}

			else {
				Util.setJsonResponse(jsonResponse, null, ResponseStatus.failed, ApiResponseMessage.STETH_DETAILS_IS_EMPTY);
			}

			ResponseEntity<JsonResponse<Object>> response = new ResponseEntity<JsonResponse<Object>>(jsonResponse,
					HttpStatus.OK);

			logger.info("Method : postTestReportSthescope Dao ends");
			return response;

	}
		
		public ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>> getStressQuantifier(String id) {
			logger.info("Method : RestStressQuantificationModel starts"+id);
			SpiroTestModel IssueNote = new SpiroTestModel();

			JsonResponse<List<RestStressQuantificationModel>> resp = new JsonResponse<List<RestStressQuantificationModel>>();
			List<RestStressQuantificationModel> spirodetails = new ArrayList<RestStressQuantificationModel>();

			try {
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("get_stress_details").setParameter("p_userid", id)
						.getResultList();

				// String fileName = null;
				for (Object[] m : x) {
					logger.info("mmmm" + m[1]);

					String docImg = null;
					if (m[1] != null && m[1] != "" && m[1] != " " && !m[1].toString().equals(" ") && !m[1].toString().equals(null)
							&& !m[1].toString().equals("")) {
						docImg = env.getBaseURL() + "nirmalyaRest/document/stress/" + m[1].toString();
					} else {
						docImg = "";
					}

					RestStressQuantificationModel item = new RestStressQuantificationModel(m[0] , docImg);
					logger.info("imggg" + docImg);
					spirodetails.add(item);
				}
				if (spirodetails.size() > 0) {
					Util.setJsonResponse(resp, spirodetails, ResponseStatus.success,
							ApiResponseMessage.DATA_FETCH_SUCCESS);
				} else {
					Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
				}

			} catch (Exception e) {
				Util.setJsonResponse(resp, null, ResponseStatus.failed, e.getMessage());
			}
			

			ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>> response = new ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>>(
					resp, HttpStatus.OK);
			logger.info("Method : RestStressQuantificationModel Dao ends");
			logger.info("@@@@@@@@@@@",response);
			return response;
		}
		
		
		public ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>> getStressQuantifierView() {
			logger.info("Method : getStressQuantifierView starts");
			SpiroTestModel IssueNote = new SpiroTestModel();

			JsonResponse<List<RestStressQuantificationModel>> resp = new JsonResponse<List<RestStressQuantificationModel>>();
			List<RestStressQuantificationModel> spirodetails = new ArrayList<RestStressQuantificationModel>();

			try {
				@SuppressWarnings("unchecked")
				List<Object[]> x = em.createNamedStoredProcedureQuery("get_stress_details_view").
						getResultList();

				// String fileName = null;
				for (Object[] m : x) {
					logger.info("mmmm" + m[1]);

					String docImg = null;
					if (m[1] != null && m[1] != "" && m[1] != " " && !m[1].toString().equals(" ") && !m[1].toString().equals(null)
							&& !m[1].toString().equals("")) {
						docImg = env.getBaseURL() + "nirmalyaRest/document/stress/" + m[1].toString();
					} else {
						docImg = "";
					}

					RestStressQuantificationModel item = new RestStressQuantificationModel(m[0] , docImg);
					logger.info("imggg" + docImg);
					spirodetails.add(item);
				}
				if (spirodetails.size() > 0) {
					Util.setJsonResponse(resp, spirodetails, ResponseStatus.success,
							ApiResponseMessage.DATA_FETCH_SUCCESS);
				} else {
					Util.setJsonResponse(resp, null, ResponseStatus.failed, ApiResponseMessage.DATA_FECTH_FAILED);
				}

			} catch (Exception e) {
				Util.setJsonResponse(resp, null, ResponseStatus.failed, e.getMessage());
			}
			

			ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>> response = new ResponseEntity<JsonResponse<List<RestStressQuantificationModel>>>(
					resp, HttpStatus.OK);
			logger.info("Method : getStressQuantifierView Dao ends");
			logger.info("@@@@@@@@@@@",response);
			return response;
		}
		public JsonResponse<SthescopeTestModel> getTestReportSthescope(String id) {
			logger.info("Method in Dao: getTestReportSthescope Dao starts"+id);

			SthescopeTestModel orderList = new SthescopeTestModel();

					List<StethescopeSubModel> vendorList = new ArrayList<StethescopeSubModel>();
					try {

						List<Object[]> x1 = em.createNamedStoredProcedureQuery("view_stethescopedatalist")
								.setParameter("requestId", id).getResultList();
						orderList.setRequest_id(id);
						for (Object[] m : x1) {

							StethescopeSubModel model = new StethescopeSubModel(m[0], m[1], m[2], m[3]);
							
							logger.info("vendorList"+model);	

							orderList.setData(model);}

					} catch (Exception e) {
						e.printStackTrace();
					}
					

			JsonResponse<SthescopeTestModel> resp = new JsonResponse<SthescopeTestModel>();
			resp.setBody(orderList);
			
			resp.setCode("success");
			resp.setMessage("Data Fetched Successfully");
			logger.info("Method in Dao: getTestReportSthescope Dao ends" + resp);
			return resp;
		}

		//medpedia vedios
		public JsonResponse<List<DropDownModel>> getMedpediaData() {
			logger.info("Method : getMedpediaData Dao starts");

			List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("medpedia_data_view").getResultList();
				for (Object[] m : x) {
					
				DropDownModel viewdemo = new DropDownModel(m[0], m[1], m[2]);
				 								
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
			System.out.println("getMedpediaData  DAOOOOOOOOOOOOOOOOOOOO--------"+resp);
			logger.info("Method : getMedpediaData Dao ends");
			return resp;
		}
	

		@SuppressWarnings("unchecked")
		public JsonResponse<Object> viewPackageTestDetails() {
			logger.info("Method : viewPackageTestDetails Dao starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				List<Object[]> x = em.createNamedStoredProcedureQuery("package_test_view_json").getResultList();
				System.out.println("x>>>"+x);
				resp.setBody(x);
				resp.setCode("success");
				resp.setMessage("Data Fetched successfully");
			} catch (Exception e) {
				e.printStackTrace();
			}
			logger.info("Method : viewPackageTestDetails Dao ends");
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<HealthDaysApiModel>> gethealthdaysdata() {
			logger.info("Method : gethealthdaysdata Dao starts");

			List<HealthDaysApiModel> getAllemployee = new ArrayList<HealthDaysApiModel>();
			JsonResponse<List<HealthDaysApiModel>> resp = new JsonResponse<List<HealthDaysApiModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("healthdays_data_view").getResultList();
				for (Object[] m : x) {
					String catagoryImg = null;
					if (m[3] != null && m[3] != "" && m[3] != " " && !m[3].toString().equals(" ")
							  && !m[3].toString().equals(null) && !m[3].toString().equals("")) {
						  catagoryImg = env.getWebURL() +  "document/document/" + m[3].toString();
					  }
					  else { catagoryImg = ""; 
					  }
					 
					
					logger.info("catagoryImg==== "+catagoryImg);
					HealthDaysApiModel viewdemo = new HealthDaysApiModel(m[0], m[1], m[2],catagoryImg,m[4]);
				 								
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
			logger.info("Method : gethealthdaysdata Dao ends"+resp);
			return resp;
		}
		
		@SuppressWarnings("unchecked")
		public JsonResponse<List<DropDownModel>> gethealthdaysdataBydate(String date) {
			logger.info("Method : gethealthdaysdataBydate Dao starts");

			List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("healthdays_daysview")
						.setParameter("dateid", date).getResultList();
				for (Object[] m : x) {
					
				DropDownModel viewdemo = new DropDownModel(m[0], m[1], m[2]);
				 								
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
			logger.info("Method : gethealthdaysdataBydate Dao ends");
			return resp;
		}

		public JsonResponse<List<DropDownModel>> getGovtCourses() {
			logger.info("Method : getGovtCourses Dao starts");

			List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("govt_course_data_view").getResultList();
				for (Object[] m : x) {
					
				DropDownModel viewdemo = new DropDownModel(m[0], m[1], m[2]);
				 								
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
			logger.info("Method : getGovtCourses Dao ends");
			return resp;
		}

		public JsonResponse<List<DropDownModel>> getJobCourses() {
			logger.info("Method : getJobCourses Dao starts");

			List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("job_course_data_view").getResultList();
				for (Object[] m : x) {
					
				DropDownModel viewdemo = new DropDownModel(m[0], m[1], m[2]);
				 								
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
			logger.info("Method : getJobCourses Dao ends");
			return resp;
		}

		public JsonResponse<List<DropDownModel>> getEventData() {
			logger.info("Method : getEventData Dao starts");

			List<DropDownModel> getAllemployee = new ArrayList<DropDownModel>();
			JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("events_data_view").getResultList();
				for (Object[] m : x) {
					
				DropDownModel viewdemo = new DropDownModel(m[0], m[1], m[2]);
				 								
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
			logger.info("Method : getEventData Dao ends");
			return resp;
		}
		
		
		/************************** add  Health  Days**********************/
		@SuppressWarnings("unchecked")
		public JsonResponse<Object> addHealthDays(HealthDaysApiModel employee) {
			logger.info("Method : addHealthDays Dao starts"+employee);
			JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				if (StringUtil.isNull(employee.getHiddenId())) {
					
					 List<Object[]> x = em.createNamedStoredProcedureQuery("health_days_add")
							 .setParameter("p_date", employee.getDueDateId())
					         .setParameter("p_descr", employee.getDescription())
					         .setParameter("p_attachment", employee.getAttachment()).getResultList();
					
				}
				else {
					List<Object[]> x = em.createNamedStoredProcedureQuery("health_days_modify")
							.setParameter("p_hpId", employee.getHiddenId())
							  .setParameter("p_date", employee.getDueDateId())
							  .setParameter("p_descr", employee.getDescription())
							  .setParameter("p_attachment", employee.getAttachment()).getResultList();
				}

				resp.setCode("success");
				resp.setMessage("Data Saved Successfully");

			} catch (Exception e) {
				e.printStackTrace();
				resp.setCode("failed");
				resp.setMessage("Something went wrong");
			}
			logger.info("Method : addHealthDays Dao ends"+resp);
			return resp;
		}
		
		
		/************************** edit  Health  Days  **********************/
		@SuppressWarnings("unchecked")
		public JsonResponse<List<HealthDaysApiModel>> editHealthDaysData(String id) {
			logger.info("Method : editHealthDaysData Dao starts"+id);

			List<HealthDaysApiModel> getAllemployee = new ArrayList<HealthDaysApiModel>();
			JsonResponse<List<HealthDaysApiModel>> resp = new JsonResponse<List<HealthDaysApiModel>>();
			try {						
				List<Object[]> x = em.createNamedStoredProcedureQuery("health_days_edit")
						.setParameter("id", id).getResultList();
				for (Object[] m : x) {
					Object startdate = null;
					Object enddate = null;
					String catagoryImg = null;
					if (m[3] != null && m[3] != "" && m[3] != " " && !m[3].toString().equals(" ")
							  && !m[3].toString().equals(null) && !m[3].toString().equals("")) {
						  catagoryImg = env.getWebURL() +  "document/document/" + m[3].toString();
					  }
					  else { catagoryImg = ""; 
					  }
					 
					
					logger.info("catagoryImg==== "+catagoryImg);
					HealthDaysApiModel viewdemo = new HealthDaysApiModel(m[0], m[1], m[2],catagoryImg,null);
				 								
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
			System.out.println("editHealthDaysData----------------"+resp);
			logger.info("Method : editHealthDaysData Dao ends");
			return resp;
		}
	
	
}
