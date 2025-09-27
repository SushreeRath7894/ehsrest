package nirmalya.aatithya.restmodule.common.utils;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;

import nirmalya.aatithya.restmodule.lab.model.RestLabDashboardPatientModel;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageListModel;
import nirmalya.aatithya.restmodule.lab.model.RestLabManageTestModel;

public class LabTestGenerateParameter {

	public static String getLabParam(List<RestLabManageTestModel> patient) {

		String s = "";
		String document = "";

		for (RestLabManageTestModel a : patient) {
			document = document + "(\'" + a.getPackagelist() + "\',\'" + a.getTestName()
					+ "\',\'" + a.getTestPrice() + "\',\'" + a.getTestDiscount() + "\'," + a.getLabId() + ",\'"+a.getTestDiscounts() + "\',\'"+a.getPackagePrice()+ "\',\'+a.getPackageId()+\'),";
		}

		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}


		return s;
	}
	
	public static String getHealthPreventParam(List<RestLabManageTestModel> patient) {

		String s = "";
		String document = "";
		SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		System.out.println("patient" + patient);
		for (RestLabManageTestModel a : patient) {
			document = document + "(\'" + a.getPackagePrice() + "\',\'" + a.getGroupName()
					+ "\',\'" + a.getTestDiscounts() + "\',\'" + a.getPackageId() + "\',\'"+a.getLabId()+"\',\'"+sdf3.format(timestamp)+"\',\'"+sdf3.format(timestamp)+"\',\'"+a.getHealthAddress()+"\',\'"+a.getPackagelistId()+"\',\'"+7+"\'),";
		}
	
		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}


		return s;
	}
	
	public static String getAdminParam(List<RestLabDashboardPatientModel> patient) {

		String s = "";
		String document = "";
		for (RestLabDashboardPatientModel a : patient) {
			document = document + "(\'" + a.getStatus() + "\'),";
		}
	
		document = document.substring(0, document.length() - 1);

		s = s + "" + document + ",";

		if (s != "") {
			s = s.substring(0, s.length() - 1);

		}


		return s;
	}
}
