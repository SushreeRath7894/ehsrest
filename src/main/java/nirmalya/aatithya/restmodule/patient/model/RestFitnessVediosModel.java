package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestFitnessVediosModel {
	private String id;
	private String title;
	private String vediourl;
	
	public RestFitnessVediosModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestFitnessVediosModel(Object id, Object title, Object vediourl) {
		super();
		this.id = (String) id;
		this.title = (String) title;
		this.vediourl = (String) vediourl;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getVediourl() {
		return vediourl;
	}

	public void setVediourl(String vediourl) {
		this.vediourl = vediourl;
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
