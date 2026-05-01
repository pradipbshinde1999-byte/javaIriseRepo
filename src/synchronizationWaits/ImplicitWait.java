package synchronizationWaits;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.facebook.com/");
		
		//implicit wait --this is allowed for whole elements and does not write thread.sleep.
		//for every steps or element that time will be reduced... 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
         // to get background color
		WebElement createaAcount = driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")); 
		String colorr = createaAcount.getCssValue("background-color");  // waits -- 18-3=15sec
		System.out.println(colorr);
		
		//check the font size
		WebElement createaAcount2 = driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]"));
		String fontsize = createaAcount2.getCssValue("font-size");    // waits -- 15-5=10sec
		System.out.println(fontsize);

	}

}
