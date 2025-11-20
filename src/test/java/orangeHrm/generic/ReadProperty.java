package orangeHrm.generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class ReadProperty implements ApplicationConstants {
	public ReadProperty(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

	public String getProperty(String key) throws IOException{
		FileInputStream fis = new FileInputStream(propertyPath);
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(key);
		return value;	
	}
}
