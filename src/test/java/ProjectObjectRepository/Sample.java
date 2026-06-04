package ProjectObjectRepository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import DDT.ReadProperties;

public class Sample {
public static WebDriver driver=null;
@Test
public void main() {
	String browser=ReadFromProperties.singleData("browser");
	
	if(browser.equalsIgnoreCase("chrome")) {
		ChromeDriver driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		FirefoxDriver driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		EdgeDriver driver=new EdgeDriver();
	}
	else {
		 driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
}
}
