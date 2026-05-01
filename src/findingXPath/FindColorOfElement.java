package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindColorOfElement 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.yatra.com/");
		
		Thread.sleep(2000);

		WebElement regular = driver.findElement(By.xpath("//div[text()='Regular']"));
		String colorr = regular.getCssValue("color");
		System.out.println(colorr);
		
		if(colorr.equals("rgba(51, 51, 51, 1)"))
		{
			System.out.println("regular text is verified");
		}
		
	}

}
