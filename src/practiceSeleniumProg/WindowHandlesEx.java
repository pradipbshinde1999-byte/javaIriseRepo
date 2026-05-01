package practiceSeleniumProg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesEx {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/");
		String parentWindow = driver.getWindowHandle();//store parent before clicking
		
		WebElement doc = driver.findElement(By.xpath("//span[text()='Documentation']"));
		doc.click();
	
		Thread.sleep(2000);
		Set<String> childWindow = driver.getWindowHandles(); //comming all handles in set
		Thread.sleep(2000);
		
		for (String window : childWindow)  //childWindow will store in window
		{
			if(window.equals(parentWindow))  //that means childWindow equals ParentWindow
			{
				Thread.sleep(2000);
				driver.switchTo().window(window);
				System.out.println("child title:"+driver.getTitle()); //if its equle it get the title 
				}
		}
     	Thread.sleep(2000);
		driver.switchTo().window(parentWindow);
		System.out.println("parent window title:"+driver.getTitle());
      	driver.close();
	
		}

}
