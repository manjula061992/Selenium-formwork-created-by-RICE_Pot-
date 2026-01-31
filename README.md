# Salesforce Selenium Automation Framework

Enterprise-level Selenium WebDriver automation framework for Salesforce login page testing.

## Technology Stack

- **Selenium**: 4.15.0
- **TestNG**: 7.8.1
- **Java**: 11
- **Maven**: 3.8.1+
- **WebDriverManager**: 5.7.3

## Project Structure

```
SeleniumFramework/
├── pom.xml
├── .gitignore
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/salesforce/
│   │   │       ├── base/
│   │   │       │   └── BaseTest.java
│   │   │       └── pages/
│   │   │           └── LoginPage.java
│   │   └── resources/
│   │       └── testng.xml
│   └── test/
│       └── java/
│           └── com/salesforce/
│               └── tests/
│                   ├── ValidLoginTests.java
│                   └── InvalidLoginTests.java
```

## Features

- **Page Object Model**: Implements PageFactory with @FindBy annotations
- **XPath Selectors**: XPath-only locators for robust element identification
- **Exception Handling**: Structured try-catch blocks in page objects and tests
- **WebDriverWait**: Explicit waits (10s timeout) instead of Thread.sleep()
- **TestNG Framework**: Full test lifecycle with @BeforeTest and @AfterTest annotations
- **Cross-browser Support**: WebDriverManager handles driver setup automatically

## Test Cases

### Valid Login Tests (5 tests)
1. Valid login with correct credentials
2. Login with remember me functionality
3. Valid email format acceptance
4. Password field masking verification
5. Login button clickability

### Invalid Login Tests (8 tests)
1. Invalid email login
2. Incorrect password login
3. Empty email field login
4. Empty password field login
5. Both fields empty login
6. Invalid email format
7. Special characters in password
8. SQL injection attempt

## Installation

```bash
git clone <repository-url>
cd SeleniumFramework
mvn clean install
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test suite
```bash
mvn test -Dtest=ValidLoginTests
mvn test -Dtest=InvalidLoginTests
```

### Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=src/main/resources/testng.xml
```

## Requirements

- JDK 11 or higher
- Maven 3.8.1 or higher
- Chrome browser installed (WebDriverManager handles ChromeDriver)
- Internet connection for downloading dependencies

## Configuration

### Base URL
Update in `BaseTest.java`:
```java
private static final String SALESFORCE_LOGIN_URL = "https://login.salesforce.com/?locale=in";
```

### Wait Timeout
Update in `BaseTest.java`:
```java
private static final int WAIT_TIMEOUT = 10;
```

## Page Object Model Usage

```java
LoginPage loginPage = new LoginPage(driver, wait);
loginPage.login("user@example.com", "password");
```

## Code Standards

- **No Comments**: Self-documenting code
- **No Thread.sleep()**: WebDriverWait for synchronization
- **Exception Handling**: Explicit exception signatures
- **XPath Only**: No CSS selectors or ID-based selectors
- **Page Factory**: @FindBy for element locators
- **Constructor Injection**: WebDriver and WebDriverWait initialization

## License

Proprietary - RICE_Pot Framework

## Author

QA Automation Team
