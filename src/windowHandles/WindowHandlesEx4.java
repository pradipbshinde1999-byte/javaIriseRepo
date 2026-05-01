package windowHandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesEx4 
{

	public static void switchwindowByTitle(WebDriver driver , String Exptitle) throws InterruptedException
	{
		Set<String> all = driver.getWindowHandles();
		
		for (String one : all) 
		{
			Thread.sleep(2000);
			driver.switchTo().window(one);
			Thread.sleep(2000);
			String ActTitle = driver.getTitle();
			
			if(ActTitle.equals(Exptitle))
			{
				System.out.println("switched focus in window:- "+ActTitle);
				break;
				
			}
		}
	}
	public static void main(String[] args) throws InterruptedException 
	{

		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.onlinesbi.sbi/");
		Thread.sleep(2000);
		
		WebElement donation = driver.findElement(By.xpath("//a[@aria-label='Donations']"));
		donation.click();
		Thread.sleep(2000);
		WebElement unipay = driver.findElement(By.xpath("//a[text()='SBI Unipay']"));
		unipay.click();
		Thread.sleep(2000);
		
		switchwindowByTitle(driver,"Donations to Religious Entities - Personal Banking");

	}

}
