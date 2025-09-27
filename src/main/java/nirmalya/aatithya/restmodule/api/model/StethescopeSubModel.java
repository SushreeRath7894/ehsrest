package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class StethescopeSubModel {

	private String aortic;
	private String pulmonic;
	private String tricuspid;
	private String mitral;
	public String getAortic() {
		return aortic;
	}
	public void setAortic(String aortic) {
		this.aortic = aortic;
	}
	public String getPulmonic() {
		return pulmonic;
	}
	public void setPulmonic(String pulmonic) {
		this.pulmonic = pulmonic;
	}
	public String getTricuspid() {
		return tricuspid;
	}
	public void setTricuspid(String tricuspid) {
		this.tricuspid = tricuspid;
	}
	public String getMitral() {
		return mitral;
	}
	public void setMitral(String mitral) {
		this.mitral = mitral;
	}
	
	public StethescopeSubModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StethescopeSubModel(Object aortic, Object pulmonic, Object tricuspid, Object mitral) {
		super();
		this.aortic = (String) aortic;
		this.pulmonic = (String) pulmonic;
		this.tricuspid = (String) tricuspid;
		this.mitral = (String) mitral;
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
