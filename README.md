# QR Attendance Automation Testing Framework

A beginner-friendly automation testing project built using Selenium WebDriver, Java, TestNG, and Maven.

This project simulates a QR-based attendance system and automates validation for multiple attendance scenarios such as valid QR scans, invalid QR scans, and duplicate attendance prevention.

---

# Features

## Frontend Dashboard

- Modern attendance dashboard UI
- QR code input simulation
- Attendance tracking table
- Summary cards
- Validation messages

## Automation Testing

- Selenium WebDriver automation
- TestNG test execution
- Positive and negative test cases
- Page Object Model (POM) structure
- Maven dependency management

---

# Technologies Used

## Frontend

- HTML
- CSS
- JavaScript

## Automation

- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager

---

# Project Structure

```plaintext
QR-Attendance-Project/
│
├── attendance-app/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│   └── students.json
│
└── automation-framework/
    ├── src/test/java/
    │   ├── base/
    │   ├── pages/
    │   ├── tests/
    │   └── utils/
    │
    ├── screenshots/
    ├── reports/
    ├── pom.xml
    └── testng.xml
```

---

# Automated Test Scenarios

## Positive Test Case

- Verify valid QR attendance marking

## Negative Test Cases

- Verify invalid QR rejection
- Verify duplicate attendance prevention

---

# How To Run Frontend

1. Open project in VS Code
2. Install Live Server extension
3. Right click `index.html`
4. Click `Open with Live Server`

---

# How To Run Automation Tests

## Step 1

Navigate to automation framework:

```bash
cd automation-framework
```

## Step 2

Install dependencies:

```bash
mvn clean install
```

## Step 3

Run tests:

```bash
mvn test
```

---

# Sample Test Cases

| Test Case    | Expected Result                |
| ------------ | ------------------------------ |
| Valid QR     | Attendance Marked Successfully |
| Invalid QR   | Invalid QR Code                |
| Duplicate QR | Attendance Already Marked      |

---

# Learning Outcomes

- Selenium automation testing
- Page Object Model framework
- TestNG execution
- Maven project setup
- UI validation testing
- Positive and negative testing

---

# Author

Vasavi Motupalli
