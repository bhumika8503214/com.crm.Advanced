package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Admin {
@Parameters({"browser","url"})
@Test(priority  =0,groups = "smoke")
public void tc_001(String url) {
	System.out.println("I am tc_001");
	WebDriver driver=null;
	String browser="chrome";
	if(browser.equalsIgnoreCase("chrome")) {
		 driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		 driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		 driver=new EdgeDriver();
	}
	else {
		 driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.close();
}
@Parameters({"browser","url"})
@Test(priority = 1,groups = "smoke")
public void tc_002(String browser,String url) {
	System.out.println("I am tc_002");
	 WebDriver driver=null;
		if(browser.equalsIgnoreCase("chrome")) {
			 driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			 driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			 driver=new EdgeDriver();
		}
		else {
			 driver=new ChromeDriver();
		}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.close();
	
}
}


