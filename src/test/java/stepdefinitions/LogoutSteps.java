package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.LogoutPage;


public class LogoutSteps {

    WebDriver driver = DriverSetup.getDriver();
    LogoutPage logoutPage = new LogoutPage(driver);

    // For: When user clicks logout option
    @When("user clicks logout option")
    public void user_clicks_logout_option() {
        logoutPage.clickLogout();
    }

    // For: When user click logout option (without 's')
    @When("user click logout option")
    public void user_click_logout_option() {
        logoutPage.clickLogout();
    }

    @Then("login page should be displayed")
    public void login_page_should_be_displayed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    @When("user tries to access application URL")
    public void user_tries_to_access_application_url() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Then("user should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }
}
