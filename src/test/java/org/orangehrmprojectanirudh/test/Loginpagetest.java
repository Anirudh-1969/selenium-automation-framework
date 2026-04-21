package org.orangehrmprojectanirudh.test;

import org.orangehrmprojectanirudh.base.BaseClass;
import org.orangehrmprojectanirudh.pages.HomePage;
import org.orangehrmprojectanirudh.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Loginpagetest extends BaseClass{
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setuptest() {
		this.loginPage=new LoginPage();
		this.homePage=new HomePage();
	}
	@Test
	public void validLogin() {
		loginPage.login("admin", "admin123");
		Assert.assertTrue(homePage.isAdimTabVisable(),"AdminTab not Visable");
		homePage.logout();
		
		logger.info(Thread.currentThread().getId());
	}
	
	@Test
	public void invalidLogin() {
		loginPage.login("admin", "admin");
		Assert.assertTrue(loginPage.isErrorMessageDisplayed(),"Error Message not dispalyed");
		logger.info(Thread.currentThread().getId());
	}
	
	

}
