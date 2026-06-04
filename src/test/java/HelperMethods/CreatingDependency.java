package HelperMethods;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class CreatingDependency {
	@Test(priority = 0)
	public void register() {
		fail("defect in Register");
		System.out.println("I am Register");
	}
	
	@Test(priority = 1,dependsOnMethods = "register")
	public void login() {
		System.out.println("I am login");
	}
	
	@Test(priority = 2,dependsOnMethods = {"register","login"})
	public void homePage() {
		System.out.println("I am homepage");
	}
}
