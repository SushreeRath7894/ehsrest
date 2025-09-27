package nirmalya.aatithya.restmodule.reception.model;

import java.io.IOException;
import java.math.BigInteger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestReceptionDashboardModel {
	private String id;
	private String receptionId;
	private String receptionName;
	private String patientId;
	private String patientName;
	private String doctorId;
	private String docName;
	private String speciality;
	private String avadocName;
	private String slottime;
	private String slotfrm;
	private String startDt;
	private String status;
	private String notes;
	
	public BigInteger todayAppointment;
	public BigInteger noAppointmentCancel;
	public String noHospital;
	public String patientAdmsn;
	public String avlblDctr;
	public String avlblSlot;
	public String testReport;
	
	public RestReceptionDashboardModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RestReceptionDashboardModel(Object id, Object receptionId, Object receptionName, Object patientId,
			Object patientName, Object doctorId, Object docName, Object speciality, Object avadocName, Object startDt,Object slottime,
			Object slotfrm,  Object status) {
		super();
		this.id = (String) id;
		this.receptionId = (String) receptionId;
		this.receptionName = (String) receptionName;
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.doctorId = (String) doctorId;
		this.docName = (String) docName;
		this.speciality = (String) speciality;
		this.avadocName = (String) avadocName;
		this.startDt = (String) startDt;
		this.slottime = (String) slottime;
		this.slotfrm = (String) slotfrm;
		this.status = (String) status;
	}

	public RestReceptionDashboardModel(Object id,Object patientId,Object patientName,Object docName, Object speciality,Object startDt,Object slottime,
			Object slotfrm,  Object status) {
		super();
		this.id = (String) id;
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.docName = (String) docName;
		this.speciality = (String) speciality;
		this.startDt = (String) startDt;
		this.slottime = (String) slottime;
		this.slotfrm = (String) slotfrm;
		this.status = (String) status;
	}
	
	public RestReceptionDashboardModel(Object id,Object patientName, Object docName,Object slottime,Object notes) {
		super();
		this.id = (String) id;
		this.patientName = (String) patientName;
		this.docName = (String) docName;
		this.slottime = (String) slottime;
		this.notes = (String) notes;
	}
	
	public RestReceptionDashboardModel(Object todayAppointment, Object noAppointmentCancel, Object noHospital,
			Object patientAdmsn, Object avlblDctr, Object avlblSlot, Object testReport) {
		super();
		this.todayAppointment = (BigInteger) todayAppointment;
		this.noAppointmentCancel = (BigInteger) noAppointmentCancel;
		this.noHospital = (String) noHospital;
		this.patientAdmsn = (String) patientAdmsn;
		this.avlblDctr = (String) avlblDctr;
		this.avlblSlot = (String) avlblSlot;
		this.testReport = (String) testReport;
	}
	
	public String getReceptionId() {
		return receptionId;
	}

	public void setReceptionId(String receptionId) {
		this.receptionId = receptionId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getReceptionName() {
		return receptionName;
	}

	public void setReceptionName(String receptionName) {
		this.receptionName = receptionName;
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

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}

	public String getAvadocName() {
		return avadocName;
	}

	public void setAvadocName(String avadocName) {
		this.avadocName = avadocName;
	}

	public String getSlottime() {
		return slottime;
	}

	public void setSlottime(String slottime) {
		this.slottime = slottime;
	}

	public String getSlotfrm() {
		return slotfrm;
	}

	public void setSlotfrm(String slotfrm) {
		this.slotfrm = slotfrm;
	}

	public String getStartDt() {
		return startDt;
	}

	public void setStartDt(String startDt) {
		this.startDt = startDt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	public BigInteger getTodayAppointment() {
		return todayAppointment;
	}

	public void setTodayAppointment(BigInteger todayAppointment) {
		this.todayAppointment = todayAppointment;
	}

	public BigInteger getNoAppointmentCancel() {
		return noAppointmentCancel;
	}

	public void setNoAppointmentCancel(BigInteger noAppointmentCancel) {
		this.noAppointmentCancel = noAppointmentCancel;
	}

	public String getNoHospital() {
		return noHospital;
	}

	public void setNoHospital(String noHospital) {
		this.noHospital = noHospital;
	}

	public String getPatientAdmsn() {
		return patientAdmsn;
	}

	public void setPatientAdmsn(String patientAdmsn) {
		this.patientAdmsn = patientAdmsn;
	}

	public String getAvlblDctr() {
		return avlblDctr;
	}

	public void setAvlblDctr(String avlblDctr) {
		this.avlblDctr = avlblDctr;
	}

	public String getAvlblSlot() {
		return avlblSlot;
	}

	public void setAvlblSlot(String avlblSlot) {
		this.avlblSlot = avlblSlot;
	}

	public String getTestReport() {
		return testReport;
	}

	public void setTestReport(String testReport) {
		this.testReport = testReport;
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
