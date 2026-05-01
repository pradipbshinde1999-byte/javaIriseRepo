package fileUploading;



import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class UsingRobotClass {

	public static void main(String[] args) throws InterruptedException, AWTException, IOException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
		WebElement choosebtn = driver.findElement(By.xpath("//input[@id='file-upload']"));
		
		Actions act=new Actions(driver);
		act.moveToElement(choosebtn).click().build().perform();
		
		Thread.sleep(2000);
		
		//to copy a content (path of file) on clipboard
		StringSelection st=new StringSelection("D:\\cellular data\\sagarthmb.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(st,null);
		
		Thread.sleep(2000);
		
		Robot rb=new Robot();
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		
		Thread.sleep(2000);
		
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
		
		Thread.sleep(2000);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\screenshot\\screenshot.jpg");
		
		
		FileHandler.copy(source, dest);
		
		}

}
