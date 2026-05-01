package basicProg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		String ActTitle = driver.getTitle();
		System.out.println(ActTitle);
		
		String ExpTitle="Amazon.in";
		
		if(ActTitle.equals(ExpTitle))
		{
			System.out.println("Test case is passs");
		}
		else
		{
			System.out.println("Test case is fail");
		}
		driver.close();
		}

}
