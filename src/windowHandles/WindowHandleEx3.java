package windowHandles;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleEx3 {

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
		
		ArrayList<String> list=new ArrayList<String>(driver.getWindowHandles());
		
		driver.switchTo().window(list.get(0));
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		
          driver.switchTo().window(list.get(2));
		  System.out.println(driver.getTitle());
		
			Thread.sleep(2000);
			
	          driver.switchTo().window(list.get(1));
			  System.out.println(driver.getTitle());
		
			  driver.quit();
	}

}
