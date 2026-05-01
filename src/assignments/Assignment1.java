package assignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 
{

	public static void main(String[] args) throws InterruptedException 
	{
	System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
	 WebDriver driver =new ChromeDriver();
	 
	 //step1: open the browser,open google.com
	 driver.get("https://www.amazon.in/");
	 
	 //step2: verify google webpage is open
	 String AcTtitle = driver.getTitle();
	 System.out.println(AcTtitle);
	 
	 String ExTitle="Amazon.in";
	 
	 if(AcTtitle.equals(ExTitle))
	 {
		 System.out.println("Test case is pass");
	 }
	 else
	 {
		 System.out.println("Test case is fail..");
	 }
	 
	 //step3: wait for 2 sec and maximize the browser
	  Thread.sleep(2000);
	  
	  driver.manage().window().maximize();
	  
	  //step4: change the size of the browser
	  
	  Dimension d=new Dimension(200, 600);
	  driver.manage().window().setSize(d);
	  
	  Thread.sleep(2000);
	  //step5: changee the position of the browser
	  
	  Point p=new Point(400, 700);
	  driver.manage().window().setPosition(p);
	  
	  //step 6: close the browser
	  Thread.sleep(2000);
	  driver.close();
	 
	 

	}

}
