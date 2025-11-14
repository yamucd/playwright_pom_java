package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class HomePageTest extends BaseTest {

	// Test Methods
	@Test
	public void homePageTitleTest() {
		String actualtitle = homePage.getHomePageTitle();
		System.out.println("Home Page Title is: " + actualtitle);
		Assert.assertEquals(actualtitle, AppConstants.HOME_PAGE_TITLE);
	}

	// Data Provider methods
	@DataProvider
	public Object[][] productData() {
		return new Object[][] { { "MacBook" }, { "iMac" }, { "Samsung" } };
	}

	@Test
	public void homePageURLTest() {
		String actualURL = homePage.getHomePageURL();
		Assert.assertTrue(actualURL.contains("naveenautomationlabs"));
	}

	//Search Test Method with Data Provider
	@Test(dataProvider = "productData")
	public void searchTest(String productName) {
		String header = homePage.doSearch(productName);
		System.out.println("Search Page Header is: " + header);
		Assert.assertTrue(header.contains(productName));
	}

}
