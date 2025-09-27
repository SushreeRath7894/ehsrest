package nirmalya.aatithya.restmodule.api.controller;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aatithya.restmodule.api.model.APIAdminModel;
import nirmalya.aatithya.restmodule.common.utils.JsonResponse;

@RestController
@RequestMapping(value = "api")
public class ABHAController {

	Logger logger = LoggerFactory.getLogger(ABHAController.class);
	
	@GetMapping(value = "/get-access-token")
	public JsonResponse<Object> getToken() {
		logger.info("Method : getToken starts");
		
		JsonResponse<Object> json = new JsonResponse<Object>();
		
		String access_token = getAccessToken();
		
		if(access_token != null) {
			json.setBody(access_token);
			json.setMessage("Access Token Generated");
			json.setCode("success");
		} else {
			json.setMessage("Access Token Not Generated");
			json.setCode("failed");
		}

		logger.info("Method : getToken ends");
		return json;
	}
	
	@PostMapping(value = "/get-aadhaar-otp")
	public JsonResponse<Object> getAadhaarOTP(@RequestBody Map<String,Object> data) {
		logger.info("Method : getAadhaarOTP starts");
		
		JsonResponse<Object> json = new JsonResponse<Object>();
		
		JSONObject jsonObject = new JSONObject();
		
		jsonObject.put("aadhaar", data.get("aadhaar"));
		
		String access_token = getAccessToken();
		
		ResponseEntity<?> otp = getAadharOtp(jsonObject,access_token);
		
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> mapFromString = new HashMap<>();
		try {
		    mapFromString = mapper.readValue(otp.getBody().toString(), new TypeReference<Map<String, Object>>() {
		        });
		} catch (IOException e) {
			logger.info("Response OTP");
		}
		
		System.out.println(otp.getBody());
		System.out.println(mapFromString);

		logger.info("Method : getAadhaarOTP ends");
		return json;
	}
	
	public String getAccessToken() {
		
		try {
			JSONObject requestLogin = new JSONObject();
			RestTemplate restTemplate = new RestTemplate();
			requestLogin.put("clientId", ABHADetails.CLIENT_ID);
			requestLogin.put("clientSecret", ABHADetails.CLIENT_SECRET);
			HttpHeaders httpHeaders = new HttpHeaders();
			httpHeaders.setAcceptCharset(Arrays.asList(Charset.forName("UTF-8"), Charset.forName("UTF-16")));
			httpHeaders.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity<String> httpEntity = new HttpEntity<>(requestLogin.toString(), httpHeaders);
			ResponseEntity<HashMap> response = restTemplate.exchange(ABHADetails.ACCESS_TOKEN_URL, HttpMethod.POST, httpEntity,
					HashMap.class);
			if (response.getStatusCode().is2xxSuccessful()) {
				HashMap body = response.getBody();
				logger.info("Getting token");
				return "Bearer " + body.get("accessToken");
			}
		} catch (Exception exception) {
			return null;
		}
		return null;
	}
	
	public ResponseEntity<?> getAadharOtp(JSONObject requestBody, String authenticationToken) {
		
		System.out.println(requestBody);
		
        if (authenticationToken != null) {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.set("Authorization", authenticationToken);
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
            httpHeaders.setAcceptCharset(Arrays.asList(Charset.forName("UTF-8"), Charset.forName("UTF-16")));
            HttpEntity<String> httpEntity = new HttpEntity<>(requestBody.toString(), httpHeaders);
            System.out.println(httpEntity);
            ResponseEntity<HashMap> exchange = restTemplate.exchange(ABHADetails.AADHAAR_OTP_URL, HttpMethod.POST, httpEntity, HashMap.class);
            return exchange;

        } else {
            return new ResponseEntity<>("Service Unavailable", HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
	
	 public ResponseEntity<?> verifyAadharOtp(JSONObject requestBody, String authenticationToken) {
	        if (authenticationToken != null) {
	            RestTemplate restTemplate = new RestTemplate();
	            HttpHeaders httpHeaders = new HttpHeaders();
	            httpHeaders.set("Authorization", authenticationToken);
	            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
	            HttpEntity<String> http = new HttpEntity<>(requestBody.toString(), httpHeaders);
	            ResponseEntity<HashMap> exchange = restTemplate.exchange(ABHADetails.AADHAAR_VERIFY_OTP_URL, HttpMethod.POST, http, HashMap.class);
	            return exchange;
	        } else {
	            return new ResponseEntity<>("Service Unavailable", HttpStatus.SERVICE_UNAVAILABLE);
	        }
	    }
}
