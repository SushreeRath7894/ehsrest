package nirmalya.aatithya.restmodule.common.utils;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;

import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleEquipmentAssignModel;
import nirmalya.aatithya.restmodule.vleadmin.model.RestVleListModel;

public class GenerateVleEquipmentAssignParameter {

	public static String getEquipmentAddParam(List<RestVleEquipmentAssignModel> equipment) {

		String s = "";
		String document = "";
		System.out.println("patient" + equipment);
		for (RestVleEquipmentAssignModel a : equipment) {
			document = document + "('" + a.getMachineId() + "\',\'" + a.getMachineName()
					+ "\',\'" + a.getMachineAddress() + "\',\'" + a.getTestId() + "\',\'"+a.getTestName()+"\',\'"+DateFormatter.getStringDate(a.getDate())+"\'),";
		}
	
		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}

        System.out.println("s============="+s);
		return s;
	}
}
