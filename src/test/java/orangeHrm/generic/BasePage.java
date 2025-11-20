package orangeHrm.generic;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import orangeHrm.pageObjects.AddEmpPageObjects;
import orangeHrm.pageObjects.DashboardPageObjects;
import orangeHrm.pageObjects.LoginPageObjects;
import orangeHrm.pageObjects.PimPageObjects;


public class BasePage implements ApplicationConstants {
	public DashboardPageObjects dp;
	public LoginPageObjects lp;
	public AddEmpPageObjects aem;
	public PimPageObjects pim;
	public ReadProperty rp;
	static WebDriver driver;
	
	@BeforeClass
	public void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(implicitTime, TimeUnit.SECONDS);
		lp = new LoginPageObjects(driver);
		dp = new DashboardPageObjects(driver);
		pim = new PimPageObjects(driver);
		aem = new AddEmpPageObjects(driver);
		rp = new ReadProperty(driver);
	}
	
	@BeforeMethod
	public void login() throws IOException
	{
		driver.get(rp.getProperty(testurl));
		lp.username().sendKeys(rp.getProperty(testun));
		lp.password().sendKeys(rp.getProperty(testpwd));
		lp.loginBtn().click();
	}
	
	
	@AfterMethod
	public void logout()
	{
		
		dp.proOptions().click();
		dp.logoutbtn().click();
	}
	
	@AfterClass
	public void quitBrowser()
	{
		driver.quit();
	}

}
