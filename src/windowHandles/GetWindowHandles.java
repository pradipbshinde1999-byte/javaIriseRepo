package windowHandles;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.onlinesbi.sbi/");
		
		WebElement donation = driver.findElement(By.xpath("//a[@aria-label='Donations']"));
		donation.click();
		Thread.sleep(2000);
		WebElement unipay = driver.findElement(By.xpath("//a[text()='SBI Unipay']"));
		unipay.click();
		
		String windowHandle = driver.getWindowHandle();   //to get a id parent window
		System.out.println(windowHandle);
		
		Set<String> windowHandles = driver.getWindowHandles();
		
		
		//using for each loop b'caz set dosent have index 
		for (String address : windowHandles) 
		{
			System.out.println(address);
		}
		
		

	}

}
