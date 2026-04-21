package org.orangehrmprojectanirudh.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.orangehrmprojectanirudh.actiondriver.ActionDriver;
import org.orangehrmprojectanirudh.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;

//	public HomePage(WebDriver driver) {
//		this.actionDriver = new ActionDriver(driver);
//	}

	
	//single design pattern actiondriver defined in baseclass
	
		public HomePage() {
			this.actionDriver=BaseClass.getActionDriver();
		}
		
		
	private By Profile = By.xpath("//span[@class='oxd-userdropdown-tab']");
	private By AdminTab = By.xpath("//span[text()='Admin']");
	private By logoutBtn=By.xpath("//a[text()='Logout']");
	private By orangehrmLogo=By.xpath("//div[@class='oxd-brand-banner']//img");
	
	public void logout() {
		actionDriver.click(Profile);
		actionDriver.click(logoutBtn);
	}
	
	public boolean isAdimTabVisable() {
		return actionDriver.isDisplayed(AdminTab);
	}
	
	public boolean isorangehrmLogoVisible() {
		return actionDriver.isDisplayed(orangehrmLogo);
		
	}
}
