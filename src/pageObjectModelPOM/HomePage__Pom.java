package pageObjectModelPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//these class is naukri.com actions functionality
public class HomePage__Pom 
{
     //Step 1: Declaring the data members.
	//we finding xpath of perticular and just declared..
		@FindBy (xpath="//div[@class='nI-gNb-drawer__bars']")
		private WebElement profileBtn;
		
		@FindBy (xpath="//a[@title='Logout']")
		private WebElement logout;
		
		@FindBy (xpath="//span[text()='Search jobs here']")
		private WebElement search;
		
		@FindBy (xpath="//input[@placeholder='Enter keyword / designation / companies']")
		private WebElement designation;
		
		@FindBy (xpath="//span[@class='ni-gnb-icn ni-gnb-icn-search']")
		private WebElement searchbtn;
		
		@FindBy (xpath="//a[text()='Complete']")
		private WebElement completeProfile;
		
		//step 2: Initializing data memberes.
		//we use constructor..
		public HomePage__Pom(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		//step 3: utilization of data memberes.
		//we use methods here..
		
		public void clickOnSerchbar() //click on search bar after login naukri.com
		{
			search.click();
		}
		
		public void EnterDesignation()  //enter designation on search box like "QA Tester"
		{
			designation.sendKeys("QA Testing");;
		}
		
		public void ClickOnSearchBtn()  //click on search button
		{
			searchbtn.click();
		}
		
		//Test case2 verify complete profile.
		public boolean visibilityOfCompeteProfile()  //click on complete profile
		{
			boolean result = completeProfile.isDisplayed();
			return result;
		}
		
		//Below elements for logouts..
		public void profileBtn()   
		{
			profileBtn.click();  //click on profile button on to right corner..
		}
		
		public void logoutBtn()
		{
			logout.click();
		}
		
		
		//  ..."HomePage__Pom" class of main method or calling methods in testNgPrograms Package.. 
		//   ...TestNgAnnotationFromHomePage_pom....
		
		
		
		

	

}
