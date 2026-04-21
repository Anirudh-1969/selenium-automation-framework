package org.orangehrmprojectanirudh.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrmprojectanirudh.actiondriver.ActionDriver;
import org.orangehrmprojectanirudh.base.BaseClass;

public class LoginPage {
	
	private ActionDriver actionDriver;
	
//	public LoginPage(WebDriver driver) {
//		this.actionDriver=new ActionDriver(driver);
//	}
	
	//single design pattern actiondriver defined in baseclass
	
	public LoginPage() {
		this.actionDriver=BaseClass.getActionDriver();
	}
	
	private By usernameTextField=By.name("username");
	private By passwordTextField=By.name("password");
	private By loginBtn=By.xpath("//button[text()=' Login ']");
	private By errorMessage=By.xpath("//p[text()='Invalid credentials']");
	
	public void login(String username,String password) {
		actionDriver.enterText(usernameTextField, username);
		actionDriver.enterText(passwordTextField, password);
		actionDriver.click(loginBtn);
	}
	
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	

}
