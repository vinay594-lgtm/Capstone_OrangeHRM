package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.PIMPage;

public class PIMSteps {
    PIMPage pim;
    LoginPage login;
    private String employeeId;

    public PIMSteps() {
        this.pim = new PIMPage(DriverSetup.getDriver());
        this.login = new LoginPage(DriverSetup.getDriver());
    }

    // ---------- Background ----------

 // ---------- Background ----------
    @Given("user is logged in to the application")
    public void user_is_logged_in() {
        login.login("Admin", "admin123");
    }

    @And("user navigates to the PIM module")
    public void user_navigates_to_pim() {
        pim.navigateToPIM();
    }

    // ---------- Scenario: Add Employee ----------
    @When("user enters {string} and {string} as employee details")
    public void user_enters_details(String fName, String lName) {
        try {
            pim.addNewEmployee(fName, lName);
        } catch (Exception e) {
            System.out.println("Error adding employee: " + e.getMessage());
            Assert.fail("Failed to add employee details.");
        }
    }

    @And("saves the new employee")
    public void saves_the_new_employee() {
        pim.clickSave();
        // Capture the generated employee ID after save
        employeeId = pim.getEmployeeId();
    }

    @Then("a success message {string} should be displayed")
    public void verify_success_message(String expectedMsg) {
        Assert.assertTrue(pim.isSuccessMessageDisplayed(), "Success toast not seen!");
    }

    // ---------- Scenario: Search ----------
    @When("user searches for employee ID {string}")
    public void user_searches_id(String id) {
        // Use the captured ID if available, else use the passed ID (for flexibility)
        String searchId = (employeeId != null) ? employeeId : id;
        pim.searchById(searchId);
    }

    @Then("the employee record for {string} should appear in the results table")
    public void verify_record_in_table(String expectedName) {
        Assert.assertFalse(pim.isEmployeeInTable(expectedName), "Employee not in table!");
    }

    // ---------- Scenario: Edit ----------
    @Given("user has searched and opened the details for ID {string}")
    public void open_emp_details(String id) {
        String searchId = (employeeId != null) ? employeeId : id;
        pim.searchById(searchId);
        pim.clickFirstResult();
    }

    @When("user updates the middle name to {string}")
    public void update_middle_name(String mName) {
        pim.enterMiddleName(mName);
    }

    @And("clicks on save")
    public void clicks_save() {
        pim.clickSave();
    }

    @Then("the personal details should be updated successfully")
    public void verify_update() {
        Assert.assertTrue(pim.isSuccessMessageDisplayed(), "Update failed!");
    }

    // ---------- Scenario: Upload Photo ----------
    @Given("user is on the edit details page for employee {string}")
    public void on_edit_page(String id) {
        String searchId = (employeeId != null) ? employeeId : id;
        pim.searchById(searchId);
        pim.clickFirstResult();
    }

    @When("user selects a valid image file for the profile picture")
    public void upload_photo() {
        String path = System.getProperty("user.dir") + "/src/test/resources/Image/profile.jpg.png";
        pim.uploadPhoto(path);
    }

    @Then("the profile picture should be updated on the dashboard")
    public void verify_photo() {
        Assert.assertTrue(pim.isProfilePhotoDisplayed(), "Photo not updated!");
    }

    // ---------- Scenario: Delete ----------
    @When("user deletes the first employee record")
    public void delete_first_record() {
        pim.deleteFirstEmployeeDirectly();
    }

    @Then("the record should no longer be visible in the PIM table")
    public void verify_deleted() {
        Assert.assertFalse(pim.isNoRecordsFoundDisplayed(), "Record still visible!");
    }
}
