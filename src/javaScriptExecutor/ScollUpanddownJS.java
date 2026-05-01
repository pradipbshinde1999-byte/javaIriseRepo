package javaScriptExecutor;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScollUpanddownJS 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/mobile-phones/b?ie=UTF8&node=1389401031");
		
		Thread.sleep(2000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver; //casting 
		
		//step1: Scroll up & down
//		js.executeScript("window.scrollBy(0,1500)"); // +ve value of Y,it will scroll down vertically.
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,-1000)"); //-ve value of Y, it will scroll up vertically.
//		
		//step2: sscroll Left and right
		
		Dimension d=new Dimension(400, 300);
		driver.manage().window().setSize(d);
		
		js.executeScript("window.scrollBy(300,0)"); //+ve value of X, it will Scroll right horizontally.
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(-200,0)"); //-ve value of X, it will Scroll left horizontally.
		

	}

}
