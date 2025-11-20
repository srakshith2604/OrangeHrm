package orangeHrm.execution;






import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import orangeHrm.generic.BasePage;
import orangeHrm.generic.ReadExcel;

public class Testcase_01 extends BasePage{
	
	@DataProvider(name = "testdata")
	public static String[][] getData() throws IOException
	{
		int lastRow = ReadExcel.lastRow(excelPath, sheetName);
		int lastCell = ReadExcel.lastCell(excelPath, sheetName, 0);
		String[][] value = new String[lastRow+1][lastCell];
		for(int r=0; r<=lastRow; r++)
		{
			for(int c=0; c<lastCell; c++)
			{
				value[r][c] = ReadExcel.accessValue(excelPath, sheetName, r, c);
			}
		}
		return value;
		
	}
	
	@Test (dataProvider = "testdata")
	public void addEmp(String FN, String MN, String LN) throws InterruptedException
	{
		dp.pimBtn().click();
		pim.addBtn().click();
		aem.firstName_Tf().sendKeys(FN);
		aem.middleName_Tf().sendKeys(MN);
		aem.lastName_Tf().sendKeys(LN);
//		aem.empId().click();
//		aem.empId().clear();
//		aem.empId().sendKeys("0388");
		aem.saveBtn().click();
//		String expectedRes = aem.expResult().getText();
//		String actualRes = "Employee Id already exists";
//		assertEquals(expectedRes, actualRes);
}
	
}
