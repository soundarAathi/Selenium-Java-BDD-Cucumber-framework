Feature: SauceDemo shopping cart

  @smoke @regression
  Scenario: Add a product to the shopping cart
    Given the user is logged into SauceDemo with standard credentials
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart should contain 1 item

  @regression
  Scenario: Verify product listing count
    Given the user is logged into SauceDemo with standard credentials
    Then the products page should display 6 products
