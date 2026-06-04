package HelperMethods;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class ConfigurationAnnotation {
@BeforeSuite
public void beforeSuite() {
	System.out.println("Before Suite");
}
@BeforeTest
public void beforeTest() {
	System.out.println("BeforeTest");
}
@BeforeClass
public void beforeClass() {
	System.out.println("BeforeClass");
}
@BeforeTest
public void beforeMethod() {
	System.out.println("BeforeMethod");
}
@Test
public void main1() {
	System.out.println("MAin1");
}
@AfterMethod
public void afterMethod() {
	System.out.println("After method");
}
@AfterClass
public void afterClass() {
	System.out.println("After class");
}
@AfterTest
public void afterTest() {
	System.out.println("After test");
}
@AfterSuite
public void afterSuite() {
	System.out.println("AfterSuite");
}
}
