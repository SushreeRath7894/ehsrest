package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestPatientBloodBankModel {
	private String id;
	private String name;
	private String patientId;
	private String date;
	private String note;
	private String bloodId;
	private String bloodNote;
	private String status;
	private String orderId;
	private String bloodGroupName;
	

	public RestPatientBloodBankModel(Object name, Object id) {
		// TODO Auto-generated constructor stub
		this.name = (String)name;
		this.id = (String)id;
	}
	
	public RestPatientBloodBankModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RestPatientBloodBankModel(Object name, Object note, Object bloodNote, Object date, Object status) {
		// TODO Auto-generated constructor stub
		this.name = (String)name;
		this.note = (String)note;
		this.bloodNote = (String)bloodNote;
		this.date = (String)date;
		this.status = (String)status;
	}
	public RestPatientBloodBankModel(Object date, Object patientId, Object name, Object bloodGroupName, Object status, Object orderId, 
			Object note, String bloodNote) {
		// TODO Auto-generated constructor stub
		this.date = (String)date;
		this.patientId = (String)patientId;
		this.name = (String)name;
		this.bloodGroupName = (String)bloodGroupName;
		this.status = (String)status;
		this.orderId = (String)orderId;
		this.note = (String)note;
		this.bloodNote = (String)bloodNote;
	}
	
	private String regdCount;
	private String reqCount;
	private String approveCount;
	private String pendingCount;
	private String completeCount;
	private String donateCount;
	private String availableCount;
	private String wastedCount;
	
	public RestPatientBloodBankModel(Object regdCount, Object reqCount, Object approveCount, Object pendingCount, Object completeCount,
			Object donateCount, Object availableCount, Object wastedCount) {
		// TODO Auto-generated constructor stub
		this.regdCount = (String)regdCount;
		this.reqCount = (String)reqCount;
		this.approveCount = (String)approveCount;
		this.pendingCount = (String)pendingCount;
		this.completeCount = (String)completeCount;
		this.donateCount = (String)donateCount;
		this.availableCount = (String)availableCount;
		this.wastedCount = (String)wastedCount;
	}
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getBloodGroupName() {
		return bloodGroupName;
	}

	public void setBloodGroupName(String bloodGroupName) {
		this.bloodGroupName = bloodGroupName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBloodNote() {
		return bloodNote;
	}

	public void setBloodNote(String bloodNote) {
		this.bloodNote = bloodNote;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getBloodId() {
		return bloodId;
	}

	public void setBloodId(String bloodId) {
		this.bloodId = bloodId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRegdCount() {
		return regdCount;
	}

	public void setRegdCount(String regdCount) {
		this.regdCount = regdCount;
	}

	public String getReqCount() {
		return reqCount;
	}

	public void setReqCount(String reqCount) {
		this.reqCount = reqCount;
	}

	public String getApproveCount() {
		return approveCount;
	}

	public void setApproveCount(String approveCount) {
		this.approveCount = approveCount;
	}

	public String getPendingCount() {
		return pendingCount;
	}

	public void setPendingCount(String pendingCount) {
		this.pendingCount = pendingCount;
	}

	public String getCompleteCount() {
		return completeCount;
	}

	public void setCompleteCount(String completeCount) {
		this.completeCount = completeCount;
	}

	public String getDonateCount() {
		return donateCount;
	}

	public void setDonateCount(String donateCount) {
		this.donateCount = donateCount;
	}

	public String getAvailableCount() {
		return availableCount;
	}

	public void setAvailableCount(String availableCount) {
		this.availableCount = availableCount;
	}

	public String getWastedCount() {
		return wastedCount;
	}

	public void setWastedCount(String wastedCount) {
		this.wastedCount = wastedCount;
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
