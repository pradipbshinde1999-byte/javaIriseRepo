package findingXPath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FindElementsEx2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		//first we move t curser login using action class
		WebElement login = driver.findElement(By.xpath("//span[text()='Login']"));
		
		Actions at=new Actions(driver);
		
		at.moveToElement(login).perform();
		Thread.sleep(2000);
		
		//then we finding all the elements and print using for loop
		List<WebElement> list = driver.findElements(By.xpath("//li[@class='AT0fUR']"));
		System.out.println(list.size());
		
		Thread.sleep(2000);
		
		for(int i=0;i<list.size();i++)
		{
			String text = list.get(i).getText();
			System.out.println(text);
		}
		
		

	}

}
