package dropdownHandling;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllOptions 
{

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement months = driver.findElement(By.xpath("//select[@id='month']"));
		
		Select ss=new Select(months);
		
		List<WebElement> getAllOption = ss.getOptions(); //print all options
		
		for(int i=0; i<getAllOption.size(); i++) 
		{
			WebElement month1 = getAllOption.get(i);
			String text = month1.getText();
			System.out.println(text);
		}

	}

}
