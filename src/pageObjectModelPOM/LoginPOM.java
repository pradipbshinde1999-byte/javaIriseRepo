package pageObjectModelPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//this class is performin the enter the naukri login page credentials
public class LoginPOM {

	@FindBy (xpath="//a[text()='Login']")
	private WebElement login;
	
	@FindBy (xpath = "//input[@placeholder='Enter your active Email ID / Username']")
	private WebElement username;
	
	@FindBy (xpath = "//input[@placeholder='Enter your password']")
	private WebElement password;
	
	@FindBy (xpath = "//button[text()='Login']")
	private WebElement loginBtn;
	
	//we use constructor here..
	 public LoginPOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	//we use all methods here which is already declared..
	public void clickOnLogin() throws InterruptedException
	{
		login.click();
		
	}
	
	public void enterUsername() throws InterruptedException
	{
		username.sendKeys("pradipbshinde1999@gmail.com");
		Thread.sleep(2000);
	}
	
	public void enterPassword()
	{
		password.sendKeys("Shindepb1999");
	}
	
	public void clickOnloginBtn()
	{
		loginBtn.click();
	}
	
	

}
