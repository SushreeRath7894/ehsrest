package nirmalya.aatithya.restmodule.vlelab.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestLedgerModel {
	private String patientId;
	private String patientName;
	private String labTechName;
	private String mobNo;
	private String credit;
	private String debit;
	private String payMode;
	private String slNo;
	private String vleId;
	private String transactionId;
	private String transactionType;
	private String transactionDetails;
	private String vleName;
	private String date;
	private String gender;
	private String age;
	private String testName;
	private String packageOrTest;
	
	private Integer slNumber;
	private String orgName;
	
	public RestLedgerModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestLedgerModel(Object patientId, Object patientName, Object labTechName, Object mobNo, Object credit,
			Object debit,Object payMode) {
		super();
		this.patientId = (String)patientId;
		this.patientName = (String)patientName;
		this.labTechName = (String)labTechName;
		this.mobNo = (String)mobNo;
		this.credit = (String)credit;
		this.debit = (String)debit;
		this.payMode = (String)payMode;
	}
	
	public RestLedgerModel(Object patientId, Object mobNo, Object gender, Object age, Object testName,
			Object packageOrTest) {
		super();
		this.patientId = (String)patientId;
		this.mobNo = (String)mobNo;
		this.gender = (String)gender;
		this.age = (String)age;
		this.testName = (String)testName;
		this.packageOrTest = (String)packageOrTest;
	}

	public RestLedgerModel(Object slNo, Object vleId, Object transactionId, Object transactionType,
			Object transactionDetails, Object credit, Object debit, Object date, Object vleName, Object labTechName,
			Object patientName, Object patientId,Object orgName) {
		super();
		this.slNo = (String) slNo;
		this.vleId = (String) vleId;
		this.transactionId = (String) transactionId;
		this.transactionType = (String) transactionType;
		this.transactionDetails = (String) transactionDetails;
		this.credit = (String) credit;
		this.debit = (String) debit;
		this.date = (String) date;
		this.vleName = (String) vleName;
		this.labTechName = (String) labTechName;
		this.patientName = (String) patientName;
		this.patientId = (String) patientId;
		this.orgName = (String) orgName;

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

	public String getLabTechName() {
		return labTechName;
	}
	public void setLabTechName(String labTechName) {
		this.labTechName = labTechName;
	}
	public String getMobNo() {
		return mobNo;
	}
	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}
	public String getCredit() {
		return credit;
	}
	public void setCredit(String credit) {
		this.credit = credit;
	}
	public String getDebit() {
		return debit;
	}
	public void setDebit(String debit) {
		this.debit = debit;
	}
	
	public String getPayMode() {
		return payMode;
	}
	public void setPayMode(String payMode) {
		this.payMode = payMode;
	}
	
	public String getSlNo() {
		return slNo;
	}
	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getTransactionDetails() {
		return transactionDetails;
	}
	public void setTransactionDetails(String transactionDetails) {
		this.transactionDetails = transactionDetails;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	public String getVleName() {
		return vleName;
	}
	public void setVleName(String vleName) {
		this.vleName = vleName;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getPackageOrTest() {
		return packageOrTest;
	}
	public void setPackageOrTest(String packageOrTest) {
		this.packageOrTest = packageOrTest;
	}
	
	public Integer getSlNumber() {
		return slNumber;
	}
	public void setSlNumber(Integer slNumber) {
		this.slNumber = slNumber;
	}
	
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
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
