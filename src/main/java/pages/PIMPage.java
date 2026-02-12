package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

import java.time.Duration;

public class PIMPage {
	private WebDriver driver;
    private WebDriverWait wait;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------- Locators ----------
    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By myInfoMenu = By.xpath("//span[text()='My Info']");
    private By addBtn = By.xpath("//button[text()=' Add ']");
    private By firstName = By.name("firstName");
    private By lastName = By.name("lastName");
    private By middleName = By.name("middleName");
    private By employeeIdField = By.xpath("//label[text()='Employee Id']/following::input[1]");
    private By saveBtn = By.xpath("//button[text()=' Save ']");
    private By idSearchField = By.xpath("//label[text()='Employee Id']/following::input[1]");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By tableRow = By.className("oxd-table-card");
    private By editBtn = By.xpath("(//button[@type='button'])[6]");
    private By successToast = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");
    private By deleteIcon = By.xpath("(//button[@type='button'])[7]");  // More specific
    private By confirmDeleteBtn = By.xpath("//button[text()=' Yes, Delete ']");
    private By noRecordsMsg = By.xpath("//span[text()='No Records Found']");
    private By photoUploadTrigger = By.xpath("//img[@class='employee-image']");
    private By addPhotoBtn = By.xpath("(//button[@role='none'])[2]");
    private By profileImgInput = By.xpath("//input[@type='file']");
    private By profileImageVisible = By.xpath("//img[@class='employee-image']");
    private By firstEmployeeCheckbox = By.xpath("//div[@class='oxd-table-card'][1]//input[@type='checkbox']");

    // ---------- Action Methods ----------


    public void navigateToPIM() {
        WaitUtils.waitForClickable(driver, pimMenu);
        driver.findElement(pimMenu).click();
    }
    
    public void navigateToMyInfo() {
        WaitUtils.waitForClickable(driver, myInfoMenu);
        driver.findElement(myInfoMenu).click();
        WaitUtils.waitForLoaderToDisappear(driver);
    }

    public void addNewEmployee(String f, String l) {
        WaitUtils.waitForClickable(driver, addBtn);
        driver.findElement(addBtn).click();
        WaitUtils.waitForVisible(driver, firstName);
        driver.findElement(firstName).sendKeys(f);
        driver.findElement(lastName).sendKeys(l);
    }

    public void clickSave() {
    	WaitUtils.waitForLoaderToDisappear(driver);
        driver.findElement(saveBtn).click();
        WaitUtils.waitForClickable(driver, saveBtn);
        System.out.println("Clicked save.");
        WaitUtils.waitForLoaderToDisappear(driver);
    }

    public String getEmployeeId() {
        WaitUtils.waitForVisible(driver, employeeIdField);
        return driver.findElement(employeeIdField).getAttribute("value");
    }

    public void searchById(String id) {
        WaitUtils.waitForVisible(driver, idSearchField);
        WebElement input = driver.findElement(idSearchField);
        input.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
        input.sendKeys(id);
        driver.findElement(searchBtn).click();
        WaitUtils.waitForLoaderToDisappear(driver);
    }

    public void clickFirstResult() {
        WaitUtils.waitForVisible(driver, tableRow);  // Ensure table is loaded
        WaitUtils.waitForClickable(driver, editBtn);
        driver.findElement(editBtn).click();
        WaitUtils.waitForLoaderToDisappear(driver);
    }
    

    public void enterMiddleName(String m) {
        WaitUtils.waitForVisible(driver, middleName);
        WebElement mNameField = driver.findElement(middleName);
        mNameField.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
        mNameField.sendKeys(m);
    }

    public void uploadPhoto(String filePath) {
    	  navigateToMyInfo();
    	  
        WaitUtils.waitForClickable(driver, photoUploadTrigger);
        driver.findElement(photoUploadTrigger).click();
        
        // Click the "Add" button to open the file dialog
        WaitUtils.waitForClickable(driver, addPhotoBtn);
        driver.findElement(addPhotoBtn).click();
        
        WaitUtils.waitForPresence(driver, profileImgInput);
        driver.findElement(profileImgInput).sendKeys(filePath);
        
        clickSave();
        
    }

    public void selectFirstEmployee() {
        WaitUtils.waitForClickable(driver, firstEmployeeCheckbox);
        driver.findElement(firstEmployeeCheckbox).click();
    }


    public void deleteFirstEmployeeDirectly() {
        WaitUtils.waitForVisible(driver, tableRow);
        // Directly click the delete icon in the first row (no checkbox selection)
        WaitUtils.waitForClickable(driver, deleteIcon);
        driver.findElement(deleteIcon).click();
        WaitUtils.waitForClickable(driver, confirmDeleteBtn);
        driver.findElement(confirmDeleteBtn).click();
        
    }

    // ---------- Validation Methods ----------

    public boolean isSuccessMessageDisplayed() {
        try {
            WaitUtils.waitForVisible(driver, successToast);
            return driver.findElement(successToast).isDisplayed();
        } catch (Exception e) {
            System.out.println("Success message not displayed.");
            return false;
        }
    }

    public boolean isEmployeeInTable(String name) {
            WaitUtils.waitForVisible(driver, tableRow);
            By nameLocator = By.xpath("//div[@class='oxd-table-card'][1]//div[@role='cell'][2]//div[contains(text(),'" + name + "')]");
            WebElement nameElement = driver.findElement(nameLocator);
            return nameElement.isDisplayed();
    }

    public boolean isProfilePhotoDisplayed() {
        try {
            WaitUtils.waitForVisible(driver, profileImageVisible);
            return driver.findElement(profileImageVisible).isDisplayed();
        } catch (Exception e) {
            System.out.println("Profile photo not displayed.");
            return false;
        }
    }

    public boolean isNoRecordsFoundDisplayed() {
        try {
            WaitUtils.waitForVisible(driver, noRecordsMsg);
            return driver.findElement(noRecordsMsg).isDisplayed();
        } catch (Exception e) {
            System.out.println("No records message not displayed.");
            return false;
        }
    }
}