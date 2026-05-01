package practiceSeleniumProg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelDataFetch {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(2000);
	    
	  
	    	String path="C:\\Users\\pradi\\Desktop\\ExecelDataFetch.xlsx"; //we separatley created path reference variable
			FileInputStream file=new FileInputStream(path); //and call the path reference
			 Workbook wb = WorkbookFactory.create(file);
			 Sheet sheet = wb.getSheet("sheet1"); //sheet1 is sheet name
			
			 String username = sheet.getRow(2).getCell(0).getStringCellValue();
			 
			 String password = sheet.getRow(2).getCell(1).getStringCellValue();

			
	    		System.out.println("Username is:-"+username);
	    		System.out.println("password is:-"+password);
	           System.out.println("data fetched from excel successfully....");
	    		 Thread.sleep(2000);
	    		 
	    		driver .close();
	
	
			
		

	}

}
