package Assignment;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

import UtilityClass.Base;

public class TestCase6 extends Base {
	public void tc_006() throws InterruptedException, IOException {
		String youtube_url = "https://www.youtube.com/user/nopCommerce";
		Thread.sleep(2000);
		String parentPage = driver.getWindowHandle();
		System.out.println(parentPage);
		List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
		for (WebElement web : links) {
			web.click();
			Thread.sleep(500);
		}
		File from = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\HP\\OneDrive\\New folder\\Desktop\\Selenium\\Com.crm-SeleniumM8\\Screenshot\\youtube.png");
		FileHandler.copy(from, to);
		Thread.sleep(2000);
		Set<String> childs = driver.getWindowHandles();
		System.out.println(childs);
		for (String str : childs) {
			driver.switchTo().window(str);
			String actual_url = driver.getCurrentUrl();
			if (actual_url.equals(youtube_url)) {
				Thread.sleep(1000);
				driver.findElement(By.name("search_query")).sendKeys("mrBeast");
				Thread.sleep(2000);
			}

		}

	}

}
