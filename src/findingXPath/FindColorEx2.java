package findingXPath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindColorEx2 {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://www.facebook.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//Thread.sleep(2000);
 // to get background color
		WebElement createaAcount = driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]"));
		String colorr = createaAcount.getCssValue("background-color");
		System.out.println(colorr);
		
		//check the font size
		WebElement createaAcount2 = driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]"));
		String fontsize = createaAcount2.getCssValue("font-size");
		System.out.println(fontsize);
		
		

	}

}
