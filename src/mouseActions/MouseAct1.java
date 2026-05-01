package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseAct1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=5957994771140420471&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9146408&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		
		WebElement element = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(element).perform();
		
		WebElement logIn = driver.findElement(By.xpath("//span[@class='nav-action-inner']"));
		act.moveToElement(logIn).click().build().perform();
		
		

	}

}
