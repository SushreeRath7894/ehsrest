package nirmalya.aatithya.restmodule.ehsadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestEquipmentConfigurationModel {
	public String equipmentId;
	public String testId;
	public String testName;
	public String genericTestName;
	public String vendorId;
	public String vendorName;
	public String vendorDesc;
	public String vleId;
	public String schemeid;
	public String packageId;
	public RestEquipmentConfigurationModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestEquipmentConfigurationModel(Object equipmentId, Object testId, Object testName, Object genericTestName,
			Object vendorId, Object vendorName, Object vendorDesc) {
		super();
		this.equipmentId = (String)equipmentId;
		this.testId = (String)testId;
		this.testName = (String)testName;
		this.genericTestName = (String)genericTestName;
		this.vendorId = (String)vendorId;
		this.vendorName = (String)vendorName;
		this.vendorDesc = (String)vendorDesc;
	}
	
	public RestEquipmentConfigurationModel(Object vleId, Object schemeid, Object packageId, Object vendorId) {
		super();
		this.vleId = (String)vleId;
		this.schemeid = (String)schemeid;
		this.packageId = (String)packageId;
		this.vendorId = (String)vendorId;
	}
	
	
	
	public RestEquipmentConfigurationModel(Object testId, Object testName,Object genericTestName) {
		super();
		this.testId = (String)testId;
		this.testName = (String)testName;
		this.genericTestName = (String)genericTestName;
		
	}
	public String getEquipmentId() {
		return equipmentId;
	}
	public void setEquipmentId(String equipmentId) {
		this.equipmentId = equipmentId;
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
	public String getGenericTestName() {
		return genericTestName;
	}
	public void setGenericTestName(String genericTestName) {
		this.genericTestName = genericTestName;
	}
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorDesc() {
		return vendorDesc;
	}
	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}
	
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getSchemeid() {
		return schemeid;
	}
	public void setSchemeid(String schemeid) {
		this.schemeid = schemeid;
	}
	public String getPackageId() {
		return packageId;
	}
	public void setPackageId(String packageId) {
		this.packageId = packageId;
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
