package nirmalya.aatithya.restmodule.vlelab.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestVleTestBookingModel {
	
	private String bookingId;
	private String patientId;
	private String patientName;
	private String formDate;
	private String fromTime;
	private String healthAddress;
	private String dtofbirth;
	
	private String gender;
	private String regDate;
	private String enterdby;
	private String mob;
	

	private String packageId;
	private String packageName;
	private String genericTestName;
	private String ehsTestName;
	private String price;
	private String vleid;
	
	private String testId;
	private String groupName;
	private String testName;
	private String testPrice;
	
	private String packageTestWise;

	private List<RestPackageListModel> packageList;
	
	private List<RestPackageListModel> testlist;
	
	private List<RestPackageListModel> packagetestlist;
	
	public RestVleTestBookingModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RestVleTestBookingModel(Object patientId, Object patientName, Object gender, Object regDate,
			Object enterdby, Object mob) {
		super();
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.gender = (String) gender;
		this.regDate = (String) regDate;
		this.enterdby = (String) enterdby;
		this.mob = (String) mob;
	}
	
	public RestVleTestBookingModel(Object packageId, Object packageName, Object genericTestName, Object ehsTestName,
			Object price, Object vleid,Object mob) {
		super();
		this.packageId = (String) packageId;
		this.packageName = (String) packageName;
		this.genericTestName = (String) genericTestName;
		this.ehsTestName = (String) ehsTestName;
		this.price = (String) price;
		this.vleid = (String) vleid;
		this.mob = (String) mob;
	}

	public RestVleTestBookingModel(Object testId, Object testName, Object groupName,
			Object testPrice) {
		super();
		this.testId = (String) testId;
		this.groupName = (String) groupName;
		this.testName = (String) testName;
		this.testPrice = (String) testPrice;
		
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
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getRegDate() {
		return regDate;
	}
	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}
	public String getEnterdby() {
		return enterdby;
	}
	public void setEnterdby(String enterdby) {
		this.enterdby = enterdby;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	
	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getGenericTestName() {
		return genericTestName;
	}

	public void setGenericTestName(String genericTestName) {
		this.genericTestName = genericTestName;
	}

	public String getEhsTestName() {
		return ehsTestName;
	}

	public void setEhsTestName(String ehsTestName) {
		this.ehsTestName = ehsTestName;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	

	public String getVleid() {
		return vleid;
	}

	public void setVleid(String vleid) {
		this.vleid = vleid;
	}

	public String getTestId() {
		return testId;
	}

	public void setTestId(String testId) {
		this.testId = testId;
	}


	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestPrice() {
		return testPrice;
	}

	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}

	public String getPackageTestWise() {
		return packageTestWise;
	}

	public void setPackageTestWise(String packageTestWise) {
		this.packageTestWise = packageTestWise;
	}


	public String getFormDate() {
		return formDate;
	}

	public void setFormDate(String formDate) {
		this.formDate = formDate;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getHealthAddress() {
		return healthAddress;
	}

	public void setHealthAddress(String healthAddress) {
		this.healthAddress = healthAddress;
	}

	public List<RestPackageListModel> getPackageList() {
		return packageList;
	}

	public void setPackageList(List<RestPackageListModel> packageList) {
		this.packageList = packageList;
	}

	public List<RestPackageListModel> getTestlist() {
		return testlist;
	}

	public void setTestlist(List<RestPackageListModel> testlist) {
		this.testlist = testlist;
	}

	public List<RestPackageListModel> getPackagetestlist() {
		return packagetestlist;
	}

	public void setPackagetestlist(List<RestPackageListModel> packagetestlist) {
		this.packagetestlist = packagetestlist;
	}

	public String getDtofbirth() {
		return dtofbirth;
	}

	public void setDtofbirth(String dtofbirth) {
		this.dtofbirth = dtofbirth;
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
