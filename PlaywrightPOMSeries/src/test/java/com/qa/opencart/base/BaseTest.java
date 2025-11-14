package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Page;
import com.qa.opencart.factorypage.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {
	
	PlaywrightFactory pf;
	Page page;
	protected HomePage homePage;
	protected LoginPage loginPage;
	protected Properties prop;

	// Setup Method
	@Parameters({ "browser" })
	@BeforeClass
	public void setup(String browsername) {
		pf = new PlaywrightFactory();
		prop = pf.int_prop();
		
		if (browsername != null) {
			prop.setProperty("browser", browsername);
		}
		
		page = pf.initBrowswer(prop);
		homePage = new HomePage(page);
	}
	
	// Teardown Method
		@AfterClass
		public void tearDown() {
			page.context().browser().close();
		}

}
