package com.pages;

import com.microsoft.playwright.Page;

public class LoginPage 
{
	
	private final Page page;
	private final String usernameTextbox = "//input[@name='username']";
	private final String passwordTextbox = "//input[@name='password']";
	private final String loginButton = "//button[@type='submit']";
	
	
	
	public LoginPage(Page page)
	{
		this.page = page;
	}
	
	public void login(String username, String password)
	{
		page.fill(usernameTextbox, username);
		page.fill(passwordTextbox, password);
		page.click(loginButton);
	}
	
	

}
