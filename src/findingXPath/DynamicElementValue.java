package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicElementValue 
{
   //to get the rating of the perticular products.
	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/mivi-duopods-d4-50hrs-playtime-hd-call-fast-charging-ipx4-voice-assistant-5-3v-bluetooth/p/itmc26875401af73?pid=ACCGQQ2TFVCUPJHG&lid=LSTACCGQQ2TFVCUPJHGAALMR0&marketplace=FLIPKART&q=mivi+earbuds&store=0pm%2Ffcn%2F821%2Fa7x%2F2si&srno=s_1_6&otracker=AS_QueryStore_OrganicAutoSuggest_1_5_na_na_ps&otracker1=AS_QueryStore_OrganicAutoSuggest_1_5_na_na_ps&fm=organic&iid=en_ofYNpHE1Y5spGcp5MnARJT0DKG6woo6YcHWYlYZ9p_C7GUsgGPvmQ0w5l74gsXdZNiixVBBkCZrSwMvY8cbn9IQEIsITtCzc4bHaOMTqL08%3D&ppt=browse&ppn=browse&ssid=2lrphpr99s0000001757754413669&qH=999e9a7e31101f72");

		//using x path by contains
		
		WebElement rating = driver.findElement(By.xpath("(//span[contains(text(), 'Ratings')])[2]"));
		String text = rating.getText();
		System.out.println(text);
		
		//using relative x path
		
		WebElement ratings = driver.findElement(By.xpath("(//div[@class='C7fEHH']//div//div//div//span//span//span)[1]"));
		String text2 = ratings.getText();
		System.out.println(text2);
		
		driver.close();
				
	}

}
