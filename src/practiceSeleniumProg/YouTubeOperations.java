package practiceSeleniumProg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubeOperations {

	public static void main(String[] args) throws AWTException, InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://www.youtube.com/");
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@name='search_query']"));
		searchBox.sendKeys("radha Krishna Songs mashup");
		Thread.sleep(2000);
		Robot rr=new Robot();
		
		rr.keyPress(KeyEvent.VK_ENTER);
		rr.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("using robot class we search the enter button");
		
		WebElement playSong = driver.findElement(By.xpath("(//a[@id='video-title'])[1]"));
		playSong.click();
		Thread.sleep(2000);
		
		
		

	}

}
