package stepdefinitions;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	
	@Before
	public void setup() {
		String browser = System.getProperty("browser", "chrome");
		String headless = System.getProperty("headless", "false");
		DriverSetup.initDriver(browser, Boolean.parseBoolean(headless));
		
		DriverSetup.getDriver().get("https://opensource-demo.orangehrmlive.com/");
	}
	
	@After
	public void tearDown() {
		DriverSetup.quitDriver();
	}
}
