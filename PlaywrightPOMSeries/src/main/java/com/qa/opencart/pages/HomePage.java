package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private Page page;

	// String locators - OR(Object Repository)
	private String searchBox = "input[name='search']";
	private String searchIcon = "button[class='btn btn-default btn-lg']";	
	private String searchPageHeader = "div#content h1";
	private String loginLink = "a:text('Login')";
	private String myAccountLink = "a[title='My Account']";
	
	// Constructor of the page class
	public HomePage(Page page) {
		this.page = page;
	}
	
	// Page Actions/Methods
	public String getHomePageTitle() {
		return page.title();
	}
	
	public String getHomePageURL() {
		System.out.println("Home Page URL is: " + page.url());
		return page.url();
	}
	
	public String doSearch(String productName) {
		page.fill(searchBox, productName);
		page.click(searchIcon);
		return page.textContent(searchPageHeader);
	}	
	
	public LoginPage navigateToLoginPage() {
		page.click(myAccountLink);
		page.click(loginLink);
		return new LoginPage(page);
	}
	
	
	
}
