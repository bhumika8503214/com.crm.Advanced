package Com.crm.opencart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginOpencart {
@FindBy(css = ".btn.btn-link.navbar-btn")
private WebElement login_link;

@FindBy(xpath = "//input[@class='form-control']")
private WebElement Email;

@FindBy(xpath = "//input[@id='input-password']")
private WebElement password;

@FindBy(xpath = "//button[text()='Login'] ")
private WebElement login_btn;

public LoginOpencart(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public WebElement getLoginlink() {
	return login_link;
}
public WebElement getEmail() {
	return Email;
	
}
public WebElement getPassword() {
	return password;
}
public WebElement getLoginbtn() {
	return login_btn;
}


}
