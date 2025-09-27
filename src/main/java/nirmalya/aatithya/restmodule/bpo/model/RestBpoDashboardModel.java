package nirmalya.aatithya.restmodule.bpo.model;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
public class RestBpoDashboardModel {
	private String status;
	private String gender;
	private String counter;
	private String name;
	private String report;
	
	private String id;
	private String dname;
	private String logo;
	private String image;
	private String distId;
	private String distName;
	private String countryId;
	private String dmName;
	private String requested;
	private String rejected;
	private String confirmed;
	
	private String regdno;
	private String patName;
	private String patMob;
	private String ownName;
	private String ownMob;
	private String riskCause;
	private String callInfo;
	private String revenueid;
	private String date;
	private String time;
	private String remarks;
	private String userId;
	public RestBpoDashboardModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public RestBpoDashboardModel(Object status, Object gender, Object counter, Object name, Object report) {
		super();
		this.status = (String)status;
		this.gender = (String)gender;
		this.counter = (String)counter;
		this.name = (String)name;
		this.report = (String)report;
	}


	public RestBpoDashboardModel(Object id, Object dname, Object logo, Object image, Object distId, Object distName,
			Object countryId, Object dmName, Object requested, Object rejected, Object confirmed) {
		super();
		this.id = (String)id;
		this.dname = (String)dname;
		this.logo = (String)logo;
		this.image = (String)image;
		this.distId = (String)distId;
		this.distName = (String)distName;
		this.countryId = (String)countryId;
		this.dmName = (String)dmName;
		this.requested = (String)requested;
		this.rejected = (String)rejected;
		this.confirmed = (String)confirmed;
	}
	public RestBpoDashboardModel(Object regdno, Object patName, Object patMob, Object ownName, Object ownMob, Object riskCause,
			Object callInfo,Object revenueid,Object date,Object time) {
		super();
		this.regdno = (String)regdno;
		this.patName = (String)patName;
		this.patMob = (String)patMob;
		this.ownName = (String)ownName;
		this.ownMob = (String)ownMob;
		this.riskCause = (String)riskCause;
		this.callInfo = (String)callInfo;
		this.revenueid = (String)revenueid;
		this.date = (String)date;
		this.time = (String)time;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCounter() {
		return counter;
	}
	public void setCounter(String counter) {
		this.counter = counter;
	}
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getReport() {
		return report;
	}


	public void setReport(String report) {
		this.report = report;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getDname() {
		return dname;
	}


	public void setDname(String dname) {
		this.dname = dname;
	}


	public String getLogo() {
		return logo;
	}


	public void setLogo(String logo) {
		this.logo = logo;
	}


	public String getImage() {
		return image;
	}


	public void setImage(String image) {
		this.image = image;
	}


	public String getDistId() {
		return distId;
	}


	public void setDistId(String distId) {
		this.distId = distId;
	}


	public String getDistName() {
		return distName;
	}


	public void setDistName(String distName) {
		this.distName = distName;
	}


	public String getCountryId() {
		return countryId;
	}


	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}


	public String getDmName() {
		return dmName;
	}


	public void setDmName(String dmName) {
		this.dmName = dmName;
	}


	public String getRegdno() {
		return regdno;
	}


	public void setRegdno(String regdno) {
		this.regdno = regdno;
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


	public String getOwnName() {
		return ownName;
	}


	public void setOwnName(String ownName) {
		this.ownName = ownName;
	}


	public String getOwnMob() {
		return ownMob;
	}


	public void setOwnMob(String ownMob) {
		this.ownMob = ownMob;
	}


	public String getRiskCause() {
		return riskCause;
	}


	public void setRiskCause(String riskCause) {
		this.riskCause = riskCause;
	}


	public String getCallInfo() {
		return callInfo;
	}


	public void setCallInfo(String callInfo) {
		this.callInfo = callInfo;
	}


	public String getRevenueid() {
		return revenueid;
	}


	public void setRevenueid(String revenueid) {
		this.revenueid = revenueid;
	}


	public String getDate() {
		return date;
	}


	public void setDate(String date) {
		this.date = date;
	}


	public String getTime() {
		return time;
	}


	public void setTime(String time) {
		this.time = time;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getRequested() {
		return requested;
	}


	public void setRequested(String requested) {
		this.requested = requested;
	}


	public String getRejected() {
		return rejected;
	}


	public void setRejected(String rejected) {
		this.rejected = rejected;
	}


	public String getConfirmed() {
		return confirmed;
	}


	public void setConfirmed(String confirmed) {
		this.confirmed = confirmed;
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
