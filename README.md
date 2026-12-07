# Wipro-Java-Automation-Capstone-project


# Hybrid UI, API & Mobile Test Automation Framework

## Project Overview

The Hybrid UI, API & Mobile Test Automation Framework is an automation testing solution developed using Java and Maven. It integrates web application testing, API testing and mobile application testing into a unified framework.

The framework combines Selenium WebDriver, Cucumber, TestNG, RestAssured and Appium to support automated functional testing across different application platforms.

The framework follows the Page Object Model (POM) design pattern to improve code organisation, reusability and maintainability.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Maven | Build automation and dependency management |
| Selenium WebDriver | Web application automation |
| Page Object Model (POM) | UI test architecture and code organisation |
| Cucumber | Behaviour Driven Development (BDD) |
| TestNG | Test execution and test management |
| RestAssured | REST API automation and validation |
| Appium | Android and mobile application automation |
| Git & GitHub | Version control and project management |

## Framework Architecture

The framework is organised into the following modules:

### 1. Build and Dependency Management – Maven

Maven manages project dependencies, build configuration and test execution. The `pom.xml` file maintains the required libraries and project configurations.

### 2. Web UI Automation – Selenium WebDriver

Selenium WebDriver automates browser-based application testing.

The UI automation module supports:
- Browser launching and navigation.
- Web element identification and interaction.
- Form submission and validation.
- Functional workflow testing.
- Browser session management.

### 3. Page Object Model (POM)

The Page Object Model separates webpage elements and actions from test logic.

Each application page is represented by a dedicated Java class containing its locators and reusable methods. This improves maintainability and reduces code duplication.

### 4. Behaviour Driven Development – Cucumber

Cucumber supports BDD-based test development using Gherkin syntax.

Test scenarios are written using:

- **Given** – Initial application condition.
- **When** – Action performed by the user.
- **Then** – Expected application outcome.

Feature files are connected to Java step definition classes for automated execution.

### 5. Test Execution – TestNG

TestNG manages test execution and supports:
- Test organisation and execution.
- Test annotations.
- Assertions and validation.
- Test suite configuration.
- Integration with Cucumber.

### 6. API Automation – RestAssured

RestAssured is used for REST API functional testing and response validation.

The API automation module supports:
- HTTP GET, POST, PUT, PATCH and DELETE requests.
- Request headers and parameters.
- JSON request and response handling.
- HTTP status code validation.
- Response body assertions.

### 7. Mobile Automation – Appium

Appium provides mobile application automation capabilities using Java.

The mobile automation module is designed to support Android application testing through:
- AndroidDriver.
- UiAutomator2 automation.
- Mobile element identification.
- Application launch and interaction.
- Mobile test execution.

### 8. Reporting and Failure Handling

The reporting module provides test execution information and failure evidence.

It includes:
- Cucumber HTML reports.
- JSON execution reports.
- Scenario execution status.
- Screenshot capture for failed UI scenarios.
- Test execution reports through TestNG and Maven.

## Project Directory Structure

```text
Wipro-Hybrid-Automation/
│
├── pom.xml
├── testng.xml
├── README.md
│
└── src/
    └── test/
        ├── java/
        │   └── com/wipro/automation/
        │       ├── api/
        │       ├── hooks/
        │       ├── mobile/
        │       ├── pages/
        │       ├── runners/
        │       ├── stepdefinitions/
        │       ├── tests/
        │       └── utilities/
        │
        └── resources/
            ├── config/
            └── features/
```

## Test Execution

The project uses Maven for build and test execution.

```bash
mvn clean test
```

## Test Reports

Execution reports are generated under the Maven `target` directory.

- Cucumber HTML Report: `target/cucumber-reports/cucumber.html`
- Cucumber JSON Report: `target/cucumber-reports/cucumber.json`
- TestNG/Surefire Reports: `target/surefire-reports/`

## Project Objective

The primary objective of this framework is to integrate UI automation, API automation and mobile automation into a common testing architecture.

The framework demonstrates the application of automation testing concepts, reusable design patterns, behaviour-driven test scenarios, API validation, mobile automation and structured test reporting using Java-based automation technologies.
