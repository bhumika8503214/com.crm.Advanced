package DWSTestscripts;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.Base;

public class DWS3 extends Base {
@Test(priority = 0,groups="smoke")
public void tc_005() throws InterruptedException {
	Thread.sleep(2000);
	// Click social media links using findElements
	List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
	for (WebElement link : links) {
		link.click();
		Thread.sleep(2000);
	}
	Set<String> ids = driver.getWindowHandles();
	for (String id : ids) {
		driver.switchTo().window(id);
		String url = driver.getCurrentUrl();
		if (url.contains("twitter")) {
			break;
		}
	}
		Thread.sleep(3000);
		WebElement createAccount = driver.findElement(By.xpath("//span[text()='Create account']"));
		if (createAccount.isEnabled()) {
			System.out.println("Create account button is enabled");
		} else {
			System.out.println("Create account button is not enabled");
		}
	createAccount.click();

	Thread.sleep(3000);
	driver.findElement(By.name("name")).sendKeys("Bhumika");
	driver.findElement(By.xpath("//span[text()='Use email instead']")).click();
	driver.findElement(By.name("email")).sendKeys("bhumika@gmail.com");
	driver.findElement(By.id("SELECTOR_1")).sendKeys("May");
	driver.findElement(By.id("SELECTOR_2")).sendKeys("10");
	driver.findElement(By.id("SELECTOR_3")).sendKeys("2000");
	Thread.sleep(3000);
	for (String id : ids) {
		driver.switchTo().window(id);
		String url = driver.getCurrentUrl();
		if (url.contains("demowebshop")) {
			break;
			}
		}

	}
@Test(priority = 0,groups = "smoke")
public void tc_006() {
	String parentPage = driver.getWindowHandle();
	System.out.println(parentPage);
	
	}
}


