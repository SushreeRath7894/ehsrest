package nirmalya.aatithya.restmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestSchemeToVleAssignModel {
	private String assignId;
	private String country;
	private Integer countryId;
	private String state;
	private String dist;
	private Integer stateId;
	private Integer distId;
	private String city;
	private Integer cityId;
	private String pin;
	private String location;
	private String vleId;
	private String schemeId;
	public RestSchemeToVleAssignModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestSchemeToVleAssignModel(Object assignId,Object vleId,
			Object schemeId, Object country, Object countryId, Object state, Object dist,
			Object stateId, Object distId, Object city, Object cityId, Object pin, Object location) {
		super();
		this.assignId = (String)assignId;
		this.country = (String)country;
		this.countryId = (Integer)countryId;
		this.state = (String)state;
		this.dist = (String)dist;
		this.stateId = (Integer)stateId;
		this.distId = (Integer)distId;
		this.city = (String)city;
		this.cityId = (Integer)cityId;
		this.pin = (String)pin;
		this.location = (String)location;
		this.vleId = (String)vleId;
		this.schemeId = (String)schemeId;
	}
	public String getAssignId() {
		return assignId;
	}
	public void setAssignId(String assignId) {
		this.assignId = assignId;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public Integer getCountryId() {
		return countryId;
	}
	public void setCountryId(Integer countryId) {
		this.countryId = countryId;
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
	public Integer getStateId() {
		return stateId;
	}
	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}
	public Integer getDistId() {
		return distId;
	}
	public void setDistId(Integer distId) {
		this.distId = distId;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Integer getCityId() {
		return cityId;
	}
	public void setCityId(Integer cityId) {
		this.cityId = cityId;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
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
