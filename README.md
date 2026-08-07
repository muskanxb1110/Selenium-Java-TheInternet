# Selenium-Java-TheInternet

Selenium WebDriver test automation for the-internet.herokuapp.com, built with Java, Maven, and JUnit 5.

## Prerequisites

- Java 25
- Maven (installed globally, or use the wrapper: see below)
- Google Chrome

## Setup

Clone the repo. Maven Wrapper is included, so a separate Maven installation is not required.

## Run Tests

```bash
./mvnw test
```

WebDriverManager handles downloading the correct ChromeDriver version automatically, no manual driver setup needed.

Tests run Chrome in headless mode by default.

## Project Layout

```text
src/test/java/com/example/theinternet/
├── pageobjects/   → Selenium locators
├── pages/         → page interaction methods
└── tests/         → test logic
```

## Framework Design

This project follows the Page Object Model (POM) design pattern:

- **pageobjects/** → centralized Selenium locators
- **pages/** → reusable page interaction methods
- **tests/** → test scenarios and assertions

## Test Coverage

8 automated tests covering common Selenium WebDriver scenarios:
- **Checkboxes**: verifies initial checkbox states and checkbox toggling behavior
- **Dropdown**: verifies initial dropdown state and dropdown option selection
- **A/B Testing**: verifies page loading and validates expected page variations are displayed
- **JavaScript Alerts**: verifies initial page load and result text for JS alert, confirm (Ok/Cancel), and prompt interactions 
- **Frames**: verifies iframe editor loading, read-only warning handling, iframe content validation, and nested frame navigation
- **File Upload**: verifies file selection, upload submission, and uploaded file validation