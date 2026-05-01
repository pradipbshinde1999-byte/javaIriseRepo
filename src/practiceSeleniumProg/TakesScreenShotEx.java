package practiceSeleniumProg;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakesScreenShotEx {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		Thread.sleep(2000);
		
		WebElement iframe = driver.findElement(By.xpath("//frame[@name='login_page']")); //this the xpath for iFrame for switch the iframe using webelement
		
		//driver.switchTo().frame(0); //switch to iFrame using index
		
		driver.switchTo().frame(iframe); //switch to iFrame using webelement 

		Thread.sleep(2000);
		WebElement textBox = driver.findElement(By.xpath("//input[@type='text']"));
		textBox.sendKeys("hdfc1234");
		Thread.sleep(2000);
		
		File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\screenshot.jpg");
		FileUtils.copyFile(source, dest);
		
       driver.close();
	}

}
