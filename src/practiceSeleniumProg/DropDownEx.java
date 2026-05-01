package practiceSeleniumProg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownEx {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\DriverPath3\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(By.tagName("select"));
		 
		Select s=new Select(dropdown);
		
		s.selectByVisibleText("India");  
	//	s.selectByIndex(4);
	//	s.selectByValue("1");
		Thread.sleep(2000);
		System.out.println("india is selected");
		driver.quit();

	}

}
