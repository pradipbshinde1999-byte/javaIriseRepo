package practiceSeleniumProg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragNdrop {

	public static void main(String[] args) throws InterruptedException 
	{
		System.getProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\DriverPath3\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(2000);
		WebElement source = driver.findElement(By.xpath("//div[@id='draggableElement']"));
		
		WebElement target = driver.findElement(By.xpath("//div[@class='droppable']"));
		
		Actions a=new Actions(driver);
		Thread.sleep(2000);
		a.dragAndDrop(source, target).perform();
		driver.close();
		}

}
