package orangeHrm.generic;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listeners extends BasePage implements ITestListener {
	
	ExtentSparkReporter sparkReporter;
	ExtentReports extentReports;
	ExtentTest test;
	
	
	public void onStart(ITestContext context)
	{
		sparkReporter = new ExtentSparkReporter("./target/extentreport.html");
		sparkReporter.config().setReportName("SystemTesting");
		sparkReporter.config().setDocumentTitle("orangeHrmReport");
//		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter);
		extentReports.setSystemInfo("Reporter", "Rakshith");
		extentReports.setSystemInfo("OS", "Sonama");
		extentReports.setSystemInfo("Browser", "Google Chrome");
		
		
		System.out.println("test execution started");
	}
	public void onTestStart(ITestResult result)
	{
			System.out.println("test case execution started \t"+ result.getName());
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("test case execution is successful\t"+ result.getName());
		test = extentReports.createTest(result.getName());
		test.log(Status.PASS, result.getName()+"");
	
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("test case execution is skipped\t"+ result.getName());
		test = extentReports.createTest(result.getName());
		test.log(Status.SKIP, result.getName()+"");
		
	}
	public void onTestFailure(ITestResult result)
	{
		
		System.out.println("test case execution is failed\t"+ result.getName());
		test = extentReports.createTest(result.getName());
		test.log(Status.FAIL, result.getName()+"");
		try {
			CaptureScreenshot.getScreenShot(result.getName()+CurrentDate.getCurrentDateandTime()+".png");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void onFinish(ITestContext context)
	
	{
		System.out.println("test execution finished");
		extentReports.flush();
	}

	
}
