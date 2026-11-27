# IPL Website Automation Testing Framework

## Project Overview

This project is an automated testing framework developed to validate important functionalities of the official **Indian Premier League (IPL) website**.

The framework uses Selenium WebDriver with Java, Cucumber BDD, TestNG, and Maven. It follows the Page Object Model (POM) design pattern to maintain reusable, readable, and maintainable automation code.

**Website:** https://www.iplt20.com/

## Technologies Used

- **Programming Language:** Java 21
- **Automation Tool:** Selenium WebDriver
- **BDD Framework:** Cucumber
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Reporting:** Allure Reports
- **Logging:** Log4j2
- **Version Control:** Git and GitHub
- **IDE:** Eclipse

## Test Scenarios

The framework covers the following four test scenarios:

### TC01 – Verify Footer Links

- Navigate to the IPL website.
- Scroll to the bottom of the page.
- Verify the footer sections:
  - TEAM
  - ABOUT
  - GUIDELINES
  - CONTACT

### TC02 – Verify Team Details

- Navigate to the Teams page.
- Verify that all team logos are displayed.
- Retrieve team details.
- Verify the championship-winning years for the respective teams.

### TC03 – Verify IPL Points Table

- Navigate to the Points Table page.
- Identify the team ranked first.
- Retrieve the team's name, matches played, and points.
- Verify the retrieved details.

### TC04 – Verify Auction 2026 News Article

- Navigate to the IPL News section.
- Open the Auction 2026 news article.
- Verify that the article title and 2026 information are displayed.

**Note:** The current IPL website does not expose the search functionality used in the original test requirement. Therefore, this test verifies the relevant Auction 2026 article directly.

## Framework Design

The framework follows the **Page Object Model (POM)** design pattern.

- **DriverFactory:** Manages WebDriver initialization and browser instances.
- **Page Objects:** Maintain web elements and page-related actions.
- **Step Definitions:** Connect Gherkin steps with Java methods.
- **Feature Files:** Define test scenarios using Gherkin syntax.
- **Hooks:** Handle setup and teardown operations during test execution.
- **ConfigReader:** Reads application and framework configurations.
- **WaitUtil:** Provides reusable explicit wait methods.
- **LogsFactory:** Manages application logging.
- **ScreenshotUtil:** Captures screenshots during test execution.
- **TeamData:** Maintains team-related test data.
- **Test Runner:** Executes Cucumber scenarios through TestNG.

## Project Structure

```text
webAtomationTesting
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── drivers
│   │   │   │   └── DriverFactory.java
│   │   │   │
│   │   │   ├── pages
│   │   │   │   ├── FooterPage.java
│   │   │   │   ├── TeamDetailsPage.java
│   │   │   │   ├── PointsTablePage.java
│   │   │   │   └── NewsPage.java
│   │   │   │
│   │   │   └── utils
│   │   │       ├── ConfigReader.java
│   │   │       ├── WaitUtil.java
│   │   │       ├── LogsFactory.java
│   │   │       ├── ScreenshotUtil.java
│   │   │       └── TeamData.java
│   │   │
│   │   └── resources
│   │       └── config.properties
│   │
│   └── test
│       ├── java
│       │   ├── hooks
│       │   │   └── Hooks.java
│       │   │
│       │   ├── stepdefinitions
│       │   └── runners
│       │
│       └── resources
│           └── features
│               ├── f1_verifyFooterLinks.feature
│               ├── f2_verifyTeamDetails.feature
│               ├── f3_verifyPointsTable.feature
│               └── f4_verifyNews.feature
│
├── pom.xml
└── README.md
```

## Prerequisites

Make sure the following software is installed:

- Java JDK 21
- Eclipse IDE
- Maven
- Google Chrome
- Microsoft Edge
- Git
- Allure Commandline

## How to Run the Project

### 1. Clone the Repository

```bash
git clone <your-github-repository-url>
```

### 2. Navigate to the Project Directory

```bash
cd webAtomationTesting
```

### 3. Import the Project into Eclipse

- Open Eclipse IDE.
- Select File → Import.
- Choose Existing Maven Projects.
- Select the project directory.
- Finish the import.

### 4. Install Maven Dependencies

```bash
mvn clean install
```

### 5. Execute Automation Tests

```bash
mvn clean test
```

Alternatively, execute the TestNG Cucumber runner from Eclipse.

## Allure Reporting

Allure Reports are integrated into the framework to generate detailed and interactive test execution reports.

After executing the test cases, run:

```bash
allure serve target/allure-results
```

The report provides:

- Total test scenarios executed.
- Passed and failed scenarios.
- Step-level execution details.
- Test execution results.
- Detailed test reports.

## Key Features

- Page Object Model implementation.
- BDD approach using Cucumber and Gherkin.
- Reusable page objects and utility methods.
- Explicit waits for reliable synchronization.
- Centralized browser driver management.
- Configuration management using properties files.
- Screenshot capture utility.
- Logging using Log4j2.
- Allure test reporting.
- Maven-based dependency management.
- Git-based version control.

## Learning Outcomes

Through this project, I gained practical experience in:

- Building a Selenium automation framework.
- Implementing BDD using Cucumber.
- Applying the Page Object Model design pattern.
- Automating real-world website scenarios.
- Handling dynamic web elements and synchronization.
- Integrating TestNG with Cucumber.
- Managing browser drivers.
- Generating execution reports using Allure.
- Managing automation projects using Git and GitHub.

## Author

**Ramya Sada**

GitHub: (https://github.com/ramyasada/WebAutomationTesting)

---

*This project was developed as part of hands-on practice in web application test automation using Java and Selenium.*
