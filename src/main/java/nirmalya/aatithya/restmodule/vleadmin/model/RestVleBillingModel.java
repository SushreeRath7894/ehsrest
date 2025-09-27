package nirmalya.aatithya.restmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestVleBillingModel {
	 private String amount;
     private String schemeId;
     
     
	public RestVleBillingModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public RestVleBillingModel(Object amount, Object schemeId) {
		super();
		this.amount = (String)amount;
		this.schemeId = (String)schemeId;
	}


	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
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
