package nirmalya.aatithya.restmodule.common.utils;

import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;
import nirmalya.aatithya.restmodule.patient.model.RestInsuranceDocumentModel;

public class GenerateInsuranceParameter {
public static String getdInsuranceDataUpload(InsuranceRestModel req) {
		
		String s = "";
		String document = "";
		
		
		  for (RestInsuranceDocumentModel a : req.getDocumentList()) {
			 
			  document = document +  "(\'" + req.getPatientId()+ "\',\'" + a.getDocumnentName() + "\',\'" +
			  a.getFileName() + "\'),"; 
			  } 
		  document = document.substring(0, document.length() - 1);

			s = s + "" + document + ",";

			if (s != "") {
				s = s.substring(0, s.length() - 1);

			}

			System.out.println("Generate Parameter"+s);

			return s;
		}
}
