<div align="center">

# BookStoreAutomation

**Web Application Automation Testing using Selenium**

A Java and TestNG suite that checks search, book details and cart behaviour<br/>
on the ITFreeSource Academy Book Store.

<p>
  <img src="https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white" alt="Java 11"/>
  <img src="https://img.shields.io/badge/Selenium-4.27.0-43B02A?logo=selenium&logoColor=white" alt="Selenium 4.27.0"/>
  <img src="https://img.shields.io/badge/TestNG-test%20framework-CD3333" alt="TestNG"/>
  <img src="https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven&logoColor=white" alt="Maven"/>
  <a href="https://github.com/Mustafa-Jawadwala/BookStore-Automation__Sprint----2"><img src="https://img.shields.io/badge/GitHub-repository-181717?logo=github&logoColor=white" alt="GitHub repository"/></a>
</p>

[Overview](#overview) · [Coverage](#test-coverage) · [Results](#test-results) · [Getting Started](#getting-started) · [QA Documentation](#qa-documentation)

</div>

---

## Overview

BookStoreAutomation is a functional UI test project built with Java, Selenium WebDriver, TestNG and Maven. It was developed as part of BSc IT academic and practical learning.

| | |
|---|---|
| **Application under test** | [ITFreeSource Academy Book Store](https://bookstore.itfreesource.workers.dev/books) |
| **Testing objective** | Verify core browsing, search, book detail and cart behaviour in a real browser |
| **Scope** | 15 automated tests across 4 modules |

## Key Features

| Area | What the tests check |
|---|---|
| **Website** | Page title and `/books` URL |
| **Search** | Search field visibility, existing and non-existing books, clearing the input |
| **Book details** | Title, author, ISBN, section labels and invalid book ID handling |
| **Cart** | Adding a book, adding it twice, badge visibility after a page refresh |

## Technology Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | Source/target 11 | Programming language |
| Selenium WebDriver | 4.27.0 | Browser automation |
| TestNG | 7.10.2 in `pom.xml` | Test execution |
| Maven | Surefire 3.5.2 | Build and dependency management |
| Google Chrome | 159 in reported execution | Test browser |
| Eclipse IDE | Development environment | Project development |

<details>
<summary><b>Reported execution environment</b></summary>

<br/>

| Component | Version |
|---|---|
| Operating system | Windows 11 |
| Java runtime | 21.0.11 |
| Google Chrome | 159.0.8154.113 |
| ChromeDriver | 159.0.8154.112 |
| Selenium | 4.27.0 |
| TestNG (RemoteTestNG) | 7.12.0 |

**Version note:** `pom.xml` declares TestNG 7.10.2, while the reported RemoteTestNG run identified 7.12.0.

**Warnings observed (not test failures):**

- No SLF4J provider was found, so logging defaults to a no-operation logger.
- Selenium 4.27.0 has no matching CDP implementation for Chrome 159.

</details>

## Test Coverage

| Module | Test Class | Test Count |
|---|---|---:|
| Website Verification | `BookStoreTest` | 2 |
| Book Search | `BookSearchTest` | 4 |
| Book Details | `BookDetailsTest` | 5 |
| Shopping Cart | `CartTest` | 4 |
| **Total** | | **15** |

## Test Results

Latest complete execution:

<p>
  <img src="https://img.shields.io/badge/total-15-1F6FEB" alt="Total: 15"/>
  <img src="https://img.shields.io/badge/passed-13-2EA44F" alt="Passed: 13"/>
  <img src="https://img.shields.io/badge/failed-2-D73A49" alt="Failed: 2"/>
  <img src="https://img.shields.io/badge/skipped-0-6E7781" alt="Skipped: 0"/>
</p>

### Known Issues

**Failing tests (2)**

| Test | Observation |
|---|---|
| `clearSearchField` | The search input keeps its previous text after `clear()`. Root cause not confirmed. |
| `verifyAddingSameBookTwiceShowsCountTwo` | `StaleElementReferenceException` on Add to Cart during the second addition. |

**Incomplete test (counted among the 13 passes)**

| Test | Observation |
|---|---|
| `verifyQuantityIncrease` | Only loads the book page and has no assertion, so quantity behaviour is not verified. |

## Project Structure

```text
BookStoreAutomation/
├── src/
│   └── test/
│       └── java/
│           └── com/bookstore/BookAutomation/
│               ├── BaseTest.java
│               ├── BookStoreTest.java
│               ├── BookSearchTest.java
│               ├── BookDetailsTest.java
│               └── CartTest.java
├── docs/
│   ├── BookStore_SRS.pdf
│   ├── BookStore_Test_Scenarios.xlsx
│   ├── BookStore_Test_Cases.xlsx
│   └── BookStore_Automation_Task_Identification.xlsx
├── pom.xml
├── testng.xml
└── README.md
```

| Class | Responsibility |
|---|---|
| `BaseTest` | Starts and maximizes Chrome, opens the Books page before each test and quits afterwards |
| `BookStoreTest` | Checks the page title and URL |
| `BookSearchTest` | Checks the search field and search behaviour |
| `BookDetailsTest` | Checks book information and invalid ID handling |
| `CartTest` | Checks cart actions and the cart badge |

## Getting Started

### Prerequisites

- JDK 11 or later
- Maven
- Google Chrome
- Internet connection

### Run with Maven

```bash
git clone https://github.com/Mustafa-Jawadwala/BookStore-Automation__Sprint----2.git
cd BookStore-Automation__Sprint----2
mvn test
```

### Run with Eclipse

1. Import as an existing Maven project.
2. Allow Maven to resolve dependencies.
3. Right-click `testng.xml`.
4. Select **Run As → TestNG Suite**.

## QA Documentation

| Document | Contents |
|---|---|
| [Software Requirements Specification](docs/BookStore_SRS.pdf) | Requirements, use cases, risks and traceability |
| [Test Scenarios](docs/BookStore_Test_Scenarios.xlsx) | Scenario matrix and coverage summaries |
| [Test Cases](docs/BookStore_Test_Cases.xlsx) | Test steps, expected and actual results |
| [Automation Task Identification](docs/BookStore_Automation_Task_Identification.xlsx) | Automation tasks, test case mapping and pending improvements |

## Learning Outcomes

- Selenium WebDriver automation
- Java-based test development
- TestNG test organisation
- XPath and CSS selectors
- Explicit waits
- Assertions and validation
- Maven-based test execution
- QA documentation and traceability

---

<div align="center">

**Mustafa Jawadwala**<br/>
BSc IT Student | Aspiring Software Tester

</div>
