package nirmalya.aatithya.restmodule.lab.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestStressQuantificationModel {
	private String patientId;
	private String file;
	
	
	public RestStressQuantificationModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RestStressQuantificationModel(Object patientId, Object file) {
		this.patientId = (String) patientId;
		this.file = (String) file;
	}

	

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getFile() {
		return file;
	}

	public void setFile(String file) {
		this.file = file;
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
