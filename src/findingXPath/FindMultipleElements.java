package findingXPath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindMultipleElements 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.onlinesbi.sbi/");
		Thread.sleep(2000);
		
		 List<WebElement> list = driver.findElements(By.xpath("//li[@class='nav-item dropdown']"));
		System.out.println(list.size()); //to get a size of total elements i.e 6
		
		Thread.sleep(2000);
		
		for(int i=0;i<list.size();i++) //i<list.size means 0<list total size
		{
			String value = list.get(i).getText(); //for loop for to print all the elements.
			System.out.println(value);
		}

	}

}
