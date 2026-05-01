package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindingCalenderEelements2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://practice-automation.com/calendars/");
		
		Thread.sleep(2000);
		//step1: to find the xpath of calender or right click on search bar to get a calender
				WebElement calender = driver.findElement(By.xpath("//input[@id='g1065-1-selectorenteradate']"));
				calender.click();
				
				//step2: using while loop we iterate the action until ActualMonth is equal to december, otherwise click next month
			while(true)
				{
				     //xpath of month
					WebElement month = driver.findElement(By.xpath("//button[@class='dp-focusable dp-cal-month dp-cal-dropdown']"));
					String ActualMonth = month.getText();
					
					Thread.sleep(2000);
					
					//xpath of year
					WebElement year = driver.findElement(By.xpath("//button[@class='dp-focusable dp-cal-year dp-cal-dropdown']"));
					String ActualYear = year.getText();
					
					//if the that perticular Actualmonth is equal to december and Actualyear is equal to 2026 it its moves or click to date ...
				if(ActualMonth.equals("December")&& ActualYear.equals("2026"))
				{
					WebElement date = driver.findElement(By.xpath("//button[text()='25']"));
					date.click();
					break;
					}
				//otherwise it click next month
				else
				{
					WebElement next = driver.findElement(By.xpath("//button[@class='dp-focusable dp-next dp-cal-nav']"));
					next.click();
				}
				
				}
				System.out.println("date selected");
		
		
	}

}
