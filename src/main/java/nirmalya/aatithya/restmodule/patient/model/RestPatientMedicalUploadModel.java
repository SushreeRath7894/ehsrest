package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;


public class RestPatientMedicalUploadModel {

	private String medUpldId;
	private String medicationId;
	private List<RestPatientDocumentModel> documentList;

	public RestPatientMedicalUploadModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public RestPatientMedicalUploadModel(Object medUpldId,Object medicationId) {
		super();
		this.medUpldId = (String)medUpldId;
		this.medicationId =(String) medicationId;
		
	}

	

	public String getMedUpldId() {
		return medUpldId;
	}



	public void setMedUpldId(String medUpldId) {
		this.medUpldId = medUpldId;
	}



	public List<RestPatientDocumentModel> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<RestPatientDocumentModel> documentList) {
		this.documentList = documentList;
	}

	public String getMedicationId() {
		return medicationId;
	}

	public void setMedicationId(String medicationId) {
		this.medicationId = medicationId;
	}

	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}	
	
	
	
}
