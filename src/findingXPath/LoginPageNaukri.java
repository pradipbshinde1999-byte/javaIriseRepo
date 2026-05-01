package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPageNaukri 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage");
		
		WebElement username = driver.findElement(By.xpath("//input[@id='usernameField']"));
		username.sendKeys("iriseInstitude1234@gmail.com");
		
		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("pass@123");
		
		WebElement login = driver.findElement(By.xpath("//button[text()='Login']"));
		login.click();
		
		System.out.println("login to naukri.com successfully");
		
		Thread.sleep(2000);
		String ActcurrentUrl = driver.getCurrentUrl();  //actual URL 
		System.out.println(ActcurrentUrl);
		
		String Expurl="https://www.naukri.com/nlogin/login?URL=https://www.naukri.com/mnjuser/homepage";
		
		if(ActcurrentUrl.equals(Expurl))
		{
			System.out.println("Test case pass");
			
		}
		else
		{
			System.out.println("Test case fail");
		}
		
		driver.close();
	}

}
