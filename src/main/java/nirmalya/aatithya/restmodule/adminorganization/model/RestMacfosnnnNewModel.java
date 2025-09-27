package nirmalya.aatithya.restmodule.adminorganization.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestMacfosnnnNewModel {
	 private String schemeId;
     private String schemeName;
     private String schemeType;
     private String fromDate;
     private String toDate;
     private String price;
     private String discountPrice;
     private String couponcode;
     private String status;
     private String address;
     private Integer country;
     private String countrySid;
     private Integer state;
     private String stateSid;
     private Integer dist;
     private String distId;
     private String pin;
     private String location;
     
	public RestMacfosnnnNewModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestMacfosnnnNewModel(Object schemeId, Object schemeName, Object schemeType, Object fromDate, Object toDate,
			Object price, Object discountPrice, Object couponcode, Object status, Object address, Object country,
			Object countrySid, Object state, Object stateSid, Object dist, Object distId, Object pin, Object location) {
		super();
		this.schemeId = (String)schemeId;
		this.schemeName = (String)schemeName;
		this.schemeType = (String)schemeType;
		this.fromDate = (String)fromDate;
		this.toDate =(String) toDate;
		this.price = (String)price;
		this.discountPrice = (String)discountPrice;
		this.couponcode =(String) couponcode;
		this.status =(String) status;
		this.address =(String) address;
		this.country = (Integer)country;
		this.countrySid =(String) countrySid;
		this.state = (Integer)state;
		this.stateSid = (String)stateSid;
		this.dist =(Integer) dist;
		this.distId = (String)distId;
		this.pin =(String) pin;
		this.location = (String)location;
	}
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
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
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getDiscountPrice() {
		return discountPrice;
	}
	public void setDiscountPrice(String discountPrice) {
		this.discountPrice = discountPrice;
	}
	public String getCouponcode() {
		return couponcode;
	}
	public void setCouponcode(String couponcode) {
		this.couponcode = couponcode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getCountrySid() {
		return countrySid;
	}
	
	public String getStateSid() {
		return stateSid;
	}
	public void setStateSid(String stateSid) {
		this.stateSid = stateSid;
	}

	public void setDistId(String distId) {
		this.distId = distId;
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
	public Integer getCountry() {
		return country;
	}
	public void setCountry(Integer country) {
		this.country = country;
	}
	public Integer getState() {
		return state;
	}
	public void setState(Integer state) {
		this.state = state;
	}
	public void setCountrySid(String countrySid) {
		this.countrySid = countrySid;
	}
	public void setDist(Integer dist) {
		this.dist = dist;
	}
	public Integer getDist() {
		return dist;
	}
	public String getDistId() {
		return distId;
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
