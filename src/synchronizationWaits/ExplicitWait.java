package synchronizationWaits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.yatra.com/");

		WebElement regular = driver.findElement(By.xpath("//div[text()='Regular']"));
		String colorr = regular.getCssValue("color");
		System.out.println(colorr);
		
		//explicit wait-- 
		 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	     wait.until(ExpectedConditions.visibilityOf(regular));
		
		if(colorr.equals("rgba(51, 51, 51, 1)"))
		{
			System.out.println("regular text is verified");
		}

	}

}
