package com.utils;

import java.io.File;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenshotUtility 
{
	public static String captureScreenshot(Page page, String testName)
	{
		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	    
	    String dirPath = System.getProperty("user.dir") + "/test-output/screenshots/";
	    new File(dirPath).mkdirs(); // ensure directory exists
	    
	    String path = dirPath + testName + "_" + timestamp + ".png";

	    page.screenshot(new Page.ScreenshotOptions()
	            .setPath(Paths.get(path))
	            .setFullPage(true));

	    return path;
	}
	
	
	
}
