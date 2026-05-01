package findingXPath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindlElementsOfSearchBox 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(2000);
		
		WebElement search = driver.findElement(By.xpath("//input[@class='Pke_EE']"));
		search.click();
		Thread.sleep(2000);
		
		search.sendKeys("sh");
		Thread.sleep(2000);
		
		
		List<WebElement> list = driver.findElements(By.xpath("//li[@class='_3D0G9a']"));
		Thread.sleep(2000);
		
		//using for loop print all word which starting 'sh'
		for(int i=0;i<list.size();i++)
		{
			String text = list.get(i).getText();
			System.out.println(text);
		}
		
	}

}
