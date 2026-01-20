package crm.com.javaUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class GenerateDynamicName {
	public static String dateAndTime(String name)
	{
		String date = LocalDateTime.now().toString().replace(':', '-');
		String data = name+date;
		return data;
	}
	
	public static String randomDynamicName(String name)
	{
		Random r = new Random();
		int num = r.nextInt(10000);
		return name+num;
	}

}
