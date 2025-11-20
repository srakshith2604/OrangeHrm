package orangeHrm.execution;



import org.testng.Assert;
import org.testng.annotations.Test;

import orangeHrm.generic.BasePage;

public class Testcase_02 extends BasePage {
	
	@Test
	public void verification()
	{
		String ER = "Dashboard";
		String AR = dp.pageTitle().getText();
		Assert.assertEquals(ER, AR);
		System.out.println("Verification is Passed");
		Assert.fail();
	}

}
