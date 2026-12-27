# 🛒 Amazon Automation Framework

<div align="center">

### Selenium BDD Automation Framework for Amazon E-Commerce Testing

**Java • Selenium • Cucumber • TestNG • Maven • Page Object Model**

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-brightgreen)
![TestNG](https://img.shields.io/badge/TestNG-Framework-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue)

</div>

---

# ▶️ Try the Demo

You need **Java 17 or newer** and **Google Chrome**. Maven downloads itself on the first run.

```bash
git clone https://github.com/ParthGawli37/AmazonAutomationFramework.git
cd AmazonAutomationFramework
./mvnw test          # Windows: mvnw.cmd test
```

Chrome opens two windows at a time and runs 4 shopping scenarios in under a minute. Then open
`target/ExtentReports/AutomationReport.html` to see each scenario with a screenshot, or
`target/cucumber-reports/report.html` for every step.

| What to run | Command |
|---|---|
| The demo | `./mvnw test` |
| Without showing the browser | `./mvnw test -Dheadless=true` |
| In another browser | `./mvnw test -Dbrowser=edge` (or `firefox`) |
| One group of scenarios | `./mvnw test -Dcucumber.filter.tags="@Negative"` (or `@E2E`, `@EdgeCase`) |
| On the real Amazon India site | `./mvnw test -Dsite=live` |

Amazon often blocks automated visits, so a live run can fail even when nothing is wrong with the tests.

### Built to keep working

- The tests run against a small practice shop bundled in `src/test/resources/demo-site`, so they do not
  break when Amazon changes its pages or blocks the browser. The page objects use Amazon's element names.
- The Maven version and every library version are fixed, so a later run uses the same code as today.
- Selenium finds the matching browser driver by itself. No driver path is stored in the project.
- A GitHub Actions workflow runs the demo on every change and once a month.

If a future Chrome is too new for the Selenium version used here, raise `selenium.version` in `pom.xml`.

---

# 📌 Project Overview

The Amazon Automation Framework is a Selenium WebDriver automation project developed using Java, Cucumber BDD, TestNG, Maven, and the Page Object Model (POM) design pattern.

The framework automates key Amazon user journeys including product search, cart management, and checkout up to the sign-in page while following industry-standard automation practices.

---

# 🎯 Project Objectives

- Automate critical Amazon workflows
- Implement Page Object Model (POM)
- Create reusable automation components
- Develop BDD scenarios using Cucumber
- Generate execution reports
- Implement retry mechanisms
- Maintain scalable framework architecture
- Demonstrate real-world Selenium automation skills

---

# 🌐 Application Under Test

### Amazon

https://www.amazon.in

### Automated User Flows

✅ Product Search

✅ Search With No Results

✅ Add to Cart

✅ Cart Count

✅ Checkout up to the Sign-in Page

---

# 🏗 Framework Architecture

```text
                 TestNG Runner
                        │
                        ▼

                 Cucumber BDD
                        │
                        ▼

                Step Definitions
                        │
                        ▼

                 Page Objects
                        │
                        ▼

           Selenium WebDriver Layer
                        │
                        ▼

                Utility Components
     Config │ Retry │ Reports │ Logging
                        │
                        ▼

                 Extent Reports
```

---

# 📂 Project Structure

```text
AmazonAutomationFramework
│
├── src
│
├── src/test/java
│   │
│   ├── base
│   │   └── BaseClass.java
│   │
│   ├── pages
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── SearchResultsPage.java
│   │   ├── ProductDetailPage.java
│   │   └── CartPage.java
│   │
│   ├── runner
│   │   └── TestRunner.java
│   │
│   ├── steps
│   │   ├── AmazonSteps.java
│   │   └── Hooks.java
│   │
│   └── utils
│       ├── ConfigReader.java
│       ├── DemoSite.java
│       ├── ExtentManager.java
│       ├── RetryAnalyzer.java
│       └── RetryListener.java
│
├── src/test/resources
│   │
│   ├── demo-site
│   │   └── index.html
│   │
│   ├── features
│   │   └── AmazonTests.feature
│   │
│   ├── config.properties
│   └── log4j2.xml
│
├── pom.xml
├── testng.xml
└── README.md
```

---

# 🛠 Technology Stack

| Category | Technology |
|-----------|------------|
| Language | Java 17 |
| UI Automation | Selenium WebDriver |
| Framework | TestNG |
| BDD Framework | Cucumber |
| Build Tool | Maven |
| Reporting | Extent Reports |
| Logging | Log4j2 |
| Design Pattern | Page Object Model |

---

# 🧪 Framework Features

## Selenium Automation

- Web UI Automation
- Element Interaction
- Browser Navigation
- Assertions
- Explicit Waits

## Page Object Model

- Reusable Page Classes
- Better Maintainability
- Reduced Code Duplication
- Modular Framework Design

## Cucumber BDD

- Feature Files
- Step Definitions
- Hooks
- Readable Test Scenarios

## Reporting

- Extent Reports
- Execution Logs
- Failure Tracking

## Retry Mechanism

- Automatic Retry on Failure
- TestNG Retry Analyzer
- Retry Listener Integration

---

# 📋 Test Scenarios Covered

| Scenario | Tag |
|---|---|
| Search for a laptop, add it to the cart and reach the sign-in page at checkout | `@E2E` |
| The same journey for an iPhone 15 | `@E2E` |
| Search for something that does not exist and see the "no results" message | `@Negative` |
| Click "Add to cart" 5 times quickly and check the cart count | `@EdgeCase` |

---

# 📊 Framework Highlights

| Feature | Status |
|----------|----------|
| Page Object Model | ✅ |
| Cucumber BDD | ✅ |
| TestNG Integration | ✅ |
| Retry Mechanism | ✅ |
| Extent Reports | ✅ |
| Logging Framework | ✅ |
| Maven Build | ✅ |

---

# 🔄 Automation Flow

```text
Launch Browser
      │
      ▼

Navigate To Amazon
      │
      ▼

Search Product
      │
      ▼

Add To Cart
      │
      ▼

Validate Cart
      │
      ▼

Checkout To Sign-in
      │
      ▼

Generate Report
```

---

# 🎓 Concepts Demonstrated

- Selenium WebDriver
- Cucumber BDD
- TestNG Framework
- Page Object Model (POM)
- Maven Project Structure
- Logging & Reporting
- Retry Mechanism
- Automation Framework Design

---

# 👨‍💻 Author

## Parth Gawli

QA Automation Engineer

### Skills Demonstrated

- Selenium WebDriver
- Java
- TestNG
- Cucumber
- Maven
- Page Object Model
- Extent Reports
- Automation Framework Design

---

# ⭐ About This Project

This project demonstrates a scalable Selenium Automation Framework built using Java, Selenium, Cucumber, and TestNG for automating real-world e-commerce workflows on Amazon using industry-standard automation practices.
