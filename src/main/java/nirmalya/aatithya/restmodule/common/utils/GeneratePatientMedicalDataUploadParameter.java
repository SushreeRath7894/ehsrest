package nirmalya.aatithya.restmodule.common.utils;


import nirmalya.aatithya.restmodule.patient.model.RestPatientDocumentModel;
import nirmalya.aatithya.restmodule.patient.model.RestPatientMedicalUploadModel;


public class GeneratePatientMedicalDataUploadParameter {
	public static String getpatientDataUpload(RestPatientMedicalUploadModel patient) {
		
		String s = "";
		String document = "";
		
		
		  for (RestPatientDocumentModel a : patient.getDocumentList()) {
			  
			 
			  document = document +  "("+a.getMedicationId() + ",\'" + patient.getMedUpldId()+ "\',\'" + a.getDocumnentName() + "\',\'" +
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