# Selenium Java BDD Cucumber Maven Framework

A sample enterprise-style UI automation framework using **Java 17, Selenium WebDriver, Cucumber BDD and Maven**. The demo application is [SauceDemo](https://www.saucedemo.com/).

## Technology stack

- Java 17
- Selenium WebDriver 4
- Cucumber 7 (Gherkin)
- Maven
- JUnit Platform Suite
- WebDriverManager
- Cucumber HTML, JSON and JUnit reports
- GitHub Actions CI

## Project structure

```text
├── .github/workflows/maven.yml
├── src
│   ├── main/java/com/zentra/automation/pages
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   ├── InventoryPage.java
│   │   └── CartPage.java
│   └── test
│       ├── java/com/zentra/automation
│       │   ├── driver/DriverFactory.java
│       │   ├── hooks/Hooks.java
│       │   ├── runner/RunCucumberTest.java
│       │   └── stepdefinitions
│       │       ├── LoginSteps.java
│       │       └── CartSteps.java
│       └── resources
│           ├── features/login.feature
│           ├── features/cart.feature
│           ├── cucumber.properties
│           └── extent.properties
├── pom.xml
└── .gitignore
```

## Prerequisites

- JDK 17+
- Apache Maven 3.8+
- Chrome, Firefox or Microsoft Edge browser

## Clone and install

```bash
git clone https://github.com/soundarAathi/Selenium-Java-BDD-Cucumber-framework.git
cd Selenium-Java-BDD-Cucumber-framework
mvn clean test
```

WebDriverManager downloads the matching browser driver when required. The browser must be installed on the machine.

## Run tests

```bash
# Run all Cucumber scenarios in Chrome
mvn clean test

# Run headless Chrome
mvn clean test -Dheadless=true

# Run with Firefox
mvn clean test -Dbrowser=firefox

# Run with Microsoft Edge
mvn clean test -Dbrowser=edge

# Run a selected Cucumber tag
mvn clean test -Dcucumber.filter.tags="@smoke"
mvn clean test -Dcucumber.filter.tags="@regression"

# Override the application URL
mvn clean test -DbaseUrl="https://www.saucedemo.com/"
```

## Test credentials and configuration

The public SauceDemo practice account is used by default:
- Username: `standard_user`
- Password: `secret_sauce`

For a different test environment, supply credentials through environment variables `APP_USERNAME` and `APP_PASSWORD`. The cart step definitions use those environment variables. Set `BASE_URL` or pass `-DbaseUrl=...` to override the target URL. Avoid committing real credentials or customer data.

## Framework design

- **DriverFactory:** ThreadLocal WebDriver lifecycle and browser selection.
- **Page Object Model:** Locators and UI actions remain in page classes.
- **Feature files:** Business-readable Gherkin scenarios.
- **Step definitions:** Connect Gherkin steps to page-object actions.
- **Hooks:** Initialize and quit the browser, attach failure screenshots.
- **Runner:** JUnit Platform Suite discovers Cucumber features and configures reporting.

## Reports

After execution, reports are generated under `target/`:
- `cucumber-report.html`
- `cucumber.json`
- `cucumber.xml`

## CI

GitHub Actions runs Maven tests on pushes and pull requests to `main` or `master`, and supports manual execution. Reports are uploaded as workflow artifacts.

## Adding new scenarios

1. Add business scenarios in `src/test/resources/features/`.
2. Implement matching step definitions under `stepdefinitions/`.
3. Keep selectors and page interactions inside page objects under `src/main/java/.../pages/`.
4. Use explicit waits and stable locators; avoid fixed Thread.sleep calls.
5. Add tags such as `@smoke` or `@regression` for suite selection.

This is a learning/demo framework for SauceDemo. Validate dependencies and run the suite in your environment before adopting it for production applications.
