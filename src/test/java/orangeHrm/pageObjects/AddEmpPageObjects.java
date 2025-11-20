package orangeHrm.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import orangeHrm.generic.Initialization;

public class AddEmpPageObjects extends Initialization {
	
	@FindBy(name="firstName")
	private WebElement firstName;
	@FindBy(name="middleName")
	private WebElement middleName;
	@FindBy(name="lastName")
	private WebElement lastName;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement saveBtn;
	@FindBy(xpath="/html/body/div[1]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/span")
	private WebElement expResult;
	@FindBy(xpath="/html/body/div[1]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
	private WebElement empId;

	
	public AddEmpPageObjects(WebDriver driver) {
		super(driver);
	}
	
	public WebElement firstName_Tf()
	{
		return firstName;
	}
	public WebElement middleName_Tf()
	{
		return middleName;
	}
	public WebElement lastName_Tf()
	{
		return lastName;
	}
	public WebElement saveBtn()
	{
		return saveBtn;
	}
	public WebElement expResult()
	{
		return expResult;
	}
	public WebElement empId()
	{
		return empId;
	}
		
}
