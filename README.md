# Selenium POM – OpenCart Test Automation

Automated UI tests for [OpenCart](https://opencart.abstracta.us/) demo store, built with **Selenium WebDriver** and the **Page Object Model** pattern.

## What's tested

- **Login** – valid credentials → account page; invalid credentials → error alert
- **Registration** – full form submission with fake data → success page; skipping the privacy policy checkbox → warning message

## Tech stack

| Tool | Purpose |
|------|---------|
| Java 17+ | Language |
| Selenium WebDriver 4.41 | Browser automation |
| JUnit 5 | Test runner & lifecycle |
| AssertJ | Fluent assertions |
| DataFaker | Random test data generation |
| Maven | Build & dependency management |

## Project structure

```
src/
├── main/java/
│   ├── pageobjects/
│   │   ├── BasePage.java              # WebDriver + PageFactory init
│   │   ├── HomePage.java              # Navigation (My Account menu)
│   │   ├── LoginPage.java             # Email, password, login button
│   │   ├── AccountPage.java           # Post-login verification
│   │   ├── RegistrationPage.java      # Full registration form
│   │   └── SuccessfulRegistrationPage.java
│   └── utils/
│       ├── Waiters.java               # Explicit wait helpers
│       └── Fakers.java                # DataFaker wrapper methods
└── test/java/
    ├── BaseTest.java                  # @BeforeEach / @AfterEach setup
    ├── LoginTest.java                 # Positive + negative login
    └── RegistrationTest.java          # Positive + negative registration
```

## How to run

```bash
# Make sure you have Java 17+ and Maven installed
mvn test
```

Tests run in headless Chrome by default.

## Patterns used

- **Page Object Model** with `PageFactory` and `@FindBy` annotations
- **BasePage** inheritance for shared driver setup
- **BaseTest** with `@BeforeEach` / `@AfterEach` for browser lifecycle
- **Utility classes** for explicit waits and fake data generation
- Both **positive and negative** test scenarios
