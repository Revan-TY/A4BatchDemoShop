package demoshop.qa.utils;

import java.util.Date;

public class CurrentDataUtil {

	public static String getCurrentDate() {
		Date d = new Date();
		return d.toString().replace(":", "_");

	}
}
