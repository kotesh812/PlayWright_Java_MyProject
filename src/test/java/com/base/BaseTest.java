package com.base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.utils.ExtentReportsUtility;
import com.utils.ScreenshotUtility;

public class BaseTest 
{
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	
	protected ExtentReports report;
	protected ExtentTest test;
	
	@BeforeMethod
	public void setup(Method method)
	{
		//Reporting
		report = ExtentReportsUtility.getInstance();
		test = report.createTest(method.getName());
		
		//Browser setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		//Reporting
		if(result.getStatus() == ITestResult.FAILURE)
		{
			test.fail(result.getThrowable());
			
			String screenshotPath = ScreenshotUtility.captureScreenshot(page, result.getName());
			test.fail("Test FAILED",
				    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}
		else if(result.getStatus() == ITestResult.SUCCESS)
		{
			 String screenshotPath = ScreenshotUtility.captureScreenshot(page, result.getName());
			 test.pass("Test PASSED",
					    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}
		else
		{
			test.skip("Test SKIPPED");
		}
		report.flush();
		
		
		//Browser teardown
		if(page != null)
			page.close();
		
		if(browser != null)
			browser.close();
		
		if(playwright != null)
			playwright.close();
	} 
	
	
	
	
	
	
	

}
