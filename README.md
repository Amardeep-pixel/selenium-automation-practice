# Selenium Automation Practice Project

This project contains Selenium WebDriver automation scripts written in Java, built for practice on the [SauceDemo](https://www.saucedemo.com) demo e-commerce website.

## Tech Stack
- Java 11
- Selenium WebDriver 4.x
- TestNG
- Maven
- Page Object Model (POM)
- WebDriverManager

## Project Structure
```
src/test/java/
│
├── base/
│   └── BaseTest.java        # Driver setup and teardown
│
├── pages/
│   ├── LoginPage.java       # Login page locators and actions
│   └── ProductsPage.java    # Products page locators and actions
│
└── tests/
    ├── LoginTest.java        # Login test cases
    └── CartTest.java         # Cart test cases
```

## Test Cases Covered
- Valid login with correct credentials
- Login with wrong password — error message check
- Login with empty username — error message check
- Locked out user login — error message check
- Add item to cart and verify cart count

## How to Run
1. Make sure Java 11 and Maven are installed
2. Clone this repo
3. Run: `mvn test`

Or run the TestNG XML suite directly from your IDE.

## Notes
- No manual ChromeDriver download needed — WebDriverManager handles it automatically
- Tests run on Chrome browser
