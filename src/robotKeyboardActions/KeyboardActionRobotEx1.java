package robotKeyboardActions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyboardActionRobotEx1 
{

	public static void main(String[] args) throws InterruptedException, AWTException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		Thread.sleep(2000);
		
		WebElement fname = driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
		fname.sendKeys("Irise1");
		
		Thread.sleep(2000);
		
		Robot rob=new Robot();
		
		rob.keyPress(KeyEvent.VK_BACK_SPACE);    //backspace the fname like="Irise1" to --> Irise
		rob.keyRelease(KeyEvent.VK_BACK_SPACE);
		
		Thread.sleep(2000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_A);         //cntrl+A
		
				
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.keyRelease(KeyEvent.VK_A);
		
	   Thread.sleep(2000);
	   
	   rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_C);            //cntrl+c
		
				
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.keyRelease(KeyEvent.VK_C);
		
		
		
		rob.keyPress(KeyEvent.VK_DELETE);            //delete
		rob.keyRelease(KeyEvent.VK_DELETE);
		
		Thread.sleep(2000);
		
		
		
		rob.keyPress(KeyEvent.VK_TAB);    //tab means select next field
		Thread.sleep(2000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);   //cntrl+v
		rob.keyPress(KeyEvent.VK_V);
		
				
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.keyRelease(KeyEvent.VK_V);
		
//		Thread.sleep(2000);		
//		fname.sendKeys("Irise11");
////		
//		rob.keyPress(KeyEvent.VK_CONTROL);
//		rob.keyPress(KeyEvent.VK_V);
//		
//		rob.keyRelease(KeyEvent.VK_CONTROL);
//		rob.keyRelease(KeyEvent.VK_V);
//		
//		
		
		
		

	}

}
