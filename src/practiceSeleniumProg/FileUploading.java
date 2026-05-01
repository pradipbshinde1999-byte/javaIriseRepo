package practiceSeleniumProg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploading 
{

public static void main(String[] args) throws InterruptedException, AWTException 
{
	   System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	
	driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
	
	Thread.sleep(2000);
	
	WebElement fileUpload = driver.findElement(By.xpath("//input[@name='filesToUpload']"));
	 //using sendskeys
//	fileUpload.sendKeys("C:\\Users\\pradi\\Desktop\\DataVar(Sheet1)pranali.csv");
//	System.out.println("file is successfully uploaded using sendkeys..");
//	
	//using Robot class
	Actions a=new Actions(driver); //Actio class is used for clicking the fileUpload popUp
	a.moveToElement(fileUpload).click().build().perform();
	
	Thread.sleep(2000);
	//to copy a content (path of file) on clipboard
	StringSelection se=new StringSelection("C:\\Users\\pradi\\Desktop\\DataVar(Sheet1)pranali.csv");
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(se,null);
	Thread.sleep(2000);
	
	Robot r=new Robot();
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	Thread.sleep(2000);
	
	r.keyRelease(KeyEvent.VK_CONTROL);
	r.keyRelease(KeyEvent.VK_V);
	Thread.sleep(2000);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	System.out.println("file uploading successfully using robot class..");
	Thread.sleep(2000);
	driver.close();
	
}
	
	
}
