package org.orangehrmprojectanirudh.test;

import org.orangehrmprojectanirudh.base.BaseClass;
import org.orangehrmprojectanirudh.pages.HomePage;
import org.orangehrmprojectanirudh.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass{
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setuptest() {
		this.loginPage=new LoginPage();
		this.homePage=new HomePage();
	}
	
	@Test
	public void isorangehrmLogoVisible() {
		loginPage.login("admin", "admin123");
		Assert.assertTrue(homePage.isorangehrmLogoVisible(),"OrangehrmLogo Not Visible");
		homePage.logout();
		logger.info(Thread.currentThread().getId());
	}

}
