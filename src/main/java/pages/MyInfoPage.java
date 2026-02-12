package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyInfoPage {

	WebDriver driver;

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // My Info menu
    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    // Personal Details fields
    @FindBy(xpath = "//input[@placeholder = 'First Name']")
    private WebElement firstName;

    @FindBy(xpath = "//input[@placeholder = 'Last Name']")
    private WebElement lastName;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    // Contact Details tab
    @FindBy(xpath = "//a[contains(@href,'contactDetails')]")
    private WebElement contactDetailsTab;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[4]")
    WebElement city;
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[5]") WebElement state;

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement profileDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;
    // Actions
    public void clickMyInfo() {
    	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    	    wait.until(ExpectedConditions.elementToBeClickable(myInfoMenu));
        myInfoMenu.click();
    }

    public boolean isMyInfoPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(firstName));
        return firstName.isDisplayed();
    }

    public void updatePersonalDetails(String fName, String lName) {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        wait.until(ExpectedConditions.elementToBeClickable(firstName));
        
        firstName.clear();
        firstName.sendKeys(fName);
        lastName.clear();
        lastName.sendKeys(lName);
    }

    public void saveDetails() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // Wait until loader disappears
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("oxd-form-loader")));
        // Wait until button clickable
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveButton.click();
    }

    public void openContactDetails() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOf(contactDetailsTab));
        contactDetailsTab.click();
    }

    public void updateContactDetails(String cit,String stat) {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(city));
        
        city.clear();
        city.sendKeys(cit);
        state.sendKeys(stat);
    }
    public void logout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(profileDropdown));
        profileDropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }
}
