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

# 📌 Project Overview

The Amazon Automation Framework is a Selenium WebDriver automation project developed using Java, Cucumber BDD, TestNG, Maven, and the Page Object Model (POM) design pattern.

The framework automates key Amazon user journeys including authentication, product search, product selection, and cart management while following industry-standard automation practices.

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

✅ User Login

✅ Product Search

✅ Product Selection

✅ Product Detail Validation

✅ Add to Cart

✅ Cart Verification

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
Amazon_Maven_Framework
│
├── src
│
├── src/main/java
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
│       ├── ExtentManager.java
│       ├── RetryAnalyzer.java
│       └── RetryListener.java
│
├── src/test/resources
│   │
│   ├── features
│   │   └── AmazonTests.feature
│   │
│   ├── config.properties
│   └── log4j2.xml
│
├── target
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

### Login Module

- Valid Login
- Login Validation

### Search Module

- Search Product
- Verify Search Results

### Product Module

- Open Product Details
- Verify Product Information

### Cart Module

- Add Product to Cart
- Verify Cart Contents

---

# 🚀 Execution Commands

### Run Complete Test Suite

```bash
mvn clean test
```

### Run Through TestNG

```bash
mvn test
```

### Run Cucumber Scenarios

```bash
mvn test -Dcucumber.filter.tags="@Smoke"
```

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

Login User
      │
      ▼

Search Product
      │
      ▼

Open Product
      │
      ▼

Add To Cart
      │
      ▼

Validate Cart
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
