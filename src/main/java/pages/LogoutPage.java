package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {

	 WebDriver driver;

	    public LogoutPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	    private WebElement profileDropdown;

	    @FindBy(xpath = "//a[text()='Logout']")
	    private WebElement logoutOption;

	    public void clickLogout() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	        wait.until(ExpectedConditions.elementToBeClickable(profileDropdown));
	        profileDropdown.click();

	        wait.until(ExpectedConditions.elementToBeClickable(logoutOption));
	        logoutOption.click();
	    }


}
