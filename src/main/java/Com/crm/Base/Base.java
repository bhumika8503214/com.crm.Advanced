package Com.crm.Base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base {
	public static WebDriver driver=null;
@BeforeClass
public  void preCondition() {
	String browser="chrome";
	if(browser.equalsIgnoreCase("chrome")) {
		ChromeDriver driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		FirefoxDriver driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		EdgeDriver driver=new EdgeDriver();
	}
	else {
		 driver=new ChromeDriver();
	}
//	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	System.out.println("preCondition");
	}
@BeforeMethod
public  void login() {
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("bhumikabagade2003@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Bhumika@8503");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	System.out.println("login");
}
	@AfterMethod
public  void logout() {
	driver.findElement(By.className("ico-logout")).click();
	System.out.println("logout");
}
	@AfterClass
public void postCondition() {
		System.out.println("postCondition");
	driver.close();
}

}
