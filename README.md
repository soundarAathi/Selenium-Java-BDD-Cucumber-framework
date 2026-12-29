# Selenium Java BDD Cucumber Framework

Maven-based UI automation framework using Java 17, Selenium WebDriver, Cucumber BDD, TestNG and Page Object Model.

## Stack
- Java 17, Maven
- Selenium WebDriver 4
- Cucumber 7 / Gherkin
- TestNG and cucumber-testng
- WebDriverManager

## Structure
```text
src/test/java/io/zentra/automation/
  config/          Configuration reader
  driver/          WebDriver factory
  hooks/           Cucumber lifecycle hooks
  pages/           Page Object Model classes
  runners/         Cucumber TestNG runner
  stepdefinitions/ Step definitions
src/test/resources/
  features/        Gherkin scenarios
  config.properties
```

Run with `mvn clean test`. See the source tree for example login scenarios. Never commit real credentials.