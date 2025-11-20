package orangeHrm.generic;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreenshot extends BasePage {
	
	public static void getScreenShot(String ssFilename) throws IOException
	{
		TakesScreenshot ts = Objects.getTakesScreenshot(driver);
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File(screenshotPath+ssFilename);
		FileHandler.copy(temp, perm);
		

		
	}

}
