package practiceSeleniumProg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RediffmailAllOperations 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		Thread.sleep(2000);
		
		WebElement fullName= driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
		fullName.sendKeys("pratham v deshmukh");
		
		Thread.sleep(2000);
		
		WebElement rediffId = driver.findElement(By.xpath("//input[contains(@name,'login')]"));
		rediffId.sendKeys("rediff@123");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Enter password']"));
		password.sendKeys("passRediff222");
		Thread.sleep(2000);
		WebElement passSeeIcon = driver.findElement(By.xpath("//span[@id='toggle-password']"));
		passSeeIcon.click();
		Thread.sleep(2000);
		
		WebElement retypepass=driver.findElement(By.id("newpasswd1"));
		retypepass.sendKeys("passRediff222");
		
		WebElement icon = driver.findElement(By.id("toggle-retype-password"));
		icon.click();
		
         WebElement day = driver.findElement(By.xpath("//select[@class='day']"));
         
		 Select s1=new Select(day);
		 Thread.sleep(1000);
		// s1.selectByIndex(2);
		
		 s1.selectByVisibleText("25");
	
		Thread.sleep(2000);
//		
		WebElement month = driver.findElement(By.xpath("//select[contains(@class,'middle')]"));
	Select s2=new Select(month);
	
	s2.selectByIndex(4);
	//s2.selectByVisibleText("May");
	
	Thread.sleep(2000);
	
	List<WebElement> allOptions = s2.getOptions();
	int size = allOptions.size();
	System.out.println(size);
	
	for(int i=0;i<12;i++)
	{
		WebElement month1 = allOptions.get(i);
			String text = month1.getText();
	System.out.println(text);
	}
	
	WebElement year = driver.findElement(By.xpath("//select[@class='year']"));
	
	Select s3=new Select(year);
	s3.selectByIndex(12);
	
	Thread.sleep(2000);
	
	
//		

//		
		WebElement gender = driver.findElement(By.xpath("//input[@checked='checked']"));
		boolean male = gender.isSelected();
		
		if(male)
		{
			System.out.println("gender male is selected");
		}
		else
		{
			System.out.println("gender male is not selected");
		}
		Thread.sleep(2000);
		
		WebElement country = driver.findElement(By.id("country"));
		
		Select ss=new Select(country);
		ss.selectByIndex(10);
		Thread.sleep(2000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		
		WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
		email.sendKeys("prathamD111@gmail.com");
		
		Thread.sleep(2000);
		
		WebElement mobNo = driver.findElement(By.id("mobno"));
		mobNo.sendKeys("9985746142");
		
		Thread.sleep(2000);
		driver.close();
		
		
		
		
		

	}

}
