package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.Base;

public class TestCase1 extends Base{
	@Test
	public void tc_001() {
		JavascriptExecutor js=(JavascriptExecutor) driver;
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

		 if(msg.contains("The product has been added to your shopping cart")) {
		 	System.out.println("Product added successfully");
		 }
		 else {
		 	System.out.println("Product not added");
		 }

		 driver.findElement(By.linkText("Shopping cart")).click();

		 // Verify product in cart
		 String product = driver.findElement(By.linkText("$25 Virtual Gift Card")).getText();
		 if(product.equals("$25 Virtual Gift Card")) {
		 	System.out.println("Product added successfully in shopping cart");
		 }
		 else {
		 	System.out.println("Product not added in cart");
	}

	}
}
