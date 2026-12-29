
# XYZ Bank Automation Testing Project

## Project Overview
An automated UI testing project for the XYZ Bank web application, covering customer banking operations and bank manager functionalities.

## Technologies Used
- Java
- Selenium WebDriver
- TestNG
- Cucumber BDD
- JUnit
- Maven
- WebDriverManager
- IntelliJ IDEA

## Framework Features
- Page Object Model (POM)
- Page Factory
- Explicit Waits
- Reusable Page Methods
- TestNG Annotations
- Positive and Negative Testing
- Behavior-Driven Development (BDD)

## Test Coverage

| ID | Test Case |
|---|---|
| TC01 | Verify Home Page |
| TC02 | Customer Login (BDD) |
| TC03 | Customer Logout |
| TC04 | Valid Deposit |
| TC05 | Negative Deposit |
| TC06 | Valid Withdrawal |
| TC07 | Withdrawal More Than Balance |
| TC08 | Negative Withdrawal |
| TC09 | Multiple Deposits |
| TC10 | Multiple Withdrawals |
| TC11 | Transactions History |
| TC12 | Add New Customer |
| TC13 | Duplicate Customer |
| TC14 | Add Customer With Empty Fields |
| TC15 | Open New Bank Account |
| TC16 | Search Existing Customer |
| TC17 | Search Non-Existing Customer |
| TC18 | Delete Customer |

## Test Execution Results
- Total Test Cases: 18
- TestNG Tests: 17 Passed
- BDD Scenarios: 1 Passed

## How to Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Load Maven dependencies.
4. Run testng.xml for functional tests.
5. Run TestRunner.java for the BDD scenario.

## Reports
Cucumber HTML Report:
target/cucumber-report.html

## Known Limitations
The transactions history test uses repeated page navigation as a workaround for intermittent transaction display issues.

## Application Under Test
https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login
