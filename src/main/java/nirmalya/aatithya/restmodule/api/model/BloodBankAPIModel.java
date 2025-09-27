package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class BloodBankAPIModel {
	private String patientId;
	private String patientName;
	private String status;
	private String bookedDate;
	private String patientNote;
	private String bloodBankId;
	private String bloodBankName;
	private String orderId;
	private String bloodGrId;
	private String bloodGrName;

	public BloodBankAPIModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public BloodBankAPIModel(Object patientId, Object patientName, Object status, Object bookedDate, Object patientNote,
			Object bloodBankId, Object bloodBankName, Object orderId, Object bloodGrId,Object bloodGrName) {
		super();
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.status = (String) status;
		this.bookedDate = (String) bookedDate;
		this.patientNote = (String) patientNote;
		this.bloodBankId = (String) bloodBankId;
		this.bloodBankName = (String) bloodBankName;
		this.orderId = (String) orderId;
		this.bloodGrId = (String) bloodGrId;
		this.bloodGrName = (String) bloodGrName;
	}

	public String getBloodGrName() {
		return bloodGrName;
	}

	public void setBloodGrName(String bloodGrName) {
		this.bloodGrName = bloodGrName;
	}

	public String getBloodGrId() {
		return bloodGrId;
	}

	public void setBloodGrId(String bloodGrId) {
		this.bloodGrId = bloodGrId;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBookedDate() {
		return bookedDate;
	}

	public void setBookedDate(String bookedDate) {
		this.bookedDate = bookedDate;
	}

	public String getPatientNote() {
		return patientNote;
	}

	public void setPatientNote(String patientNote) {
		this.patientNote = patientNote;
	}

	public String getBloodBankId() {
		return bloodBankId;
	}

	public void setBloodBankId(String bloodBankId) {
		this.bloodBankId = bloodBankId;
	}

	public String getBloodBankName() {
		return bloodBankName;
	}

	public void setBloodBankName(String bloodBankName) {
		this.bloodBankName = bloodBankName;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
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
