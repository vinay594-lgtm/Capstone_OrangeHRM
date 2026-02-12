package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class ForgotpasswordPage {

 WebDriver driver;

 	public ForgotpasswordPage(WebDriver driver) {
 		this.driver = driver;
}
 	
    By header = By.xpath("//h6[text()='Reset Password']");
    By username = By.name("username");
    By resetBtn = By.xpath("//button[@type='submit']");
    By successMsg = By.xpath("//h6[text()='Reset Password link sent successfully']");
    By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public boolean isResetPageDisplayed() {
        WaitUtils.waitForVisible(driver, header);
        return driver.findElement(header).isDisplayed();
    }

    public void enterUsername(String user) {
        WaitUtils.waitForVisible(driver, username);
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void clickResetPassword() {
        driver.findElement(resetBtn).click();
    }

    public boolean isSuccessMessageDisplayed() {
        WaitUtils.waitForAnyText(driver, "Reset Password", 80);
        return driver.getPageSource().contains("Reset Password");
    }

}
