package basicProg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddMyCart 
{
   
	
	public static void main(String[] args) throws InterruptedException 
	{
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver =new ChromeDriver();  //--> shortcut key to import "ctrl+shift+o"
		driver.manage().window().maximize();
		
		driver.get("https://sauce-demo.myshopify.com/");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	//	Thread.sleep(2000);
		
		WebElement catalog = driver.findElement(By.xpath("//a[text()='Catalog']"));
		catalog.click();
		
	//	Thread.sleep(2000);
		
		WebElement clickPro = driver.findElement(By.xpath("//img[@alt='Grey jacket']"));
		clickPro.click();
		
	//.sleep(2000);
		
		WebElement addcart = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
		addcart.click();
	//	Thread.sleep(2000);
		
		WebElement cart= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/cart']")));
		//WebElement myCart = driver.findElement(By.xpath("//a[@href='/cart']"));
		cart.click();
		System.out.println("my cart button is clickable");
		
		
	}

}
