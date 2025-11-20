package orangeHrm.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import orangeHrm.generic.Initialization;

public class LoginPageObjects extends Initialization {
	
	@FindBy(name="username")
	private WebElement usn_tf;
	@FindBy(name="password")
	private WebElement pwd_tf;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginBtn;
	
	
//	public LoginPageObjects(WebDriver driver) {
//		PageFactory.initElements(driver, this);
//	}
	
	public LoginPageObjects(WebDriver driver) {
		super(driver);
	}
	
	
	public WebElement username()
	{
		return usn_tf;
	}
	public WebElement password()
	{
		return pwd_tf;
	}
	public WebElement loginBtn()
	{
		return loginBtn;
	}
	
}
