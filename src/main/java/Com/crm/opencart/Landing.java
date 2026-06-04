package Com.crm.opencart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landing {
@FindBy(xpath = "//a[text()='Features']")
private WebElement features;

@FindBy(xpath = "//a[text()='Demo']")
private WebElement demo;

@FindBy(xpath = "//a[text()='Marketplace']")
private WebElement marketplace;

@FindBy(xpath = "//a[text()='Blog']")
private WebElement blog;

@FindBy(xpath = "//a[text()='Download']")
private WebElement download;

@FindBy(xpath = "//ul[@class='dropdown-menu']")
private WebElement resources;

@FindBy(xpath = "//a[text()='Login']")
private WebElement login;

@FindBy(xpath = "//a[text()='Register']")
private WebElement register;

public Landing(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public WebElement getFeatures() {
	return features;
}
public WebElement getDemo() {
	return demo;
}
public WebElement getMarketplace() {
	return marketplace;
}
public WebElement getBlog() {
	return blog;
}
public WebElement getDownload() {
	return download;
}
public WebElement getResources() {
	return resources;
}
public WebElement getLogin() {
	return login;
}
public WebElement getRegister() {
	return register;
}
}