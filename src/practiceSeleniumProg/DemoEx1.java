package practiceSeleniumProg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoEx1 {

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\DriverPath3\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.accuweather.com/en/in/ambajogai/189328/weather-forecast/189328");
		
		String actUrl="https://www.accuweather.com/en/in/ambajogai/189328/weather-forecast/189328";
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		if(actUrl.equals(currentUrl))
		{
			System.out.println("actual Url is Equal to current Url");
		}
		else
		{
			System.out.println("actual Url is not Equal to current Url");
		}
		WebElement radar = driver.findElement(By.xpath("//span[text()='Radar']"));
		radar.click();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		
		driver.close();

	}

}
