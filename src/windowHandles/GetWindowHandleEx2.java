package windowHandles;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandleEx2 {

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
		
		
		//these deep steps for just understanding (Short code in 3rd example..)
		Set<String> address= driver.getWindowHandles();
		
		ArrayList<String> list=new ArrayList<String>(address);
		
		for(int i=0; i<list.size();i++)
		{
			String single = list.get(i);
			
			driver.switchTo().window(single);
			Thread.sleep(2000);
			
			String title = driver.getTitle();
			
			System.out.println("index:"+i+"address:"+single+"title:"+title);
		}

	}

}
