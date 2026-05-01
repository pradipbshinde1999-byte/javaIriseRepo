package pom_mainMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExceptionHandle 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://paytm.com/");
		Thread.sleep(2000);

		WebElement bus = driver.findElement(By.xpath("//span[text()='Bus']"));
		bus.click();
		
		Thread.sleep(2000);
		driver.navigate().back();
		
		Thread.sleep(2000);
//		bus.click();  //StaleElementReferenceException...
		
		try
		{
			bus.click();  //what exactly we perform the action but it get exception or error put in try block
		} //*beacause this bus element is old and already handled thats why its give exception
		
		catch(StaleElementReferenceException e) //and put here the exception which we have ..
		{
			WebElement bus1 = driver.findElement(By.xpath("//span[text()='Bus']"));
			bus1.click(); //* here we create new xpath and perform click action
			System.out.println("Exception catched successfully..");
		}
		
		
		
	}

}
