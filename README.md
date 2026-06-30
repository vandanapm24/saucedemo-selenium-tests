# Selenium + TestNG Automation Framework

This is a test automation framework I built for the [SauceDemo](https://www.saucedemo.com/) practice website using Java, Selenium, TestNG, and the Page Object Model (POM) design pattern. It covers login, adding items to a cart, and the full checkout process.

## What it uses

- Java + Selenium WebDriver for browser automation
- TestNG for running and organizing the tests
- Maven for managing dependencies
- Apache POI for reading test data from Excel
- ExtentReports for generating a nice HTML report after each run

## What it does

- **Logs in and tests the cart and checkout flow** on SauceDemo
- **Works across browsers** — just change one line in a settings file to switch between Chrome, Firefox, or Edge
- **Takes a screenshot automatically** after every test, pass or fail
- **Builds an HTML report** at the end of each run, with screenshots included
- **Reads some test data from Excel files**, so the same test can run with different usernames or checkout details without copy-pasting code
- **Uses the Page Object Model (POM)**, meaning each web page (login, cart, checkout) has its own class that holds the locators and actions for that page, separate from the actual test logic — this is the standard "TestNG + POM" pattern used in most real Selenium frameworks

## How it's organized

```
selenium-java-framework
├── pom.xml                     → project dependencies
├── testng.xml                  → runs all the tests together
├── src/main/java/com/framework
│   ├── config       → reads settings from config.properties
│   ├── driver        → opens the browser (Chrome/Firefox/Edge)
│   ├── base           → shared setup/teardown for every test
│   ├── pages           → one class per web page (LoginPage, CartPage, CheckoutPage) - this is the POM layer
│   ├── listeners        → takes screenshots and logs results to the report
│   └── utils              → report setup, Excel reading
├── src/main/resources
│   └── config.properties    → URL, login credentials, browser choice
├── src/test/java/com/tests/web
│   ├── LoginTest.java
│   ├── CartTest.java
│   └── CheckoutTest.java
├── src/test/resources
│   ├── LoginData.xlsx
│   └── CheckoutData.xlsx
└── screenshots/              → saved automatically after each run
```

## How to run it

- **Run everything:** right-click `testng.xml` → Run As → TestNG Suite
- **Run one test file:** right-click that file → Run As → TestNG Test
- **Switch browsers:** open `config.properties` and change `browser=chrome` to `firefox` or `edge`

## What you get after a run

- `test-report.html` — open it in any browser to see a full pass/fail report with screenshots
- `screenshots/` — a picture for every test that ran

## Why I built it this way

I built this framework step by step to actually understand how each piece works, instead of copying a ready-made template. I started with a single basic test, then added a reusable base class, multi-browser support, page objects, screenshots, HTML reporting, and finally data-driven tests using Excel.

Along the way I ran into and fixed some real issues — a Chrome popup warning about a leaked password that was blocking clicks, Excel reading some values as numbers instead of text, and timing issues where Selenium tried to find an element before the page had fully loaded.