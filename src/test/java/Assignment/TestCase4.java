package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import UtilityClass.Base;

public class TestCase4 extends Base {

	@Test
	public void tc_004() throws InterruptedException {

		
		// Click Digital downloads
		driver.findElement(By.linkText("Digital downloads"))
				.click();

		// Sort By dropdown
		WebElement sortBy = driver.findElement(By.id("products-orderby"));

		if (sortBy.isEnabled()) {
			System.out.println("Sort By dropdown is enabled");
		} else {
			System.out.println("Sort By dropdown is not enabled");
		}

		Select s1 = new Select(sortBy);

		List<WebElement> options = s1.getOptions();
			int i=0;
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
		int i1=0;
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
		int i2=0;
		for (WebElement web : options2) {
			System.out.println(web.getText());
		
	}

			Thread.sleep(1000);
		}

	}
