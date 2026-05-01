package takesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
	LocalDateTime time=LocalDateTime.now();
	System.out.println(time);
	
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	
	File dest=new File("C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\screenshot\\screenshot"+time+".jpg");
	                    //C:\Users\pradi\eclipse-workspace\IriseSelenium\screenshot
	
	FileHandler.copy(source, dest);
	
	}

}
