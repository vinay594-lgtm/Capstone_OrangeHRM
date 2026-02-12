package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	By username = By.name("username");
	By password = By.name("password");
	By loginbtn = By.xpath("//button[@type ='submit']");
	By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
	By adminMenu = By.xpath("//span[text()='Admin']");
	By errormsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
	By requiredMsg = By.xpath("//span[text()='Required']");
	By forgotpasswordlink = By.xpath("//p[text()='Forgot your password? ']");
	
	public void waitForLoginPage() {
		WaitUtils.waitForVisible(driver, username);
	}
	public void login(String user, String pass) {
		waitForLoginPage();
		
		driver.findElement(username).clear();
		driver.findElement(username).sendKeys(user);
		
		driver.findElement(password).clear();
		driver.findElement(password).sendKeys(pass);
		
		driver.findElement(loginbtn).click();
	}
	
	public boolean isDashboardLoaded() {
	    WaitUtils.waitForVisible(driver, adminMenu);
	    return driver.findElement(adminMenu).isDisplayed();
	}
	 public boolean isErrorMessageDisplayed() {
	        WaitUtils.waitForVisible(driver, errormsg);
	        return driver.findElement(errormsg).isDisplayed();
	    }
	public String GetErrormessage() { 
		 WaitUtils.waitForVisible(driver, errormsg);
		return driver.findElement(errormsg).getText();
		} 
	public boolean isRequiredMessageDisplayed() {
		WaitUtils.waitForPresence(driver, requiredMsg);
	    return driver.findElements(requiredMsg).size() > 1;
	}
	public void clickLoginOnly() {
	    WaitUtils.waitForVisible(driver, loginbtn);
	    driver.findElement(loginbtn).click();
	}

	public void waitForDashboard() {
	    WaitUtils.waitForVisible(driver, dashboardHeader);
	}

	public boolean isUsernameDisplayed() { 
		waitForLoginPage();
		return driver.findElement(username).isDisplayed(); 
		} 
	public boolean isPasswordDisplayed() {
		waitForLoginPage();
		return driver.findElement(password).isDisplayed();
		} 
	public boolean isLoginbuttonDisplayed() { 
		waitForLoginPage();
		return driver.findElement(loginbtn).isDisplayed();
		} 
	public boolean isForgotpasswordDisplayed() { 
		waitForLoginPage();
		return driver.findElement(forgotpasswordlink).isDisplayed(); 
		} 
	public void clickForgotpassword() { 
		WaitUtils.waitForVisible(driver, forgotpasswordlink);
		driver.findElement(forgotpasswordlink).click(); 
		}
}
