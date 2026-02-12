package stepdefinitions;

import org.testng.Assert;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class Loginsteps {
	
	
	    private LoginPage loginPage;

	    /* ---------- GIVEN ---------- */

	    @Given("user is on login page")
	    public void user_is_on_login_page() {
	        loginPage = new LoginPage(DriverSetup.getDriver());
	        DriverSetup.getDriver().get("https://opensource-demo.orangehrmlive.com/");
	        loginPage.waitForLoginPage();
	    }

	    /* ---------- WHEN ---------- */

	    @When("user enters valid username and valid password")
	    public void user_enters_valid_username_and_valid_password() {
	        loginPage.login(ConfigLoader.USERNAME, ConfigLoader.PASSWORD);
	    }

	    @When("user enters invalid username and valid password")
	    public void user_enters_invalid_username_and_valid_password() {
	        loginPage.login("InvalidUser", ConfigLoader.PASSWORD);
	    }

	    @When("user enters valid username and invalid password")
	    public void user_enters_valid_username_and_invalid_password() {
	        loginPage.login(ConfigLoader.USERNAME, "wrongPassword");
	    }

	    @When("user clicks login button without entering credentials")
	    public void user_clicks_login_without_credentials() {
	        loginPage.clickLoginOnly();
	    }

	    @When("user enters invalid credentials")
	    public void user_enters_invalid_credentials() {
	        loginPage.login("test", "test");
	    }

	    /* ---------- THEN ---------- */

	    @Then("user should be navigated to dashboard")
	    public void user_should_be_navigated_to_dashboard() {
	        Assert.assertTrue(
	                DriverSetup.getDriver().getCurrentUrl().contains("dashboard"),
	                "Dashboard page is not displayed"
	        );
	    }

	    @Then("error message should be displayed")
	    public void error_message_should_be_displayed() {
	        Assert.assertTrue(
	                loginPage.GetErrormessage().length() > 0,
	                "Error message not displayed"
	        );
	    }

	    @Then("validation message should be displayed")
	    public void validation_message_should_be_displayed() {
	        Assert.assertTrue(
	                loginPage.isRequiredMessageDisplayed(),
	                "Required validation message not displayed"
	        );
	    }

	    @Then("proper error message should be shown")
	    public void proper_error_message_should_be_shown() {
	        Assert.assertTrue(
	                loginPage.GetErrormessage().contains("Invalid"),
	                "Proper error message not shown"
	        );
	    }

	    /* ---------- UI VALIDATION ---------- */

	    @Then("username field should be visible")
	    public void username_field_should_be_visible() {
	        Assert.assertTrue(loginPage.isUsernameDisplayed());
	    }

	    @Then("password field should be visible")
	    public void password_field_should_be_visible() {
	        Assert.assertTrue(loginPage.isPasswordDisplayed());
	    }

	    @Then("login button should be visible")
	    public void login_button_should_be_visible() {
	        Assert.assertTrue(loginPage.isLoginbuttonDisplayed());
	    }

	    @Then("forgot password link should be visible")
	    public void forgot_password_link_should_be_visible() {
	        Assert.assertTrue(loginPage.isForgotpasswordDisplayed());
	    }
	}

