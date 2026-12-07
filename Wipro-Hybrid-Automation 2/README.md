# Hybrid UI + API + Mobile Test Automation Framework

A Java 17 and Maven training capstone demonstrating a hybrid automation framework using Selenium WebDriver, Page Object Model, Cucumber, TestNG, RestAssured and Appium.

> **Important status note:** This repository is a starter implementation. API and browser tests require internet access. The Appium example is intentionally disabled until an Android emulator/device and Appium server are configured. Run the tests in your environment and update this README with the actual results before evaluation. Do not claim a test passed unless you have run it.

## Technology stack

- Java 17
- Maven
- Selenium WebDriver + Page Object Model
- Cucumber BDD + TestNG runner
- RestAssured for API checks
- Appium Java Client for Android mobile automation
- Cucumber HTML/JSON reports and screenshot-on-failure hook

## Project structure

```text
src/test/java/com/wipro/automation/
  api/             RestAssured API tests
  hooks/           Cucumber setup/teardown and failure screenshots
  mobile/          Appium Android example
  pages/           Selenium Page Object classes
  runners/         Cucumber + TestNG runner
  stepdefinitions/ Cucumber Java steps
  tests/           Additional TestNG tests
  utilities/       Driver and configuration helpers
src/test/resources/
  features/        Gherkin scenarios
  config/          Test properties
```

## Prerequisites

1. Install JDK 17.
2. Install Maven 3.8+.
3. Install Google Chrome for the UI example.
4. For mobile testing, install Android Studio/Android SDK, create an Android emulator, and install Appium 2 with the UiAutomator2 driver.

Check installations:

```bash
java -version
mvn -version
```

## Run the project

From the project root:

```bash
mvn clean test
```

The API test calls the public JSONPlaceholder demo API. The UI scenario uses the public SauceDemo demo website and its documented sample login. Network access is required.

Cucumber reports are written under:

- `target/cucumber-reports/cucumber.html`
- `target/cucumber-reports/cucumber.json`

TestNG/Surefire output is under `target/surefire-reports/`.

## Mobile test setup

The Appium sample is disabled by default so that the standard suite does not fail when no emulator is configured.

1. Start Appium server, normally at `http://127.0.0.1:4723`.
2. Start an Android emulator or connect a test device.
3. Set the environment variables `APPIUM_SERVER_URL`, `ANDROID_DEVICE_NAME`, and `ANDROID_APP_PATH`.
4. Review `mobile/AndroidSmokeTest.java`, enable the TestNG test, and run it separately after providing a valid APK path.

This starter does not include an APK. Use an application that you are authorised to test.

## Framework design

- **POM:** `LoginPage` keeps page locators and page actions separate from test steps.
- **BDD:** `login.feature` describes behaviour in Given/When/Then.
- **Cucumber + TestNG:** `RunCucumberTest` executes feature scenarios through TestNG.
- **API:** `UserApiTest` demonstrates GET request and response assertions with RestAssured.
- **Failure handling:** Cucumber hook captures a browser screenshot on a failed scenario when a driver is active.
- **Mobile:** `AndroidSmokeTest` shows Appium Android driver setup; device configuration is environment-specific.

## Before submission

- Run `mvn clean test` and confirm the actual result.
- Add screenshots of real test execution if requested.
- Update this README with your environment and genuine results.
- Do not commit passwords, tokens, private URLs or personal data.
