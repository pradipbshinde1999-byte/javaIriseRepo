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
import org.openqa.selenium.interactions.Actions;

public class ScreenShotEx {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\DriverPath3\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.ebay.com/");
		
		WebElement electronics = driver.findElement(By.xpath("(//a[text()='Electronics'])[1]"));
		
		Actions a=new Actions(driver);
		a.moveToElement(electronics).perform();
		System.out.println("mouse hoverd on electronics");
				Thread.sleep(2000);
				
//	    WebElement samsung = driver.findElement(By.xpath("//a[text()='Samsung']"));
//		samsung.click();
//			Thread.sleep(2000);
//			WebElement galaxy = driver.findElement(By.xpath("//span[text()='Galaxy S25']"));
//			galaxy.click();
//			Thread.sleep(2000);
			File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);  //shortcut way..
			File des=new File("C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\screenshot.jpg");
			FileUtils.copyFile(source,des);
			System.out.println("screenShot is saved");
			Thread.sleep(2000);
				driver .quit();

	}

}
