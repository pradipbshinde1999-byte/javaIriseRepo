package pom_mainMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageObjectModelPOM.LoginPOM;

public class FindByPOM 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.naukri.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		LoginPOM login=new LoginPOM(driver); //its privious class 
		
		login.clickOnLogin();
		login.enterUsername();
		login.enterPassword();
		login.clickOnloginBtn();
		
		System.out.println("you are successfully login into naukri.com");
		
		

	}

}
