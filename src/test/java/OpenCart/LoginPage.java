package OpenCart;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Com.crm.opencart.LoginOpencart;

public class LoginPage {

//	public static WebDriver driver=null;
@Test
public void main() {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.opencart.com/");
	LoginOpencart login=new LoginOpencart(driver);
	login.getLoginlink().click();
	login.getEmail().sendKeys("bhumikabagade2003@gmail.com");
	login.getPassword().sendKeys("Bhumika@123");
	login.getLoginbtn().click();
	
}
}
