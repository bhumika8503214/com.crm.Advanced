package DWSTestscripts;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import UtilityClass.Base;

public class DWS2 extends Base {
	@Test(priority = 0, groups = "functional")
	public void tc_003() throws InterruptedException {
		driver.findElement(By.linkText("Digital downloads")).click();

		// Add all the products using findElements
		List<WebElement> products = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for (WebElement product : products) {
			product.click();
			Thread.sleep(1000);
		}
		driver.findElement(By.linkText("Shopping cart")).click();
		List<WebElement> allPrices = driver.findElements(By.xpath("//span[@class='price actual-price']"));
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
		List<WebElement> removeProducts = driver.findElements(By.xpath("//td[@class='remove-from-cart']"));
		removeProducts.get(highestPriceIndex).click();
		// Click update cart
		driver.findElement(By.cssSelector(".button-2.update-cart-button")).click();
		List<WebElement> updatedPrices = driver.findElements(By.xpath("//span[@class='price actual-price']"));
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

	@Test(priority = 1, groups = "functional")
	public void tc_004() throws InterruptedException {

		// Click Digital downloads
		driver.findElement(By.linkText("Digital downloads")).click();

		// Sort By dropdown
		WebElement sortBy = driver.findElement(By.id("products-orderby"));

		if (sortBy.isEnabled()) {
			System.out.println("Sort By dropdown is enabled");
		} else {
			System.out.println("Sort By dropdown is not enabled");
		}

		Select s1 = new Select(sortBy);

		List<WebElement> options = s1.getOptions();
		int i = 0;
		for (WebElement web : options) {
			System.out.println(web.getText());

		}

		// View As dropdown
		WebElement viewAs = driver.findElement(By.id("products-viewmode"));

		if (viewAs.isEnabled()) {
			System.out.println("View As dropdown is enabled");
		} else {
			System.out.println("View As dropdown is not enabled");
		}

		Select s2 = new Select(viewAs);

		List<WebElement> options1 = s1.getOptions();
		int i1 = 0;
		for (WebElement web : options1) {
			System.out.println(web.getText());
		}

		// Display dropdown
		WebElement display = driver.findElement(By.id("products-pagesize"));

		if (display.isEnabled()) {
			System.out.println("Display dropdown is enabled");
		} else {
			System.out.println("Display dropdown is not enabled");
		}

		Select s3 = new Select(display);

		List<WebElement> options2 = s1.getOptions();
		int i2 = 0;
		for (WebElement web : options2) {
			System.out.println(web.getText());

		}

		Thread.sleep(1000);
	}

}
