package nirmalya.aatithya.restmodule.common.utils;

import java.util.List;

import nirmalya.aatithya.restmodule.vleadmin.model.RestManageTestToVleModel;

public class GeneratePackageParameter {
	public static String getPackage(List<RestManageTestToVleModel> restManageTestToVleModel) {

		String s = "";
		String document = "";

		for (RestManageTestToVleModel a : restManageTestToVleModel) {
			System.out.println("restManageTestToVleModel"+restManageTestToVleModel);
			document = document + "(\'" + a.getSchemeId() + "\',\'"+a.getPckgId()+"',\'" + a.getPackageName() + "\' ,\'"+a.getPckgPrice() + "\',\'"+a.getTestNameScheme()+"\',\'"+a.getEhsGenericName()+"\'),";
		}
	
		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}

		return s;
	}
}
