package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class GovtSchemeViewNewModel {

	private String slno;
	private String title;
	private String descr;
	private String elegible;
	private String benefit;
	private String pdf;
	private String img;
	private String type;
	
	
	public GovtSchemeViewNewModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	


	public GovtSchemeViewNewModel(Object slno, Object type, Object title, Object descr, Object elegible, Object benefit, Object pdf,
			Object img) {
		super();
		this.slno = (String) slno;
		this.title = (String)title;
		this.descr = (String)descr;
		this.elegible = (String)elegible;
		this.benefit = (String)benefit;
		this.pdf = (String)pdf;
		this.img = (String)img;
		this.type = (String)type;
	}




	public String getSlno() {
		return slno;
	}




	public void setSlno(String slno) {
		this.slno = slno;
	}




	public String getTitle() {
		return title;
	}




	public void setTitle(String title) {
		this.title = title;
	}




	public String getDescr() {
		return descr;
	}




	public void setDescr(String descr) {
		this.descr = descr;
	}




	public String getElegible() {
		return elegible;
	}




	public void setElegible(String elegible) {
		this.elegible = elegible;
	}




	public String getBenefit() {
		return benefit;
	}




	public void setBenefit(String benefit) {
		this.benefit = benefit;
	}




	public String getPdf() {
		return pdf;
	}




	public void setPdf(String pdf) {
		this.pdf = pdf;
	}




	public String getImg() {
		return img;
	}




	public void setImg(String img) {
		this.img = img;
	}




	public String getType() {
		return type;
	}




	public void setType(String type) {
		this.type = type;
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
