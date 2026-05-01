package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnable 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.jio.com/selfcare/login/");
		 
		 //case 1: "assume generate OTP" button is not enabled if mobile no is not enters but finding xpath of otpbutton we enter some mo no for tempary
		 WebElement otpBtn = driver.findElement(By.xpath("//div[text()='Generate OTP']"));
		 boolean result = otpBtn.isEnabled(); //check enabled or not 
		 
		 if(result==true) 
		 {
			 System.out.println("Test case failed"); //true (The option button is not enabled )
                                                   //true means console print if block i.e this block              
		 }
		 else
		 {
			 System.out.println("test case passed"); //false 
		 }
		 
		 //case2: generate otp button is enabled after entering the mobile no.
		 
		 WebElement mobileNo = driver.findElement(By.xpath("//input[@id='inputField']"));
		 mobileNo.sendKeys("9985855525");
		 
		 Thread.sleep(2000);
		 boolean result2 = otpBtn.isEnabled();
		 
		 if(result2)  //true
		 {
			 System.out.println("Test case is pass"); //T (The option button is enabled after entering mob no
			                                              //  hence test case pass)
		 }
		 else 
		 {
			 System.out.println("Test case fail"); //F
		 }
         
		 //case 3: text
		 
		 String text = otpBtn.getText();
		 System.out.println(text);
		 
		 if(text.equals("Generate OTP"))
		 {
			 System.out.println("Test case pass"); //T   
		 }
		 else
		 {
			 System.out.println("test case fail"); //F
		 }
		 
	}

}
