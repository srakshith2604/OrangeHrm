package orangeHrm.generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Initialization {
	
	public Initialization(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
