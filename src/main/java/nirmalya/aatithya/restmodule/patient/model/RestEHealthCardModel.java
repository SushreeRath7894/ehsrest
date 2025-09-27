package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestEHealthCardModel {

	private String eHealthCardNo;
	private String cardHldrName;
	private String date;
	private String profileImg;
	private String qrCode;
	private String stateName;
	private String abhaHealthId;
	private String gender;
	private String dob;
	private String mobile;
	private String patientId;
	private String countryName;
	private String distName;
	public RestEHealthCardModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RestEHealthCardModel(Object eHealthCardNo, Object cardHldrName, Object date, Object profileImg,
			Object qrCode,Object gender,Object stateName,Object abhaHealthId,Object dob,Object mobile,Object patientId) {
		super();
		this.eHealthCardNo = (String) eHealthCardNo;
		this.cardHldrName = (String) cardHldrName;
		this.date = (String) date;
		this.profileImg = (String) profileImg;
		this.qrCode = (String) qrCode;
		this.gender = (String) gender;
		this.stateName = (String) stateName;
		this.abhaHealthId = (String) abhaHealthId;
		this.dob = (String) dob;
		this.mobile = (String) mobile;
		this.patientId = (String) patientId;
	}
	public RestEHealthCardModel(Object eHealthCardNo, Object cardHldrName, Object date, Object profileImg,
			Object qrCode,Object gender,Object stateName,Object abhaHealthId,Object dob,Object mobile,
			Object patientId, Object countryName, Object distName ) {
		super();
		this.eHealthCardNo = (String) eHealthCardNo;
		this.cardHldrName = (String) cardHldrName;
		this.date = (String) date;
		this.profileImg = (String) profileImg;
		this.qrCode = (String) qrCode;
		this.gender = (String) gender;
		this.stateName = (String) stateName;
		this.abhaHealthId = (String) abhaHealthId;
		this.dob = (String) dob;
		this.mobile = (String) mobile;
		this.patientId = (String) patientId;
		this.countryName = (String) countryName;
		this.distName = (String) distName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String geteHealthCardNo() {
		return eHealthCardNo;
	}

	public void seteHealthCardNo(String eHealthCardNo) {
		this.eHealthCardNo = eHealthCardNo;
	}

	public String getCardHldrName() {
		return cardHldrName;
	}

	public void setCardHldrName(String cardHldrName) {
		this.cardHldrName = cardHldrName;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getProfileImg() {
		return profileImg;
	}

	public void setProfileImg(String profileImg) {
		this.profileImg = profileImg;
	}

	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}



	public String getAbhaHealthId() {
		return abhaHealthId;
	}

	public void setAbhaHealthId(String abhaHealthId) {
		this.abhaHealthId = abhaHealthId;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mob) {
		this.mobile = mob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getDistName() {
		return distName;
	}

	public void setDistName(String distName) {
		this.distName = distName;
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
