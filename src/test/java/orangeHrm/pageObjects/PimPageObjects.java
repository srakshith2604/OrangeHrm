package orangeHrm.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import orangeHrm.generic.Initialization;

public class PimPageObjects extends Initialization {
	
	@FindBy(xpath="//a[.='Add Employee']")
	private WebElement addBtn;
	
	public PimPageObjects(WebDriver driver) {
		super(driver);
	}
	
	public WebElement addBtn()
	{
		return addBtn;
	}
	
}
