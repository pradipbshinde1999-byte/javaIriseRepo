package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplyed 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		WebElement check = driver.findElement(By.xpath("//input[@value='Check availability']"));
		boolean displayed = check.isDisplayed();
		
		if(displayed)
		{
			System.out.println("test case pass"); //true
		}
		else
		{
			System.out.println("test case fail"); //false
		}

	}

}
