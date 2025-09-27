package nirmalya.aatithya.restmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestManageTestModel {
	public String testId;
	public String schemeName;
	public String schemeType;
	public String schemePrice;
	public String testDiscount;
	public String countrys;
	public String states;
	public String districts;
	public String citys;
	public String vleName;
	public String address;
	public String groupName;
	public String testName;
	public String groupPrice;
	public String type;
	public RestManageTestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestManageTestModel(Object testId, Object schemeName, Object schemeType, Object schemePrice,
			Object testDiscount, Object countrys, Object states, Object districts, Object citys, Object vleName,
			Object address) {
		super();
		this.testId = (String)testId;
		this.schemeName = (String)schemeName;
		this.schemeType = (String)schemeType;
		this.schemePrice = (String)schemePrice;
		this.testDiscount = (String)testDiscount;
		this.countrys = (String)countrys;
		this.states = (String)states;
		this.districts = (String)districts;
		this.citys = (String)citys;
		this.vleName = (String)vleName;
		this.address = (String)address;
	}
	
	
	public RestManageTestModel(Object groupName, Object testName, Object groupPrice, Object type) {
		super();
		this.groupName = (String)groupName;
		this.testName = (String)testName;
		this.groupPrice = (String)groupPrice;
		this.type = (String)type;
		
	}
	
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getSchemeName() {
		return schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}
	public String getSchemeType() {
		return schemeType;
	}
	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}
	public String getSchemePrice() {
		return schemePrice;
	}
	public void setSchemePrice(String schemePrice) {
		this.schemePrice = schemePrice;
	}
	public String getTestDiscount() {
		return testDiscount;
	}
	public void setTestDiscount(String testDiscount) {
		this.testDiscount = testDiscount;
	}
	public String getCountrys() {
		return countrys;
	}
	public void setCountrys(String countrys) {
		this.countrys = countrys;
	}
	public String getStates() {
		return states;
	}
	public void setStates(String states) {
		this.states = states;
	}
	public String getDistricts() {
		return districts;
	}
	public void setDistricts(String districts) {
		this.districts = districts;
	}
	public String getCitys() {
		return citys;
	}
	public void setCitys(String citys) {
		this.citys = citys;
	}
	public String getVleName() {
		return vleName;
	}
	public void setVleName(String vleName) {
		this.vleName = vleName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getGroupPrice() {
		return groupPrice;
	}
	public void setGroupPrice(String groupPrice) {
		this.groupPrice = groupPrice;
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
