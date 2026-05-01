package takesScreenShot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotEx2 
{
	//Another mathod to take screenshot
	public static void main(String[] args) throws InterruptedException, IOException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
		
	}
	
	public  static void CaptureSreenShot(WebDriver driver ,String TcName) throws IOException
	{
		Date d=new Date();
		SimpleDateFormat set=new SimpleDateFormat("(dd-mm-yyyy)_(HH-mm-ss)");
		String date = set.format(d);
		
		File source=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\screenshot"+TcName+"*^^*"+date+".jpg");
		FileHandler.copy(source, destination);
		
		driver.close();

	}
	
}
