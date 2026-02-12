package stepdefinitions;

import org.testng.Assert;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ForgotpasswordPage;
import pages.LoginPage;

public class ForgotPasswordSteps {

	LoginPage loginPage;
    ForgotpasswordPage forgotPasswordPage;

    @Given("user is on forgot password page")
    public void user_is_on_forgot_password_page() {
        user_clicks_forgot_password_link();
    }

    @When("user clicks forgot password link")
    public void user_clicks_forgot_password_link() {
        loginPage = new LoginPage(DriverSetup.getDriver());
        loginPage.clickForgotpassword();
        forgotPasswordPage = new ForgotpasswordPage(DriverSetup.getDriver());
    }

    @Then("reset password page should be displayed")
    public void reset_password_page_should_be_displayed() {
        Assert.assertTrue(
            forgotPasswordPage.isResetPageDisplayed(),
            "Reset Password page is not displayed"
        );
    }

    @When("user enters valid username")
    public void user_enters_valid_username() {
        forgotPasswordPage.enterUsername(ConfigLoader.USERNAME);
    }

    @When("clicks reset password button")
    public void clicks_reset_password_button() {
        forgotPasswordPage.clickResetPassword();
    }

    @Then("reset confirmation message should be displayed")
    public void reset_confirmation_message_should_be_displayed() {
        Assert.assertTrue(
            forgotPasswordPage.isSuccessMessageDisplayed(),
            "Reset confirmation message not displayed"
        );
    }
    @When("user enters invalid username")
    public void user_enters_invalid_username() {
        forgotPasswordPage.enterUsername("invalidUser123");
    }

    @Given("user has submitted valid username for reset")
    public void user_has_submitted_valid_username_for_reset() {
        user_is_on_forgot_password_page();
        forgotPasswordPage.enterUsername(ConfigLoader.USERNAME);
        forgotPasswordPage.clickResetPassword();
    }
    @Then("success message should be displayed")
    public void success_message_should_be_displayed() {
        Assert.assertTrue(
            forgotPasswordPage.isSuccessMessageDisplayed(),
            "Success message not displayed after password reset"
        );
    }

}
