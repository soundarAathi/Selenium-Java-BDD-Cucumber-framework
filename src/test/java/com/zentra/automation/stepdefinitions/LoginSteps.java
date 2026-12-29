package com.zentra.automation.stepdefinitions;

import com.zentra.automation.driver.DriverFactory;
import com.zentra.automation.pages.InventoryPage;
import com.zentra.automation.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final InventoryPage inventoryPage = new InventoryPage();

    private String baseUrl() {
        return System.getProperty("baseUrl", System.getenv().getOrDefault("BASE_URL", "https://www.saucedemo.com/"));
    }

    @Given("the user opens the SauceDemo login page")
    public void openLoginPage() {
        loginPage.open(baseUrl());
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should be navigated to the products page")
    public void verifyProductsPage() {
        Assertions.assertEquals("Products", inventoryPage.getPageTitle());
        Assertions.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("inventory.html"));
    }

    @Then("the login error should contain {string}")
    public void verifyLoginError(String expectedMessage) {
        Assertions.assertTrue(loginPage.getErrorMessage().contains(expectedMessage),
            "Expected error to contain: " + expectedMessage);
    }
}
