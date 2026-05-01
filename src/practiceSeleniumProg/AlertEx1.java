package practiceSeleniumProg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertEx1 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\DriverPath3\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		
//		WebElement NormAlert = driver.findElement(By.xpath("//a[@id='alert']"));
//		NormAlert.click();
//		
//		WebElement promtAlert = driver.findElement(By.xpath("//a[text()='prompt happen']"));
//		promtAlert.click();
//		
		WebElement twoPromt = driver.findElement(By.xpath("//a[text()='prompt with default happen']"));
		twoPromt.click();
		
		
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
	//	alert.sendKeys("Abc@1234");
		System.out.println(alert.getText());
		Thread.sleep(2000);
		alert.accept();
		Thread.sleep(2000);
		driver.close();
////		
		
		
		
		

	}

}
