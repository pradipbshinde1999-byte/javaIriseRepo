package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedRediff 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		WebElement male = driver.findElement(By.xpath("//input[@checked='checked']"));
		boolean result = male.isSelected();
		
		if(result)
		{
			System.out.println("test case pass");   //if result of male is selected then test case pass
                                                        // because male is selected
		}
		else
		{
			System.out.println("Test case fail");
		}
		
		WebElement female = driver.findElement(By.xpath("//input[@value='f']"));
		boolean result2 = female.isSelected();
		
		if(result2)
		{
			System.out.println("test case fail"); //true  //if result2 of female is selected then test case must fail
			                                         // because female is not selected
		}
		else
		{
			System.out.println("Test case pass");  //false
		}
		
		}

}
