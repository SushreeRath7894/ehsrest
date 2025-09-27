package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VataNadiSignalModel {
	private String vataNadiSignal;

	
	
	public VataNadiSignalModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public String getVataNadiSignal() {
		return vataNadiSignal;
	}



	public void setVataNadiSignal(String vataNadiSignal) {
		this.vataNadiSignal = vataNadiSignal;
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
