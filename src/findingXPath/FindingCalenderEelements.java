package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//find or select the date of "25-Dec-2025" using calender..
public class FindingCalenderEelements 
{
    public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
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
			
			//if that perticular month is equal to december its moves to date ...
		if(ActualMonth.equals("December"))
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
		
		} //while loop end
	
		System.out.println("date selected");
		}
}
