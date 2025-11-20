package orangeHrm.generic;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	static FileInputStream fis;
	static XSSFWorkbook book;
	static XSSFSheet sheet;
	static XSSFRow Row;
	
	public static String accessValue(String filePath, String sheetName, int row, int cell) throws IOException
	{
		fis = new FileInputStream(filePath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		Row = sheet.getRow(row);
		XSSFCell Cell = Row.getCell(cell);
		String value = Cell.getStringCellValue();
		return value;	
	}
	
	public static int lastRow(String filePath, String sheetName) throws IOException
	{
		fis = new FileInputStream(filePath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		return sheet.getLastRowNum();
	}
	
	public static int lastCell(String filePath, String sheetName, int row) throws IOException
	{
		fis = new FileInputStream(filePath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		Row = sheet.getRow(row);
		return Row.getLastCellNum();
	}
	
}
