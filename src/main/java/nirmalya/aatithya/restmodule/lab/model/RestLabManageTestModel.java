package nirmalya.aatithya.restmodule.lab.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;


public class RestLabManageTestModel {
	public String testId;
	public String testName;
	public String packagelist;
	public String packagePrice;
	public String testPrice;
	public String testDiscount;
	public String labId;
	public String groupName;
	public String testDiscounts;
	public String packageId;
	public String userName;
	public String healthDate;
	public String healthTime;
	public String healthAddress;
	public String packagelistId;
	
	private List<RestLabManageListModel> packageLists;
	public RestLabManageTestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestLabManageTestModel(Object testId, Object testName, Object packagelist, Object packagePrice, Object testPrice,
			Object testDiscount,Object groupName,Object testDiscounts,Object packageId,Object userName,Object healthDate,
			Object healthTime,Object healthAddress,Object packagelistId) {
		super();
		this.testId = (String)testId;
		this.testName = (String)testName;
		this.packagelist = (String)packagelist;
		this.packagePrice = (String)packagePrice;
		this.testPrice = (String)testPrice;
		this.testDiscount = (String)testDiscount;
		this.groupName = (String)groupName;
		this.testDiscounts = (String)testDiscounts;
		this.packageId = (String)packageId;
		this.userName = (String)userName;
		this.healthDate = (String)healthDate;
		this.healthTime = (String)healthTime;
		this.healthAddress = (String)healthAddress;
		this.packagelistId = (String)packagelistId;
	}
	
	
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getPackagelist() {
		return packagelist;
	}
	public void setPackagelist(String packagelist) {
		this.packagelist = packagelist;
	}
	public String getPackagePrice() {
		return packagePrice;
	}
	public void setPackagePrice(String packagePrice) {
		this.packagePrice = packagePrice;
	}
	public String getTestPrice() {
		return testPrice;
	}
	public void setTestPrice(String testPrice) {
		this.testPrice = testPrice;
	}
	public String getTestDiscount() {
		return testDiscount;
	}
	public void setTestDiscount(String testDiscount) {
		this.testDiscount = testDiscount;
	}
	public String getLabId() {
		return labId;
	}
	public void setLabId(String labId) {
		this.labId = labId;
	}
	
	
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getTestDiscounts() {
		return testDiscounts;
	}
	public void setTestDiscounts(String testDiscounts) {
		this.testDiscounts = testDiscounts;
	}
	
	
	public List<RestLabManageListModel> getPackageLists() {
		return packageLists;
	}
	public void setPackageLists(List<RestLabManageListModel> packageLists) {
		this.packageLists = packageLists;
	}
	
	
	public String getPackageId() {
		return packageId;
	}
	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	public String getHealthDate() {
		return healthDate;
	}
	public void setHealthDate(String healthDate) {
		this.healthDate = healthDate;
	}
	public String getHealthTime() {
		return healthTime;
	}
	public void setHealthTime(String healthTime) {
		this.healthTime = healthTime;
	}
	public String getHealthAddress() {
		return healthAddress;
	}
	public void setHealthAddress(String healthAddress) {
		this.healthAddress = healthAddress;
	}
	
	
	public String getPackagelistId() {
		return packagelistId;
	}
	public void setPackagelistId(String packagelistId) {
		this.packagelistId = packagelistId;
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
