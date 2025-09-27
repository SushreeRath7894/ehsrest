package nirmalya.aatithya.restmodule.common.utils;

import java.util.List;

import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestSchemeToVleAssignModel;

public class GenerateAssignSchemeToVleParameter {
	
	public static String getVleAssign(List<RestSchemeToVleAssignModel> patient) {

		String s = "";
		String document = "";

		for (RestSchemeToVleAssignModel a : patient) {
			document = document + "(" + a.getCountryId() + "," + a.getStateId()
					+ "," + a.getDistId() + "," + a.getCityId() + ",\'"+a.getPin() + "\',\'"+a.getLocation()+ "\',\'"+a.getVleId()+"\',\'"+a.getSchemeId()+"\'),";
		}
		document = document.substring(0, document.length() - 1);
		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}
		return s;
	}
	
	public static String getSchemeAdd(List<RestManageTestToVleModel> restManageTestToVleModel) {

		String s = "";
		String document = "";

		for (RestManageTestToVleModel a : restManageTestToVleModel) {
			document = document + "(\'" + a.getSchemeName() + "\',\'" + a.getSchemeType()
					+ "\',\'" + a.getStatus() + "\',\'" + a.getStakeholderId() + "\',\'"+a.getCountry() 
					+ "\',\'"+a.getVleName()+ "\',\'"+a.getAddress()+"\',\'"+a.getState()+"\',\'"+a.getCountrySid()+"\',\'"+a.getStateSid()+"\',+\'"+a.getDistId()+"\'),";
		}
		document = document.substring(0, document.length() - 1);
		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}
		return s;
	}
}
