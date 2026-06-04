package System;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pim {
	@Test(priority  =0,groups = "regression")
	public void tc_009() {
		System.out.println("I am tc_007");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.swiggy.com/");
		driver.close();
		fail();
		
	}
	@Test(priority  =1,groups = "regression")
	public void tc_010() {
		System.out.println("I am tc_010");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.foodpanda.com/");
		driver.close();
	}
}
