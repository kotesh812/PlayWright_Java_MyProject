package com.tests;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.HomePage;
import com.pages.LoginPage;


public class LoginTest extends BaseTest
{
	//mvn exec:java -P run-cli -Dexec.args="codegen https://opensource-demo.orangehrmlive.com"   --> to generate code for the login test via Command Line
	
	String url = "https://opensource-demo.orangehrmlive.com";
	LoginPage loginPage;
	HomePage homePage;
	
	
	
	@Test(priority = 1)
	public void verifyPageTitle()
	{
		page.navigate(url);
		test.info("Page title is correct: " + page.title());
		Assert.assertEquals(page.title(), "OrangeHRM");
	}
	
	@Test(priority = 2)
	public void verifyValidLogin()
	{
		loginPage = new LoginPage(page);
		homePage = new HomePage(page);
		
		test.info("Navigating to login page");
		page.navigate(url);
		test.info("Performing login with valid credentials");
		loginPage.login("Admin", "admin123");
		Assert.assertTrue(homePage.isDashboardLinkVisible(), "Dashboard link is not visible, login might have failed");
		test.info("Login successful, Dashboard link is visible");
	}

	@Test(priority = 3)
	public void verifySkipTest()
	{
		test.skip("This test is skipped intentionally to demonstrate SkipException");
		throw new SkipException("Skipping this test as it's not ready yet");
	}
	
	
	@Test(priority = 4)
	public void verifyInvalidLogin()
	{
		test.info("Starting invalid login test. This test is expected to fail if login is successful with wrong credentials.");
		loginPage = new LoginPage(page);
		homePage = new HomePage(page);
		
		test.info("Navigating to login page");
		page.navigate(url);
		test.info("Performing login with valid credentials");
		loginPage.login("Admin", "wrongpassword");
		Assert.assertTrue(homePage.isDashboardLinkVisible(), "Dashboard link is not visible, login might have failed");
		test.info("Login successful, Dashboard link is visible");
	}
	
	
	
	
	
	
	
	
	
}
