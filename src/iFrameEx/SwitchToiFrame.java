package iFrameEx;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToiFrame {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");
		
		Thread.sleep(2000);
		//execute only one way at a time
		
		//switch to focus from main to iframe
		
		//way 1:
//		driver.switchTo().frame("iframeResult"); // focus switch to iframe using "id" or "name" attribute
//		Thread.sleep(2000);
//		
//		//way 2:
//		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
//		driver.switchTo().frame(frame1);   //focus switch to iframe "webelement" of iframe
//		
		//way 3:
		driver.switchTo().frame(1);  //focus switch to iframe using "index value" of iframe (index start with zero)
		
		WebElement date = driver.findElement(By.xpath("//button[@type='button']"));
		date.click();
		Thread.sleep(2000);
		
	//	driver.switchTo().parentFrame();  //switch focus from  iframe to main page
		//or
	    driver.switchTo().defaultContent(); //	switch focus from any iframe to main page directly
		
		WebElement run = driver.findElement(By.xpath("//button[text()='Run ❯']"));
		System.out.println(run.getText());
		

	}

}
