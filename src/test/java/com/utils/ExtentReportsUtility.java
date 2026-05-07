package com.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsUtility 
{
	
	private static ExtentReports report;
	
	public static ExtentReports getInstance()
	{
		if(report == null)
		{
			ExtentSparkReporter sparkReport = new ExtentSparkReporter("test-output/ExtentReports/ExtentReport.html");
			report = new ExtentReports();
			report.attachReporter(sparkReport);
		}
		
		return report;
	}

}
