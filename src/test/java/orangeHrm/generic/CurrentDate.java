package orangeHrm.generic;

import java.util.Date;

public class CurrentDate {
	public static String getCurrentDateandTime()
	{
	Date d = new Date();
	String d2 = d.toString().replace(":", "-");
	return d2;
}
}