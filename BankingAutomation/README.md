# Banking Automation – Software Testing Project

## Overview

Banking Automation is a software testing project developed to automate the testing of banking-related functionalities using Selenium WebDriver and TestNG. The project focuses on validating essential banking operations, customer interactions, transaction handling, and error scenarios through automated test cases.

## Technologies Used

- **Java** – Programming language
- **Selenium WebDriver** – Web browser automation
- **TestNG** – Test execution and test management
- **Maven** – Dependency management and build automation

## Testing Scope

The project includes automated test cases covering:

- Customer Login and Logout
- Invalid Customer Login
- Customer Selection and Account Details
- Deposit Transactions
- Negative and Invalid Deposit Scenarios
- Withdrawal Transactions
- Invalid Withdrawal Scenarios
- Insufficient Balance Validation
- Balance Verification
- Transaction Records and History
- Transaction Date Verification
- Transaction Reset
- Empty Deposit and Withdrawal Validation

## Project Structure

```text
BankingAutomation/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/banking/
│   │           └── App.java
│   └── test/
│       └── java/
│           └── com/banking/
│               ├── BalanceVerificationTests.java
│               ├── CustomerLoginTests.java
│               ├── DepositTests.java
│               ├── WithdrawalTests.java
│               └── ... other test classes
└── target/
    └── Maven-generated files and test reports
```

## How to Run

1. Clone or download this repository.
2. Open the project in Visual Studio Code or another Java IDE.
3. Ensure Java and Maven are installed.
4. Allow Maven to resolve the dependencies specified in `pom.xml`.
5. Run the TestNG test classes to execute the automation test cases.

## Purpose

This project was developed as part of an academic Software Testing assignment to practice test automation, web element interaction, functional validation, and automated testing using Selenium WebDriver and TestNG.

---
