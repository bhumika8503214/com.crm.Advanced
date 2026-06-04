package DWSTestscripts;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.Base;

public class DWS1 extends Base {
	@Test(priority = 0, groups = "System")
	public void tc_001() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)");
		driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
//		 fill the details
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("sadhna");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("sadhna@gmail.com");
		driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("bhumika");
		driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("bhumikabagade2003.com");
//		 change qty into 2
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		qty.sendKeys("2");

//		 Add shopping cart
		driver.findElement(By.id("add-to-cart-button-2")).click();
		String msg = driver.findElement(By.cssSelector(".content")).getText();

		if (msg.contains("The product has been added to your shopping cart")) {
			System.out.println("Product added successfully");
		} else {
			System.out.println("Product not added");
		}

		driver.findElement(By.linkText("Shopping cart")).click();

		// Verify product in cart
		String product = driver.findElement(By.linkText("$25 Virtual Gift Card")).getText();
		if (product.equals("$25 Virtual Gift Card")) {
			System.out.println("Product added successfully in shopping cart");
		} else {
			System.out.println("Product not added in cart");
		}
	}

	@Test(priority = 1, groups = "System")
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
//			String actual_url=driver.getCurrentUrl();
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
