package basicProg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleiumPractice {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("tilak Varma");
		
		WebElement email = driver.findElement(By.xpath("//input[@placeholder='Enter Name']"));
		email.sendKeys("tilak1455@gmail.com");
		
		WebElement phone = driver.findElement(By.xpath("(//input[@class='form-control'])[3]"));
		phone.sendKeys("9946132648");
		
		WebElement address = driver.findElement(By.id("textarea"));
		address.sendKeys("Saragam colony, behind tree house english school karve nagar,pune");
		
		WebElement search = driver.findElement(By.xpath("//input[@class='wikipedia-search-input']"));
		search.sendKeys("books");
		
		Thread.sleep(2000);
		
		WebElement dynamicBtn = driver.findElement(By.xpath("//button[@class='start']"));
		dynamicBtn.click();
		
		Thread.sleep(2000);
		
		WebElement radioBtn = driver.findElement(By.xpath("//input[@id='male']"));
		radioBtn.click();
		if(radioBtn.isSelected())
		{
			System.out.println("button is selected");
		}
		else
		{
			System.out.println("button is not selected");
		}
		
		Thread.sleep(2000);
		
		WebElement checkBox = driver.findElement(By.xpath("//input[@id='tuesday']"));
		checkBox.click();
		 Thread.sleep(2000);
		 
		WebElement SelectCountry = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select s=new Select(SelectCountry);
		Thread.sleep(2000);
		//s.selectByIndex(9); //this is selcted by index position
		s.selectByValue("india"); //this is selected by value attribute of that perticular value
		System.out.println(SelectCountry.getText());
		
//		List<WebElement> options = s.getOptions();
//		System.out.println(options.toString());
		boolean multiple = s.isMultiple();
		System.out.println("is dropdown is multi selected-- "+multiple);
		
		Thread.sleep(2000);
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement until = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("alertBtn")));
		
//		WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='alertBtn']"));
//		simpleAlert.click();
//		Thread.sleep(2000);
//		Alert alert = driver.switchTo().alert();
//		Thread.sleep(2000);
//		alert.accept();
		
		
//		WebElement confirmAlert = driver.findElement(By.xpath("//button[@id='confirmBtn']"));
//		confirmAlert.click();
//		
//		Alert alert1 = driver.switchTo().alert();
//		alert1.dismiss();
//		
//		
        Thread.sleep(2000);
        
        WebElement promptALert = driver.findElement(By.xpath("//button[text()='Prompt Alert']"));
        promptALert.click();
        
        Alert alert3 = driver.switchTo().alert();
        Thread.sleep(2000);
        System.out.println(alert3.getText());
        Thread.sleep(2000);
        alert3.sendKeys("My name is Harry Potter..");
      
        alert3.accept();
       
		 
        Thread.sleep(2000);
		driver.close();
		
	}
	
	

}
