# Enterprise-Grade Selenium POM Framework

This repository contains a comprehensive, enterprise-grade test automation framework built with Selenium, Java, TestNG, and Sauce Labs. It includes a rich set of features designed for robustness, maintainability, and scalability.

## 🚀 Core Features

| Feature                       | Description                                                                                                                              |
| ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| **Page Object Model (POM)**   | Organizes UI elements and interactions into reusable, easy-to-maintain classes.                                                          |
| **Layered Architecture**      | Separates locators, page objects, and business logic (`pageLocators`, `pageObjects`, `pageFunctions`) for maximum maintainability.          |
| **Sauce Labs Integration**    | Run tests on a cloud-based grid with a thread-safe `DriverFactory`.                                                                      |
| **ExtentReports**             | Generates beautiful, detailed HTML test reports with screenshots on failure.                                                             |
| **Data-Driven Testing**       | Uses TestNG's `DataProvider` and a `TestDataUtil` to run tests with multiple data sets.                                                  |
| **Advanced Utilities**        | Includes helpers for explicit waits (`WaitUtils`), browser interactions (`BrowserUtil`), data faking (`DataFakerUtil`), and more.            |
| **Retry Logic**               | Automatically retries flaky tests to improve test stability.                                                                             |
| **Business Flow Modules**     | Encapsulates complex business workflows into reusable modules (e.g., `CheckoutModule`).                                                  |

## 📂 Project Structure

```
selenium-java-saucelabs-pom-framework-e2e/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── base/
│   │       │   └── BaseTest.java
│   │       ├── dsl/
│   │       │   └── FluentWaitHelper.java
│   │       ├── modules/
│   │       │   └── CheckoutModule.java
│   │       ├── pageFunctions/
│   │       ├── pageLocators/
│   │       ├── pageObjects/
│   │       └── utils/
│   ├── test/
│   │   └── java/
│   │       ├── listeners/
│   │       │   └── TestListener.java
│   │       └── tests/
│
├── resources/
│   ├── config.properties
│   └── testdata.properties
│
├── testng.xml
├── pom.xml
├── .gitignore
└── README.md
```

## 🛠️ Getting Started

### 1. Install Dependencies

Make sure you have Maven installed. Then, run the following command to download all the required dependencies from `pom.xml`:

```bash
mvn clean install
```

### 2. Configure Your Credentials

Open `resources/config.properties` and fill in your Sauce Labs username and access key:

```properties
base.url=https://www.saucedemo.com/
browser=chrome
platform=Windows 10
version=latest
sauce.username=YOUR_SAUCE_USERNAME
sauce.accesskey=YOUR_SAUCE_ACCESS_KEY
```

### 3. Run Tests

You can run tests directly from your IDE or via the terminal:

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### 4. View Reports

After the test execution is complete, you can find the reports in the following locations:

*   **Screenshots (on failure):** `/screenshots/`
*   **Extent HTML Report:** `/test-output/ExtentReport.html`

## 🌟 Optional Next Steps

| Task                            | Benefit                                           |
| ------------------------------- | ------------------------------------------------- |
| **Push to GitHub**              | For version control, collaboration, and backup.   |
| **Enable GitHub Actions (CI/CD)** | To automatically run tests on every code push.    |
| **Add Allure Reporting**        | For even more detailed and interactive reports.   |
| **Dockerize the Framework**     | To run tests in a consistent, containerized environment. |
| **Integrate Slack/Email Alerts**| To get notified immediately on test failures.     |
