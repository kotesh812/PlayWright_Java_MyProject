package com.pages;

import com.microsoft.playwright.Page;

public class HomePage 
{
	private final Page page;
	private final String linkTime="//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a/span";
	private final String linkDashboard="//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[8]/a/span";

	
	
	public HomePage(Page page)
	{
		this.page = page;
	}
	
	public void clickTimeLink()
	{
		page.click(linkTime);
		
	}
	
	public boolean isDashboardLinkVisible()
	{
		return page.isVisible(linkDashboard);
	}

}
