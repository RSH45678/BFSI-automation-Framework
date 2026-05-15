# BFSI Automation Framework

## Project Overview
This project is a Banking Domain (BFSI) Test Automation Framework developed using:

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

The framework automates core banking functionalities using the Guru99 demo banking application.

---

## Website Used
https://demo.guru99.com/V4/

---

## Features Automated

- Login
- Edit Account
- Deposit
- Balance Enquiry
- Logout

---

## Framework Design

The framework follows Page Object Model (POM) design pattern for better code reusability and maintainability.

### Components Included

- Base Test Class
- Page Classes
- Test Classes
- Config Reader Utility
- Maven Dependency Management
- TestNG Execution

---

## Project Structure

BankingAutomationFramework
│
├── src/test/java
│   ├── base
│   ├── pages
│   ├── tests
│   └── utils
│
├── src/test/resources
│   └── config.properties
│
├── pom.xml
├── testng.xml
└── README.md
