package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.Base;
public class TestCase3 extends Base{
@Test
public void tc_003() throws InterruptedException {
	driver.findElement(By.linkText("Digital downloads")).click();

	// Add all the products using findElements
	List<WebElement> products = driver.findElements(
			By.xpath("//input[@value='Add to cart']"));

	for (WebElement product : products) {
		product.click();
		Thread.sleep(1000);
	}
	driver.findElement(By.linkText("Shopping cart")).click();
	List<WebElement> allPrices = driver.findElements(
			By.xpath("//span[@class='price actual-price']"));

	double highestPrice = 0;
	int highestPriceIndex = 0;

	// Find highest price dynamically
	for (int i = 0; i < allPrices.size(); i++) {

		String priceText = allPrices.get(i).getText().replace("$", "");
		double price = Double.parseDouble(priceText);

		if (price > highestPrice) {
			highestPrice = price;
			highestPriceIndex = i;
		}
	}

	// Remove highest price product
	List<WebElement> removeProducts = driver.findElements(By.xpath("//td[@class='remove-from-cart']"));

	removeProducts.get(highestPriceIndex).click();

	// Click update cart
	driver.findElement(By.cssSelector(".button-2.update-cart-button")).click();

	// Verify product removed successfully
	List<WebElement> updatedPrices = driver.findElements(
			By.xpath("//span[@class='price actual-price']"));

	boolean productRemoved = true;

	for (WebElement updatedPrice : updatedPrices) {

		String priceText = updatedPrice.getText().replace("$", "");
		double price = Double.parseDouble(priceText);

		if (price == highestPrice) {
			productRemoved = false;
			break;
		}
	}

	if (productRemoved) {
		System.out.println("Highest price product removed successfully");
	} else {
		System.out.println("Product not removed");
	}

}

}

