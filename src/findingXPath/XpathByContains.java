package findingXPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pradi\\eclipse-workspace\\IriseSelenium\\driverPath\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        
        driver.get("https://www.flipkart.com/bfaast-multicolor-kapoordani-aroma-oil-diffuser-off-switch-burner-glass-plastic-ceramic-incense-holder/p/itme6e02c898236b?pid=IHRGZ74CP3KPMMHA&lid=LSTIHRGZ74CP3KPMMHAU21DJK&marketplace=FLIPKART&store=bro%2Fvev&srno=b_1_3&otracker=browse&fm=neo%2Fmerchandising&iid=en_e0MRV_mQH8nMDDXuxi1fTl8wfdZ9yMgCXKvYAiAfqNkrTXJUTL9fLxljhAGDA-GGYWGEdxKipGHDHNEzCvRIrg%3D%3D&ppt=browse&ppn=browse&ssid=wawsy3awqo0000001774526391090&ov_redirect=true&ov_redirect=true");
	
        WebElement rating = driver.findElement(By.xpath("(//div[contains(@class,'css-146c3p1')])[4]"));
        String title = driver.getTitle();
        System.out.println("titleis"+title);
	
	}

}
