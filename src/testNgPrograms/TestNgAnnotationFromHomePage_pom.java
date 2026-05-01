package testNgPrograms;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjectModelPOM.HomePage__Pom;
import pageObjectModelPOM.LoginPOM;

//this class calling a methods of HomePage_pom class
//in this class calling all the methods of LoginPOM and HomePage__Pom class which perform the naukri.com login and search functionality.
public class TestNgAnnotationFromHomePage_pom 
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
		   if(result2)
		   {
			   System.out.println("complete profile button is visible");
		   }
		   else
		   {
			   System.out.println("complete profile button is not visible");
		   }
	   }
	   
	     //TestCase2: Verify the search functionality..
	   @Test
	   public void VerifySearchFunctionality() throws InterruptedException            
	   {
		 home.ClickOnSearchBtn();
		 home.EnterDesignation();
		 home.ClickOnSearchBtn();
		 
		 if(driver.getCurrentUrl().equals("https://www.naukri.com/qa-testing-jobs?k=qa%20testing&nignbevent_src=jobsearchDeskGNB"))
		 {
			 System.out.println("Test case pass");
		 }
		 else
		 {
			 System.out.println("Test case fail");
		 }
		  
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
