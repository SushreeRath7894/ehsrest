package nirmalya.aatithya.restmodule.user.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestDmHighRiskModel {
	private String status;
	private String ehealthId;
	private String patName;
	private String patMob;
	private String email;
	private String screeningDate;
	private String riskCause;
	private String report;
	private String height;
	private String weight;
	private String age;
	private String gender;
	public RestDmHighRiskModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestDmHighRiskModel(Object status, Object ehealthId, Object patName, Object patMob, Object email,
			Object age, Object gender, Object height, Object weight,Object riskCause, Object screeningDate) {
		super();
		this.status = (String)status;
		this.ehealthId = (String)ehealthId;
		this.patName = (String)patName;
		this.patMob = (String)patMob;
		this.email = (String)email;
		this.age = (String)age;
		this.gender = (String)gender;
		this.height = (String)height;
		this.weight = (String)weight;
		this.screeningDate = (String)screeningDate;
		this.riskCause = (String)riskCause;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getEhealthId() {
		return ehealthId;
	}
	public void setEhealthId(String ehealthId) {
		this.ehealthId = ehealthId;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getPatMob() {
		return patMob;
	}
	public void setPatMob(String patMob) {
		this.patMob = patMob;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getScreeningDate() {
		return screeningDate;
	}
	public void setScreeningDate(String screeningDate) {
		this.screeningDate = screeningDate;
	}
	public String getRiskCause() {
		return riskCause;
	}
	public void setRiskCause(String riskCause) {
		this.riskCause = riskCause;
	}
	
	public String getReport() {
		return report;
	}
	public void setReport(String report) {
		this.report = report;
	}
	
	public String getHeight() {
		return height;
	}
	public void setHeight(String height) {
		this.height = height;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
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
