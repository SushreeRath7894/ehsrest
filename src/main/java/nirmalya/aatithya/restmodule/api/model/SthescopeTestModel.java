package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SthescopeTestModel {

	private String request_id;
	private StethescopeSubModel data;
	
	public SthescopeTestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getRequest_id() {
		return request_id;
	}

	public void setRequest_id(String request_id) {
		this.request_id = request_id;
	}

	

	public StethescopeSubModel getData() {
		return data;
	}

	public void setData(StethescopeSubModel data) {
		this.data = data;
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
