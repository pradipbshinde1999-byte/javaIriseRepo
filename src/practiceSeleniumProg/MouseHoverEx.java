package practiceSeleniumProg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverEx {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.ebay.com/");
		
		WebElement electronics = driver.findElement(By.xpath("(//a[text()='Electronics'])[1]"));
		
		Actions a=new Actions(driver);
		a.moveToElement(electronics).perform();
		System.out.println("mouse hoverd on electronics");
				Thread.sleep(2000);
				
	    WebElement samsung = driver.findElement(By.xpath("//a[text()='Samsung']"));
		samsung.click();
			Thread.sleep(2000);
			WebElement galaxy = driver.findElement(By.xpath("//span[text()='Galaxy S24 Ultra']"));
			galaxy.click();
				driver .quit();
		
		

	}

}
