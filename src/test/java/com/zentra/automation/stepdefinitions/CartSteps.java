package com.zentra.automation.stepdefinitions;

import com.zentra.automation.pages.CartPage;
import com.zentra.automation.pages.InventoryPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class CartSteps {
    private final InventoryPage inventoryPage = new InventoryPage();
    private final CartPage cartPage = new CartPage();

    @Given("the user is logged into SauceDemo with standard credentials")
    public void loginWithStandardUser() {
        String baseUrl = System.getProperty("baseUrl", System.getenv().getOrDefault("BASE_URL", "https://www.saucedemo.com/"));
        String username = System.getProperty("app.username", System.getenv().getOrDefault("APP_USERNAME", "standard_user"));
        String password = System.getProperty("app.password", System.getenv().getOrDefault("APP_PASSWORD", "secret_sauce"));
        new com.zentra.automation.pages.LoginPage().open(baseUrl);
        new com.zentra.automation.pages.LoginPage().login(username, password);
        Assertions.assertEquals("Products", inventoryPage.getPageTitle());
    }

    @When("the user adds {string} to the cart")
    public void addProduct(String productName) {
        inventoryPage.addProductToCart(productName);
        inventoryPage.openCart();
    }

    @Then("the cart should contain {int} item(s)")
    public void verifyCartCount(int expectedCount) {
        Assertions.assertEquals(expectedCount, cartPage.getCartItemCount());
    }

    @Then("the products page should display {int} products")
    public void verifyProductCount(int expectedCount) {
        Assertions.assertEquals(expectedCount, inventoryPage.getProductCount());
    }
}
