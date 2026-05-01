package iFrameEx;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameHDFC {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\Maven_testNg_Naukri_portal\\ChromeDriverPath\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver(); 
		driver.manage().window().maximize();
		
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.switchTo().frame(0);   //using index position
		//driver.switchTo().frame("login_page");    //using id or name
		
		WebElement iframe = driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(iframe);   //using webelement (iframe)
		
		WebElement userID = driver.findElement(By.xpath("//input[@type='text']"));
		
		userID.sendKeys("12345");
		
		System.out.println("using index, ID or name , and webelement we successfully switched in Iframe");
		
	}

}
