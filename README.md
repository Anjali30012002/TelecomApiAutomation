# Telecom API Automation Framework

## 1. Project Overview

TelecomApiAutomation is a Java-based REST API automation testing framework developed to validate the Contact List application using Rest Assured, TestNG, Maven, and ExtentReports.

The framework automates user registration, authentication, profile management, and contact management APIs with response validation and HTML test reporting.

## 2. Technology Stack

- Java 11
- Rest Assured 5.5.0
- TestNG 7.10.2
- Maven
- ExtentReports 5.1.2
- IntelliJ IDEA
- Git and GitHub

## 3. Project Structure

```text
TelecomApiAutomation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── org/example/
│   │           └── Main.java
│   │
│   └── test/
│       └── java/
│           └── com/telecom/api/tests/
│               ├── ContactListApiTest.java
│               └── ExtentReportListener.java
│
├── test-output/
│   └── ExtentReport.html
│
├── pom.xml
├── .gitignore
└── README.md
```

## 4. API Test Scenarios

| Test Case | Scenario | Expected Status |
|---|---|---|
| TC01 | Register User | 201 |
| TC02 | Get User Profile | 200 |
| TC03 | Update User Profile | 200 |
| TC04 | Login User | 200 |
| TC05 | Add Contact | 201 |
| TC06 | Get Contact List | 200 |
| TC07 | Get Contact By ID | 200 |
| TC08 | Update Full Contact | 200 |
| TC09 | Update Partial Contact | 200 |
| TC10 | Logout User | 200 |

## 5. Automation Features

- Automated REST API testing using Rest Assured.
- HTTP methods: GET, POST, PUT, and PATCH.
- User registration and login validation.
- Authentication token extraction and reuse.
- User profile retrieval and update.
- Contact creation, retrieval, and update.
- Full and partial contact update validation.
- HTTP status code and response body assertions.
- Dynamic email generation for independent test executions.
- TestNG test execution with priorities and dependencies.
- ExtentReports HTML reporting.
- Sensitive authentication tokens masked in API response logs.

## 6. Framework Workflow

1. Register a new user with a dynamically generated email.
2. Retrieve and validate the user profile.
3. Update user profile information.
4. Log in and obtain an authentication token.
5. Add a new contact.
6. Retrieve the contact list and validate the created contact.
7. Retrieve contact details using the contact ID.
8. Update the complete contact information.
9. Perform a partial contact update.
10. Log out the user.

## 7. Installation and Execution

### Prerequisites

- Java JDK 11 or above
- Maven
- IntelliJ IDEA or another Java IDE
- Internet connection

### Clone Repository

```bash
git clone https://github.com/Anjali30012002/TelecomApiAutomation.git
```

### Navigate to Project

```bash
cd TelecomApiAutomation
```

### Execute Test Suite

```bash
mvn clean test
```

## 8. Test Execution Results

The framework was successfully executed using Maven.

| Execution Summary | Result |
|---|---:|
| Total Tests | 10 |
| Passed | 10 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Execution Time | 17.667 seconds |

**Build Status: BUILD SUCCESS**

## 9. ExtentReports

The framework generates an HTML execution report using ExtentReports.

Report location after execution:

```text
test-output/ExtentReport.html
```

Open the HTML report in a web browser to review the test execution details.

Note: The generated report folder is excluded from Git using `.gitignore`. Run the test suite locally to generate the report.

## 10. Version Control

The project source code is maintained using Git and hosted on GitHub.

**GitHub Repository:**

https://github.com/Anjali30012002/TelecomApiAutomation

## 11. Conclusion

This project demonstrates practical REST API automation testing using Java, Rest Assured, TestNG, Maven, and ExtentReports. It covers authentication workflows, user profile management, contact CRUD operations, API response validation, and automated test reporting.