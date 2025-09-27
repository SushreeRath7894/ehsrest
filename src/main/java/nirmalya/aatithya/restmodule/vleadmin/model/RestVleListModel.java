package nirmalya.aatithya.restmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestVleListModel {
	private String vleId;
	private String vleName;
	private String address;
	private String gender;
	private String country;
	private String state;
	private String dist;
	private String countryId;
	private String stateId;
	private String distId;
	private String status;
	private String attachment;
	private String id;
	private String date;
	private String equipmentId;
	private String minDepositBalance;
	
	public RestVleListModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public RestVleListModel(Object vleId, Object vleName, Object address, Object gender, Object country, Object state,
			Object dist, Object countryId, Object stateId, Object distId, Object status, Object attachment,Object equipmentId
			,Object minDepositBalance) {
		super();
		this.vleId = (String) vleId;
		this.vleName = (String) vleName;
		this.address = (String) address;
		this.gender = (String) gender;
		this.country = (String) country;
		this.state = (String) state;
		this.dist = (String) dist;
		this.countryId = (String) countryId;
		this.stateId = (String) stateId;
		this.distId = (String) distId;
		this.status = (String) status;
		this.attachment = (String) attachment;
		this.equipmentId = (String) equipmentId;
		this.minDepositBalance = (String) minDepositBalance;
	}
	
	public RestVleListModel(Object vleId, Object vleName, Object address, Object gender, Object country, Object state,
			Object dist, Object countryId, Object stateId, Object distId, Object status, Object attachment) {
		super();
		this.vleId = (String) vleId;
		this.vleName = (String) vleName;
		this.address = (String) address;
		this.gender = (String) gender;
		this.country = (String) country;
		this.state = (String) state;
		this.dist = (String) dist;
		this.countryId = (String) countryId;
		this.stateId = (String) stateId;
		this.distId = (String) distId;
		this.status = (String) status;
		this.attachment = (String) attachment;
	}
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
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
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getDist() {
		return dist;
	}
	public void setDist(String dist) {
		this.dist = dist;
	}
	public String getCountryId() {
		return countryId;
	}
	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}
	public String getStateId() {
		return stateId;
	}
	public void setStateId(String stateId) {
		this.stateId = stateId;
	}
	public String getDistId() {
		return distId;
	}
	public void setDistId(String distId) {
		this.distId = distId;
	}
	
	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getEquipmentId() {
		return equipmentId;
	}

	public void setEquipmentId(String equipmentId) {
		this.equipmentId = equipmentId;
	}

	public String getMinDepositBalance() {
		return minDepositBalance;
	}

	public void setMinDepositBalance(String minDepositBalance) {
		this.minDepositBalance = minDepositBalance;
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
