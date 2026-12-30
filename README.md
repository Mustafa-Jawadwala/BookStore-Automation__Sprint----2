# 📚 BookStoreAutomation

<p align="center">
  <b>Web Application Automation Testing using Selenium</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-11-orange?logo=openjdk&logoColor=white" alt="Java 11"/>
  <img src="https://img.shields.io/badge/Selenium-4.27-43B02A?logo=selenium&logoColor=white" alt="Selenium 4.27"/>
  <img src="https://img.shields.io/badge/TestNG-Testing-red" alt="TestNG"/>
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" alt="Maven"/>
</p>

---

## 🌐 About the Project

A beginner-friendly automation testing project that tests the core functionality of an online bookstore using Selenium WebDriver, Java and TestNG.

**Application under test:** [ITFreeSource Academy Book Store](https://bookstore.itfreesource.workers.dev/books)

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | Source/target 11 | Programming language |
| Selenium WebDriver | 4.27.0 | Browser automation |
| TestNG | 7.10.2 | Test execution |
| Maven (Surefire 3.5.2) | | Build and dependency management |
| Google Chrome | | Test browser |
| Eclipse IDE | | Development environment |

## 🧪 Test Coverage

| Module | Test Class | Tests |
|---|---|---:|
| Website Verification | `BookStoreTest` | 2 |
| Book Search | `BookSearchTest` | 4 |
| Book Details | `BookDetailsTest` | 5 |
| Shopping Cart | `CartTest` | 4 |
| **Total** | | **15** |

### What Is Tested

- ✅ **Website:** page title and `/books` URL
- 🔍 **Search:** search field, existing book, clearing the field, non-existing book
- 📖 **Details:** title, author, ISBN, section labels, invalid book ID
- 🛒 **Cart:** adding a book, adding it twice, cart badge after page refresh

## 📊 Latest Test Results

| Total | Passed | Failed | Skipped |
|---:|---:|---:|---:|
| 15 | 13 | 2 | 0 |

### Known Issues

| Test | Issue |
|---|---|
| `clearSearchField` | The search text remains after `clear()`. Cause not yet confirmed. |
| `verifyAddingSameBookTwiceShowsCountTwo` | `StaleElementReferenceException` on the second click of Add to Cart. |
| `verifyQuantityIncrease` | Incomplete: it passes, but only loads the page and has no assertion. |

Test environment: Windows 11, Java 21.0.11, Chrome 159, ChromeDriver 159.

## 📂 Project Structure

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

## ▶️ Run the Tests

**Prerequisites:** JDK 11 or later, Maven, Google Chrome and an internet connection.

**Using Maven**

```bash
git clone https://github.com/Mustafa-Jawadwala/BookStore-Automation__Sprint----2.git
cd BookStore-Automation__Sprint----2
mvn test
```

**Using Eclipse**

1. Import the project as an existing Maven project.
2. Allow Maven to download the dependencies.
3. Right-click `testng.xml`.
4. Select **Run As → TestNG Suite**.

## 📄 QA Documentation

- [Software Requirements Specification](docs/BookStore_SRS.pdf)
- [Test Scenarios](docs/BookStore_Test_Scenarios.xlsx)
- [Test Cases](docs/BookStore_Test_Cases.xlsx)
- [Automation Task Identification](docs/BookStore_Automation_Task_Identification.xlsx)

## 🎯 Learning Outcomes

- Browser automation using Selenium WebDriver
- Writing and organising tests with TestNG
- Locating elements using XPath and CSS selectors
- Using explicit waits
- Validating application behaviour with assertions
- Writing QA documentation with requirement traceability

---

<p align="center">
  <b>Developed by Mustafa Jawadwala</b>
  <br/>
  BSc IT Student | Aspiring Software Tester
</p>
