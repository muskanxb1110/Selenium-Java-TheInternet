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
```

Each test class targets a specific interactive page on the-internet.herokuapp.com (dynamic waits, JavaScript alerts, iframes, file upload, dropdowns, checkboxes).
