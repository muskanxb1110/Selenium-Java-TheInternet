# Selenium-Java-TheInternet

Selenium WebDriver test automation for the-internet.herokuapp.com, built with Java, Maven, and JUnit 5.

## Prerequisites

- Java 25
- Maven (installed globally, or use the wrapper: see below)
- Google Chrome

## Setup

Clone the repo. No local Maven install required, the Maven Wrapper handles it.

## Run Tests

```bash
./mvnw test
```

WebDriverManager handles downloading the correct ChromeDriver version automatically, no manual driver setup needed.

Tests run Chrome in headless mode by default.

## Project Layout

```text
src/test/java/com/example/theinternet/
├── pageobjects/   → selectors
├── pages/         → page interaction methods
└── tests/         → test logic
```

## Coverage

- **Checkboxes**: verifies initial checkbox states and checkbox toggling behavior
- **Dropdown**: verifies initial dropdown state and dropdown option selection
- **A/B Testing**: verifies initial page load and expected page header/content are displayed
- **JavaScript Alerts**: verifies initial page load and result text for JS alert, confirm (Ok/Cancel), and prompt interactions 
- **Frames**: verifies iFrame editor loading, popup handling, iframe content validation, and nested frame navigation
- **File Upload**: verifies file selection, upload completion, and uploaded filename validation