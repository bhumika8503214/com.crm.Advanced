package Assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.Base;

public class Testcase2 extends Base{
	String facebook_url="https://www.facebook.com/nopCommerce";
	@Test
	public void tc_002() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
		for (WebElement web : links) {
			web.click();
			Thread.sleep(500);
		}
		String parentId = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
//		System.out.println(childs);
		for (String str : allWindows) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			if (driver.getCurrentUrl().contains("facebook")) {
				break;
			}
		}
		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		// WebElement email=driver.findElement(By.linkText("Email address or phone
		// number"));
		// email.sendKeys("bhumikabagade2003@gmail.com");
		// WebElement pass = driver.findElement(By.linkText("Password"));
		// pass.sendKeys("Bhumika@8503");

		WebElement firstName = driver.findElement(By.xpath("//input[@inputmode='text']"));
		firstName.sendKeys("Bhumika");

		String actualFirstName = firstName.getAttribute("value");

		if (actualFirstName.equals("Bhumika")) {
			System.out.println("Firstname entered successfully");
		} else {
			System.out.println("Firstname not entered");
		}
	}

}
