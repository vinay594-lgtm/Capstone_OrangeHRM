package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class AdminPage {

	WebDriver driver;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    // -------- Locators --------

    By adminMenu = By.xpath("//span[text()='Admin']");
    By pageHeader = By.xpath("//h6[text()='Admin']");

    By usernameSearch = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    By searchBtn = By.xpath("//button[@type='submit']");
    By resetBtn = By.xpath("//button[text()=' Reset ']");

    By addBtn = By.xpath("//button[text()=' Add ']");
    By userRoleDropdown = By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'select-text')]");
    By employeeName = By.xpath("//input[contains(@placeholder,'Type for hints')]");
    By newUsername = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    By password = By.xpath("//label[text()='Password']/../following-sibling::div/input");
    By confirmPassword = By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input");
    By saveBtn = By.xpath("//button[@type='submit']");
    private By deleteIcon = By.xpath("(//button[@type='button'])[7]");

    By deleteBtn = By.xpath("//button[@class='oxd-icon-button oxd-table-cell-action-space'][1]");

    // -------- Actions --------

    public void clickAdminMenu() {
        WaitUtils.waitForVisible(driver, adminMenu);
        driver.findElement(adminMenu).click();
    }

    public boolean isAdminPageDisplayed() {
        WaitUtils.waitForVisible(driver, pageHeader);
        return driver.findElement(pageHeader).isDisplayed();
    }

    public void searchUser(String username) {
        WaitUtils.waitForVisible(driver, usernameSearch);
        driver.findElement(usernameSearch).clear();
        driver.findElement(usernameSearch).sendKeys(username);
        driver.findElement(searchBtn).click();
    }

    public void clickAddUser() {
        WaitUtils.waitForVisible(driver, addBtn);
        driver.findElement(addBtn).click();
    }

    public void addNewUser(String uname, String empName, String pwd) {
        WaitUtils.waitForVisible(driver, employeeName);
        driver.findElement(employeeName).sendKeys(empName);

        driver.findElement(newUsername).sendKeys(uname);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(pwd);

        driver.findElement(saveBtn).click();
    }

    public void deleteUser() {
        WaitUtils.waitForVisible(driver, deleteIcon);
        driver.findElement(deleteIcon).click();
        WaitUtils.waitForVisible(driver, deleteBtn);
        driver.findElement(deleteBtn).click();
    }
}
