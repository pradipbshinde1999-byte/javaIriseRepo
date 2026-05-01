package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindingDate_Xpath {   //finding 10 oct 2026 date

	public static void main(String[] args) 
	{
		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
          
		 //finding x path of search field
		 WebElement search = driver.findElement(By.xpath("//input[@class='hasDatepicker']"));
		 search.click();
		 
		 //using while loop we finding the above date ..looping is continue until condition is true
		 
		 while(true)
		 {
			 //xpath of month
			 WebElement month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
			 String actlMonth = month.getText();
			 
			 //if month is equal to october then its click date of 10 otherwise its click on next month
			 if(actlMonth.equals("October"))
			 {
				 WebElement date = driver.findElement(By.xpath("//a[text()='10']"));
				 date.click();
			 }
			 
			 else {
				 
				 WebElement next = driver.findElement(By.xpath("//span[text()='Next']"));
				 next.click();
			 }
			 System.out.println("date is selected:");
		 }
	}

}
