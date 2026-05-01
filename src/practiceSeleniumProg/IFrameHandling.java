package practiceSeleniumProg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameHandling {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		Thread.sleep(2000);
		
		WebElement iframe = driver.findElement(By.xpath("//frame[@name='login_page']")); //this the xpath for iFrame for switch the iframe using webelement
		
		//driver.switchTo().frame(0); //switch to iFrame using index
		
		driver.switchTo().frame(iframe); //switch to iFrame using webelement 
		
		//driver.switchTo().frame("login_page"); //first we need to move the iframe tag 
		
		
		//sometimes that element have high security thats why it not working it exsits another page.
		//if we cant switch the iframe this element cant work
		Thread.sleep(2000);
		WebElement textBox = driver.findElement(By.xpath("//input[@type='text']"));
		textBox.sendKeys("hdfc1234");
		
		

	}

}
