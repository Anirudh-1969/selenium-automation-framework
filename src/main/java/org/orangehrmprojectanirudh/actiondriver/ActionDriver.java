package org.orangehrmprojectanirudh.actiondriver;


import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.orangehrmprojectanirudh.base.BaseClass;
import org.orangehrmprojectanirudh.utilities.LoggerManager;
import org.testng.Assert;

public class ActionDriver {
	
	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger=BaseClass.logger;

	
	public ActionDriver(WebDriver driver) {
		this.driver=driver;
		int explicitwait=Integer.parseInt(BaseClass.getProp().getProperty("explicitwait"));
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(explicitwait));

	}
	
	public void isElementbvisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
			logger.info("Element Visable");
		} catch (Exception e) {
			System.out.println("Elements not visible");
			logger.error("Element is not visible"+e.getMessage());
		}

	}
	
	public void isELementClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
			logger.info("Element Clickable");
		} catch (Exception e) {
			System.out.println("Elements not clickable");
			logger.error("Element is not visible"+e.getMessage());
		}
	}
	
	public void click(By by) {
		try {
			isELementClickable(by);
			driver.findElement(by).click();
			logger.info("Clicked on Element");
		} catch (Exception e) {
			logger.error("Not abke to click"+e.getMessage());
		}
	}
	public void enterText(By by,String value) {
		try {
			isElementbvisible(by);
			driver.findElement(by).sendKeys(value);
			logger.info("Entered text");
		} catch (Exception e) {
			System.out.println("Not able to enter text"+e.getMessage());
			logger.error("Not able to send text"+e.getMessage());
		}
	}
	public boolean isDisplayed(By by) {
		try {
			logger.info("Elements is Displayed");
			return locate(by).isDisplayed();
		} catch (Exception e) {
			logger.error("Element is not visible"+e.getMessage());
		}
		return false;
	}
	
	public void compare(By by,String ExpectedValue) {
		try {
			isElementbvisible(by);
			String ActualValue = locate(by).getText();
			Assert.assertEquals(ActualValue, ExpectedValue);
			if(ActualValue!=ExpectedValue) {
				logger.info("Elements matching:"+ActualValue+"equals"+ExpectedValue);
			}else {
				logger.info("Elements not matching:"+ActualValue+"not equals"+ExpectedValue);
			}
		} catch (Exception e) {
			logger.error("Not able to compare"+e.getMessage());
		}
		
	}
	
	public WebElement locate(By by) {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			System.out.println("Not able to locate"+e.getMessage());
		}
		return null;
		
	}
	public String getText(By by) {
		try {
			return locate(by).getText();
		} catch (Exception e) {
			System.out.println("Not able to get the element"+e.getMessage());
		}
		return null;
		
	}

}
