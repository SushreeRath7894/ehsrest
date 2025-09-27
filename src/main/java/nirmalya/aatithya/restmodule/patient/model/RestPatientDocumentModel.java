package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestPatientDocumentModel {
	private String documnentName;
	private String fileName;
	private String medUpldId;
	private String medicationId;
	private List<String> documentFile = new ArrayList<String>();
	private String action;
	private String imageNameEdit;
	public RestPatientDocumentModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestPatientDocumentModel(Object documnentName, Object fileName, Object medUpldId,Object medicationId) {
		super();
		this.documnentName = (String)documnentName;
		this.fileName = (String)fileName;
		this.medUpldId = (String)medUpldId;
		this.medicationId = (String)medicationId;
	}
	public String getDocumnentName() {
		return documnentName;
	}
	public void setDocumnentName(String documnentName) {
		this.documnentName = documnentName;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getMedUpldId() {
		return medUpldId;
	}
	public void setMedUpldId(String medUpldId) {
		this.medUpldId = medUpldId;
	}
	public List<String> getDocumentFile() {
		return documentFile;
	}
	public void setDocumentFile(List<String> documentFile) {
		this.documentFile = documentFile;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getImageNameEdit() {
		return imageNameEdit;
	}
	public void setImageNameEdit(String imageNameEdit) {
		this.imageNameEdit = imageNameEdit;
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
