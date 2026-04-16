package genericUtility;

import java.util.Date;

public class Java_utility {

	public static String GeneratenewName() {
//		Date date = new Date();
//		String emailWithtimestamp= date.toString().replaceAll(" ","_").replaceAll("\\:","_");
//		return(emailWithtimestamp);

		return "DWS_" + new Date().toString().replaceAll(" ", "_").replaceAll("\\:", "_");

	}

}
