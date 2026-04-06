package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.DriverFactory;
import org.junit.Assert;

public class LoginSteps {

    LoginPage loginPage;

    @Given("user is on login page")
    public void openLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.openLoginPage();
    }

    @When("user enters valid credentials")
    public void enterCredentials() {
        loginPage.login("Admin", "admin123");
    }

    @Then("user should be on dashboard")
    public void validateDashboard() {
        System.out.println("Current URL: " + DriverFactory.getDriver().getCurrentUrl());
        Assert.assertTrue(loginPage.isDashboardDisplayed());
    }
}