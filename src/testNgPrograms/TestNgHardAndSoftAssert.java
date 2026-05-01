package testNgPrograms;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjectModelPOM.HomePage__Pom;
import pageObjectModelPOM.LoginPOM;

public class TestNgHardAndSoftAssert 
{
	WebDriver driver;
	 HomePage__Pom home;
	 @BeforeClass
		public void BeforeClass()
		{
		 
		//	System.out.println("Open a browser");    //BeforeClass Is constant or fix at first position
			System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath2\\chromedriver-win64\\chromedriver.exe");
			driver=new ChromeDriver();
			driver.get("https://www.naukri.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
			
			home=new HomePage__Pom(driver);
		}
	   
	   @BeforeMethod
	   public void BeforeMethod() throws InterruptedException
	   {
		   //there is a relations of 3 classes here..
		   //1) HomePage__Pom
		   //2) TestNgAnnotationFromHomePage_pom
		   //3) LoginPOM   ...these 3 classes
		   
			   LoginPOM login=new LoginPOM(driver);
	 //calling all methods from LoginPom class which is enter the login credentials from naukri.com
					login.clickOnLogin();
					login.enterUsername();
					login.enterPassword();
					login.clickOnloginBtn();
	   }
	       //TestCase 1:- verify the presence of complete profile
	     @Test
	   public void VerifyPresenceOfcompleteProfile() throws InterruptedException            
	   {
		   boolean result2 = home.visibilityOfCompeteProfile();    
		   
		   //if these 2 parameters are equlas the test case will pass otherwise fail
		   String actUrl = driver.getCurrentUrl();
		   String expUrl="https://www.naukri.com/mnjuser/homepage";
		   
		 //HardAssert:-  
		   //* 
		   SoftAssert soft=new SoftAssert();
			  soft.assertTrue(result2);
			  soft.assertAll();
           System.out.println("softassert created");
		 
           System.out.println("HardAssert created");
			  Assert.assertEquals(actUrl, expUrl);
			
		   //in that soft assert we must create object for calling assertion
		   //if equals==pass --- if NotEquals==failed
		 //  Assert.assertNotEquals(actUrl,expUrl); //if equals==Failed --- if NotEquals==passed ..  means exactly 
			  
		  //SoftAssert
             //if true=pass --- if Not true=Fail  
//		   System.out.println("second assertion is executed");
//		 //   Assert.assertFalse(false); //if true=failed test case --- if Not true=passed T.C
//		//   Assert.fail();
//   
           soft.assertAll(); //after calling assert all cant execute any methods and printing statements etc
	   }
	    
	   // here just calling the methods of HomePage__Pom class for click the profile button & logout
	   @AfterMethod
	   public void AftereMethod()
	   {
		   HomePage__Pom home=new HomePage__Pom(driver);
		   home.profileBtn();
		   home.logoutBtn();
	   }
	   //After the all Execution close the browser
	   @AfterClass
	   public void AfterClass()
	   {
		   System.out.println("close the browser");
		   driver.quit();//AfterClass Is also constant or fix at last position
	   }
}
