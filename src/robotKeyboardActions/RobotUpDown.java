package robotKeyboardActions;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotUpDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://paytm.com/");
		Thread.sleep(2000);
		
		Actions at=new Actions(driver);
		at.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		at.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		at.sendKeys(Keys.PAGE_UP).perform();

	}

}
