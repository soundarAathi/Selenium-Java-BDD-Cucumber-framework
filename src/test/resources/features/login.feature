Feature: SauceDemo login

  Background:
    Given the user opens the SauceDemo login page

  @smoke @positive
  Scenario: Login with valid credentials
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should be navigated to the products page

  @negative
  Scenario: Login with invalid credentials
    When the user logs in with username "invalid_user" and password "wrong_password"
    Then the login error should contain "Username and password do not match"

  @negative
  Scenario: Login with a locked out user
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then the login error should contain "locked out"
