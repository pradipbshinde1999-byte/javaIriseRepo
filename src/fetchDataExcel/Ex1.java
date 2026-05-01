package fetchDataExcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Ex1 
{

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		FileInputStream fs=new FileInputStream("D:\\Book1.xlsx");
		String data = WorkbookFactory.create(fs).getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
         System.out.println(data);
	}
	
	

}
