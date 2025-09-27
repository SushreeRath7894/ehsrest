package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PittaNadiSignalModel {
	private String pitta;

	public PittaNadiSignalModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getPitta() {
		return pitta;
	}

	public void setPitta(String pitta) {
		this.pitta = pitta;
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
