# DemoQA – UI Test Automation Framework

## Project Overview

This project contains automated UI tests for the [DemoQA](https://demoqa.com/) web application, developed using Java, Selenium WebDriver and TestNG.

The project follows the Page Object Model (POM) design pattern and uses PageFactory to initialize and manage web elements. It covers several application functionalities, including form submission, user authentication, web table management and book store operations.

## Technologies & Tools

- **Java 27**
- **Selenium WebDriver 4.52.0**
- **TestNG 7.12.0**
- **Maven**
- **Page Object Model (POM)**
- **PageFactory**
- **Apache POI** – Excel test data handling
- **Chrome WebDriver**

## Project Structure

```text
DemoQA-PageFactory
│
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   │       ├── TestData.xlsx
│   │       └── WebTables.xlsx
│   │
│   └── test
│       └── java
│           ├── Base
│           │   ├── BaseTest.java
│           │   └── ExcelReader.java
│           │
│           ├── Pages
│           │   ├── HomePage.java
│           │   ├── LoginPage.java
│           │   ├── ProfilePage.java
│           │   ├── TextBoxPage.java
│           │   ├── WebTablesPage.java
│           │   ├── BookStorePage.java
│           │   ├── BookDetailsPage.java
│           │   └── SidebarPage.java
│           │
│           └── Tests
│               ├── LoginTest.java
│               ├── LogoutTest.java
│               ├── TextBoxTest.java
│               ├── WebTablesTest.java
│               └── AddBookTest.java
│
├── pom.xml
└── testng.xml
```

## Test Coverage

### 1. Text Box

- Entering user information into form fields
- Submitting the form
- Verifying displayed name, email and addresses

### 2. Web Tables

- Adding a single record
- Adding multiple records using Excel test data
- Verifying submitted record information in the table

### 3. Login

- Logging in with valid credentials
- Verifying the displayed username
- Verifying successful authentication

### 4. Logout

- Logging out from the application
- Verifying redirection to the login page

### 5. Book Store Application

- Logging in to the Book Store Application
- Adding books to the user's collection
- Verifying that selected books appear in the user profile

## Test Data

Test data is stored in Excel files and accessed using a custom `ExcelReader` utility class built with Apache POI.

- `TestData.xlsx` – login credentials and book store test data
- `WebTables.xlsx` – user data for web table testing

## Prerequisites

Before running the tests, make sure you have:

- Java JDK 27
- Maven
- Google Chrome browser
- IntelliJ IDEA or another Java IDE

## How to Run

1. Clone this repository:

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Make sure the required JDK and Maven dependencies are configured.

4. Allow Maven to download the project dependencies.

5. Run the desired TestNG test class or test method from the IDE.

The `testng.xml` file is also included for configuring TestNG test execution.

## Author

Jelena Ozegovic

[GitHub Profile](https://github.com/jetza92)
