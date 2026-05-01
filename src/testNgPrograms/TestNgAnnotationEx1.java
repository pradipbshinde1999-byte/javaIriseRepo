package testNgPrograms;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjectModelPOM.LoginPOM;

public class TestNgAnnotationEx1 

{
	
	WebDriver driver;
	 @BeforeClass
		public void BeforeClass()
		{
		 
			System.out.println("Open a browser");    //BeforeClass Is constant or fix at first position
			System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		}
	   
	   @BeforeMethod
	   public void BeforeMethod()
	   {
		   System.out.println("Enter URL & Login");
			driver.get("https://www.facebook.com/");
	   }
	   
	   @Test
	   public void VerifyLoginFunctionality() throws InterruptedException            
	   {
		   System.out.println("Search a Product");     //every tests inside the BeforeMethod and AfterMethod.
		   LoginPOM login=new LoginPOM(driver);
			//to creating a LoginPom class of object here b'caz just performing the clicking actions 
		//	login.clickOnLogin();
			login.enterUsername();
			login.enterPassword();
			login.clickOnloginBtn();
	   }                                                            //"BeforeMethod
	                                                                 // TestA
	                                                                //AfterMethod"    ....like that
	   @AfterMethod
	   public void AftereMethod()
	   {
		   System.out.println("Logout");
	   }
	   
	   @AfterClass
	   public void AfterClass()
	   {
		   System.out.println("close the browser");
		   driver.quit();//AfterClass Is also constant or fix at last position
	   }

}
