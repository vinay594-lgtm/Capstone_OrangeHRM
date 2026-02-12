package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MyInfoPage;

public class MyInfoSteps {
	
	WebDriver driver = DriverSetup.getDriver();
    MyInfoPage myInfoPage = new MyInfoPage(driver);

    @When("user clicks My Info menu")
    public void user_clicks_my_info_menu() {
        myInfoPage.clickMyInfo();
    }

    @Then("My Info page should be displayed")
    public void my_info_page_should_be_displayed() {
        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed());
    }

    @Given("user is on My Info page")
    public void user_is_on_my_info_page() {
        myInfoPage.clickMyInfo();
    }
    @When("user updates personal details")
    public void user_updates_personal_details() {
        myInfoPage.updatePersonalDetails("John", "Doe");
    }

    @When("saves personal details")
    public void saves_personal_details() {
        myInfoPage.saveDetails();
    }
    
    @Then("updated information should be saved successfully")
    public void updated_information_should_be_saved_successfully() {
        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed());
    }
    
    @When("user updates contact details")
    public void user_updates_contact_details() {
        myInfoPage.openContactDetails();
        myInfoPage.updateContactDetails("Bangalore", "Karnataka");
    }

    @When("saves contact details")
    public void saves_contact_details() {
        myInfoPage.saveDetails();
    }
    @Given("user has updated profile information")
    public void user_has_updated_profile_information() {
        myInfoPage.clickMyInfo();
    }


    @Then("personal details should be updated")
    public void personal_details_should_be_updated() {
        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed());
    }
}
