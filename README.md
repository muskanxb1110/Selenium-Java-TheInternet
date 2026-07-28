# Java Selenium Practice

Starter project for learning Selenium WebDriver with Java, Maven, and JUnit 5.

## Prerequisites

- Java 17 or newer
- Maven, either installed globally or downloaded under `.tools/`
- Google Chrome

## Run Tests

```bash
.tools/apache-maven-3.9.16/bin/mvn test
```

If you install Maven globally later, `mvn test` will work too.

The first test runs Chrome in headless mode, opens Selenium's demo web form, and verifies the page title.

## Project Layout

```text
src/test/java/com/example/selenium/
```

Add new browser tests under this package as you practice locators, actions, waits, and assertions.
