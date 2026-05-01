package findingXPath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsTables {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		Thread.sleep(2000);
		
		List<WebElement> list = driver.findElements(By.xpath("//table[@id='customers']//td"));
		Thread.sleep(2000);
		
		for(int i=0;i<list.size();i++)
		{
			String text = list.get(i).getText();
			System.out.println(text);
		}

	}

}
