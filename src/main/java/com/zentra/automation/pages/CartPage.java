package com.zentra.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By cartItems = By.cssSelector(".cart_item");
    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_contents_container")));
        return driver.findElements(cartItems).size();
    }
}
