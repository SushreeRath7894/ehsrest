package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aatithya.restmodule.common.utils.DropDownModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestTestListModel;

public class VleTestAPIModel {

	private String vleId;
	private String patientId;
	private String testId;
	private String testName;
	private String status;
	private String venderId;
	private String venderName;
	
	private String patientName;
	private String gender;
	private String regDate;
	private String enterdby;
	private String mob;
	private String date;
	private String age;
	private String email;
	private String title;
	private String fName;
	private String lName;
	
	private String type;
	private String time;
	
	private String height;
	private String weight;
	private String dob;
	
	private List<RestVenderApiTestModel> getvendertestLists;
	
	
	public VleTestAPIModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VleTestAPIModel(Object vleId, Object patientId, Object testId, Object testName, Object status,
			Object venderId, Object venderName,Object type) {
		super();
		this.vleId = (String) vleId;
		this.patientId = (String) patientId;
		this.testId = (String) testId;
		this.testName = (String) testName;
		this.status = (String) status;
		this.venderId = (String) venderId;
		this.venderName = (String) venderName;
		this.type = (String) type;
	}
	
	
	public VleTestAPIModel(Object vleId, Object patientId,Object patientName, Object gender,
			Object regDate, Object enterdby, Object mob,Object date,Object age,Object email,Object title,
			Object fName,Object lName) {
		super();
		this.vleId = (String) vleId;
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.gender = (String) gender;
		this.regDate = (String) regDate;
		this.enterdby = (String) enterdby;
		this.mob = (String) mob;
		this.date = (String) date;
		this.age = (String) age;
		this.email = (String) email;
		this.title = (String) title;
		this.fName = (String) fName;
		this.lName = (String) lName;
	}

	public VleTestAPIModel(Object testName) {
		super();
		
		this.testName = (String) testName;
	}


	public String getVleId() {
		return vleId;
	}
	public void setVleId(String vleId) {
		this.vleId = vleId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getVenderId() {
		return venderId;
	}
	public void setVenderId(String venderId) {
		this.venderId = venderId;
	}
	public String getVenderName() {
		return venderName;
	}
	public void setVenderName(String venderName) {
		this.venderName = venderName;
	}

	public List<RestVenderApiTestModel> getGetvendertestLists() {
		return getvendertestLists;
	}


	public void setGetvendertestLists(List<RestVenderApiTestModel> getvendertestLists) {
		this.getvendertestLists = getvendertestLists;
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


	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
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

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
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
