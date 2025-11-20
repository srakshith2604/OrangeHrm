package orangeHrm.generic;

import org.openqa.selenium.WebElement;

public class DropDownAction {
	public static void selectOptions(WebElement element, Object value)
	{
		if(value instanceof Integer)
		{
			Objects.selectClassObject(element).selectByIndex((Integer)value);
		}
		else {
			try {
				Objects.selectClassObject(element).selectByValue((String)value);
			} catch (Exception e) {
				Objects.selectClassObject(element).selectByVisibleText((String)value);
			}
		}
	}
	public static void unselectOptions(WebElement element, Object value)
	{
		if(value instanceof Integer)
		{
			Objects.selectClassObject(element).deselectByIndex((Integer)value);
		}
		else
		{
			try {
				Objects.selectClassObject(element).deselectByValue((String)value);
			} catch (Exception e) {
				Objects.selectClassObject(element).deselectByVisibleText((String)value);
			}
		}
	}
}

