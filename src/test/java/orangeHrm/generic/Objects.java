package orangeHrm.generic;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Objects {
	public static Actions actionClassObject(WebDriver driver)
	{
		Actions a = new Actions(driver);
		return a;
	}
	
	public static Select selectClassObject(WebElement element)
	{
		Select s = new Select(element);
		return s;
	}
	
	public JavascriptExecutor getJavaScriptExecutor(WebDriver driver)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return js;
	}
	
	public static TakesScreenshot getTakesScreenshot(WebDriver driver)
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		return ts;
	}
}
