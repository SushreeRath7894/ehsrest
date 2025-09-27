package nirmalya.aatithya.restmodule.api.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.jsonwebtoken.ExpiredJwtException;
import nirmalya.aatithya.restmodule.api.dao.AdminDaoAPI;
import nirmalya.aatithya.restmodule.api.model.APIAdminModel;
import nirmalya.aatithya.restmodule.common.EnvironmentVaribles;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;
import nirmalya.aatithya.restmodule.security.config.JwtTokenUtil;
import nirmalya.aatithya.restmodule.service.JwtUserDetailsService;
import nirmalya.aatithya.restmodule.user.model.AppMasterModel;
import nirmalya.aatithya.restmodule.util.DocumentUpload;
import nirmalya.aatithya.restmodule.util.Util;

@RestController
@RequestMapping(value = "api")
public class AdminControllerAPI {

	@Autowired
	AdminDaoAPI adminDaoAPI;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	DocumentUpload documentUpload;

	Logger logger = LoggerFactory.getLogger(AdminControllerAPI.class);
	
	@Autowired
	private JwtUserDetailsService jwtUserDetailsService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@PostMapping("/authourizetoken")
	public JsonResponse<UserDetails> Authourize(HttpServletRequest request) {
		String AuthKey = request.getHeader("Authorization");
		String jwtToken = AuthKey.substring(7);
		JsonResponse<UserDetails> response = new JsonResponse<UserDetails>();
		String username = "";
		try {
			username = jwtTokenUtil.getUsernameFromToken(jwtToken);
			UserDetails userDetails = this.jwtUserDetailsService.loadUserByUsername(username);
			// if token is valid configure Spring Security to manually set
			// authentication
			if (jwtTokenUtil.validateToken(jwtToken, userDetails)) {
				response.setBody(userDetails);
				response.setMessage("Authourized");
				response.setCode("200");
			}
		} catch (IllegalArgumentException e) {
			System.out.println("Unable to get JWT Token");
			response.setBody(null);
			response.setMessage("Unable to get JWT Token");
			response.setCode("401");
		} catch (ExpiredJwtException e) {
			System.out.println("JWT Token has expired");
			response.setBody(null);
			response.setMessage("JWT Token has expired");
			response.setCode("401");
		} catch(Exception e) {
			response.setBody(null);
			response.setMessage(e.getMessage());
			response.setCode("401");
		}
		return response;
	}

	@PostMapping(value = "/post-data-for-news-media", headers = "content-type=multipart/*", consumes = {
			"application/*" })
	public ResponseEntity<JsonResponse<Object>> postDataForNewsAndMedia(APIAdminModel apiAdminModel) {
		logger.info("Method : postDataForNewsAndMedia starts");

		MultipartFile multipartFile = apiAdminModel.getMultipleFile();
		String fileName = null;
		if (multipartFile != null) {
			byte[] bytes = null;
			try {
				bytes = multipartFile.getBytes();
			} catch (IOException e) {
				logger.error(e.getMessage());
			}
			fileName = documentUpload.saveAllTypeDocument(bytes, apiAdminModel.getExtension(),
					"ADMIN_" + apiAdminModel.getAdmId(), "NEWSMEDIA");
		}
		apiAdminModel.setFileName(fileName);

		logger.info("Method : postDataForNewsAndMedia ends");
		return adminDaoAPI.postDataForNewsAndMedia(apiAdminModel);
	}

	@GetMapping(value = "/get-news-media-details-api")
	public ResponseEntity<JsonResponse<List<APIAdminModel>>> getNewsMediaDetailsApi(@RequestParam String patid) {
		logger.info("Method : getNewsMediaDetailsApi starts");

		logger.info("Method : getMedicalDataUploadList ends");
		return adminDaoAPI.getNewsMediaDetailsDao(patid);
	}
	
	@PostMapping(value = "/post-data-for-news-media-web")
	public ResponseEntity<JsonResponse<Object>> postDataForNewsAndMediaWeb( @RequestBody  APIAdminModel apiAdminModel) {
		logger.info("Method : postDataForNewsAndMediaWeb starts");
		System.out.println("apiAdminModel===="+apiAdminModel);
		if(!Util.isNull(apiAdminModel.getBytes())) {
			String fileName = documentUpload.saveAllTypeDocument(apiAdminModel.getBytes(), apiAdminModel.getExtension(),
					"ADMIN_" + apiAdminModel.getAdmId(), "NEWSMEDIA");
			apiAdminModel.setFileName(fileName);
		}
		logger.info("Method : postDataForNewsAndMediaWeb ends");
		return adminDaoAPI.postDataForNewsAndMediaWeb(apiAdminModel);
	}
	
	@GetMapping(value = "/delete-news-media-details-api")
	public ResponseEntity<JsonResponse<Object>> deleteNews(@RequestParam String id){
		logger.info("Method : deleteNews starts");
		logger.info("Method : deleteNews starts");
		return adminDaoAPI.deleteNewsDao(id);
	}
	
	@GetMapping(value = "/get-live-streaming-details-api")
	public ResponseEntity<JsonResponse<List<APIAdminModel>>> livestreamingdetailsApi(String id) {
		logger.info("Method : livestreamingdetailsApi starts");

		logger.info("Method : livestreamingdetailsApi ends");
		return adminDaoAPI.livestreamingdetailsApiDao(id);
	}


	@RequestMapping(value = "get-stem-cell-api", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getStemCellMob() {
		logger.info("Method : getStemCellMob starts");
		
		logger.info("Method : getStemCellMob ends");
		return adminDaoAPI.getStemCellMob();
	}
	
	@RequestMapping(value = "get-govt-scheme-api", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getGovtSchemeApi(@RequestParam String govt_type, @RequestParam Integer state_id) {
		logger.info("Method : getGovtSchemeApi starts");
		
		logger.info("Method : getGovtSchemeApi ends");
		return adminDaoAPI.getGovtSchemeApi(govt_type,state_id);
	}
	
	@RequestMapping(value = "get-govt-scheme-dtls-api", method = { RequestMethod.GET })
	public ResponseEntity<JsonResponse<List<AppMasterModel>>> getGovtSchemeDetailsApi(@RequestParam Integer scheme_id) {
		logger.info("Method : getGovtSchemeDetailsApi starts");
		
		logger.info("Method : getGovtSchemeDetailsApi ends");
		return adminDaoAPI.getGovtSchemeDetailsApi(scheme_id);
	}
}
