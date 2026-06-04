package UtilityClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base {

	public static WebDriver driver = null;

	@BeforeClass
	public void crossBrowserTesting() {

		String browser = "chrome";

		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}

		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		else {
			driver = new ChromeDriver();
		}

		System.out.println("Cross Browser Testing");
	}

	@BeforeMethod()
	public void preCondition() {

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com");
		login();

		System.out.println("PreCondition");
	}

	
	public void login()  {

		WebElement login = driver.findElement(By.className("ico-login"));
//	 	Perform Action 
	 	login.click();
//	 	Enter email
	 	driver.findElement(By.id("Email")).sendKeys("bhumikabagade2003@gmail.com");
//	 	password
	 	driver.findElement(By.id("Password")).sendKeys("Bhumika@8503");
//	 	login
	 	driver.findElement(By.cssSelector(".button-1.login-button")).click();
		System.out.println("Login");
	}
	

	@AfterMethod
	public void logout() {
		driver.findElement(By.className("ico-logout")).click();

			System.out.println("Logout Successful");
		}
@AfterClass
	public void postCondition() {

		driver.quit();

		System.out.println("postCondition");
	}
}