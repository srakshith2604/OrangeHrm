package orangeHrm.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import orangeHrm.generic.Initialization;

public class DashboardPageObjects extends Initialization {
	
	@FindBy(xpath="//img[@alt='profile picture' and @class='oxd-userdropdown-img']")
	private WebElement proOption;
	@FindBy(xpath="//a[.='Logout']")
	private WebElement logoutBtn;
	@FindBy(xpath="//span[.='PIM']")
	private WebElement pimBtn;
	@FindBy(xpath="//h6")
	private WebElement pageTitle;
	
//	public DashboardPageObjects(WebDriver driver)
//	{
//		PageFactory.initElements(driver, this);
//	} 
//	(Instead of using Initialization many times creating class and using as below)
	
	public DashboardPageObjects (WebDriver driver)
	{
		super(driver);
	}
	
	public WebElement proOptions()
	{
		return proOption;
	}
	public WebElement logoutbtn()
	{
		return logoutBtn;
	}
	public WebElement pimBtn()
	{
		return pimBtn;
	}
	public WebElement pageTitle()
	{
		return pageTitle;
	}
}
