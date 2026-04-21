package org.orangehrmprojectanirudh.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.orangehrmprojectanirudh.actiondriver.ActionDriver;
import org.orangehrmprojectanirudh.utilities.LoggerManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	
	protected static Properties prop;
	
	//Commented because of parallel execution we will assign the variable like threadlocal
//	protected static WebDriver driver;
//	protected static ActionDriver actionDriver;
	
	protected static ThreadLocal<WebDriver>driver=new ThreadLocal<>();
	protected static ThreadLocal<ActionDriver>actionDriver=new ThreadLocal<>();	
	public static final Logger logger=LoggerManager.getLogger(BaseClass.class);
	
	@BeforeSuite
	public void loadConfig() throws IOException {
		prop=new Properties();
		FileInputStream fis=new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
	}
	
	private void launchBrowser() {
		String browser=prop.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome")) {
//			driver=new ChromeDriver();
			driver.set(new ChromeDriver());
		}else if(browser.equalsIgnoreCase("firefox")) {
//			driver=new FirefoxDriver();
			driver.set(new FirefoxDriver());
		}else if(browser.equalsIgnoreCase("edge")) {
//			driver=new EdgeDriver();
			driver.set(new EdgeDriver());
		}else {
			throw new IllegalArgumentException("Invalid browser passed:"+browser);
		}
	}
	
	private void configureBrowser() {
		
		int implicitwait=Integer.parseInt(prop.getProperty("implicitwait"));
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitwait));
		
		driver.get().manage().window().maximize();
		
		driver.get().get(prop.getProperty("url"));
				
	}
	@BeforeMethod
	public void setup() {
		System.out.println("steup is loaded for:- "+this.getClass().getSimpleName());
		launchBrowser();
		configureBrowser();
		
		//singleton design pattern class level actiondriver
		
//		actionDriver=new ActionDriver(driver.get());
		actionDriver.set(new ActionDriver(driver.get()));
		
	}
	@AfterMethod
	public void tearDown() {
		try {
			if(driver.get()!=null) {
				driver.get().quit();
			}
		} catch (Exception e) {
			System.out.println("Not abke to quit the browser"+e.getMessage());
		}
	}
	
	public WebDriver getDriver() {
		return driver.get();
	}
	
	public static ActionDriver getActionDriver() {
		return actionDriver.get();
	}
	
	public static Properties getProp() {
		return prop;
	}

}
