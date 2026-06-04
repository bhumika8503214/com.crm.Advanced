package TestScript;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Com.crm.Base.Base;

public class UsingConfigure extends Base {
@Test
public void tc_001() {
	driver.findElement(By.id("small-searchterms")).sendKeys("computer");
	driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
}
}
