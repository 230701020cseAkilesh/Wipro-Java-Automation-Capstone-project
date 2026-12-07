package com.wipro.automation.stepdefinitions;

import com.wipro.automation.pages.LoginPage;
import com.wipro.automation.utilities.ConfigReader;
import com.wipro.automation.utilities.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("the user opens the demo shopping website")
    public void openWebsite() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open(ConfigReader.get("ui.baseUrl", "https://www.saucedemo.com/"));
    }

    @When("the user logs in with valid demo credentials")
    public void loginWithValidCredentials() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Then("the products page should be displayed")
    public void verifyProductsPage() {
        Assert.assertTrue(loginPage.isProductsPageDisplayed(),
                "Products page was not displayed after login");
    }
}
