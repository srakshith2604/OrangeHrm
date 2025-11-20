package orangeHrm.generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MouseActions {
	public static void mouseHovering(WebDriver driver, WebElement element)
	{
		Objects.actionClassObject(driver).moveToElement(element).perform();
	}
	public static void doubleClick(WebDriver driver, WebElement element)
	{
		Objects.actionClassObject(driver).doubleClick(element).perform();
	}
	public static void rightClick(WebDriver driver, WebElement element)
	{
		Objects.actionClassObject(driver).contextClick(element).perform();
	}
	public static void dragAndDrop(WebDriver driver, WebElement src, WebElement dst)
	{
		Objects.actionClassObject(driver).dragAndDrop(src, dst).perform();
	}
}
