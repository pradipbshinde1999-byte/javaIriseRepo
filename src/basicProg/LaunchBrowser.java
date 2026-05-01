package basicProg;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver =new ChromeDriver();  //--> shortcut key to import "ctrl+shift+o"
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/");
		
		System.out.println("welcome selenium");
		
		
		

	}

}
