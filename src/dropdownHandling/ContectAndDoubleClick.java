package dropdownHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContectAndDoubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions act=new Actions(driver);
		
		//case1: using double click
//		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//		act.doubleClick(doubleclick).perform();
		
		//case2 : using right click or context click
		WebElement rightcick = driver.findElement(By.xpath("//span[text()='right click me']"));
		act.contextClick(rightcick).perform();
		
		Thread.sleep(2000);
		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
		act.contextClick(copy).perform();
		
       driver.close();	}

}
