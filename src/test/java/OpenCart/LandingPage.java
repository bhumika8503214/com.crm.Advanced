package OpenCart;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Com.crm.opencart.Landing;

public class LandingPage {
@Test
public void main() {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.opencart.com/");
	Landing land=new Landing(driver);
	land.getFeatures().click();
	land.getDemo().click();
	land.getMarketplace().click();
	land.getBlog().click();
	land.getDownload().click();
	land.getResources().click();
	land.getLogin().click();
	land.getRegister().click();
	
}
}
