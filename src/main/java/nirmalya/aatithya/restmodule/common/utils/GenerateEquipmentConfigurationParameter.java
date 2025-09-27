package nirmalya.aatithya.restmodule.common.utils;

import java.util.List;

import nirmalya.aatithya.restmodule.ehsadmin.model.RestEquipmentConfigurationModel;

public class GenerateEquipmentConfigurationParameter {
	public static String getEquipmentParam(List<RestEquipmentConfigurationModel> restEquipmentConfigurationModel) {

		String s = "";
		String document = "";
String status="1";
		for (RestEquipmentConfigurationModel a : restEquipmentConfigurationModel) {
			document = document + "(\'" + a.getVleId()+ "\',\'" + a.getTestName()
					+ "\',\'" + a.getSchemeid() + "\',\'" + a.getPackageId() + "\',"+a.getVendorId()+",\'"+status+"\'),";
		}

		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}


		return s;
	}
}
