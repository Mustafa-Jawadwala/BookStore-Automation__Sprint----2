# 📚 BookStoreAutomation

<p align="center">
  **Web Application Automation Testing using Selenium**
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-11-orange?logo=openjdk&logoColor=white" alt="Java 11"/>
  <img src="https://img.shields.io/badge/Selenium-4.27-43B02A?logo=selenium&logoColor=white" alt="Selenium"/>
  <img src="https://img.shields.io/badge/TestNG-Testing-red" alt="TestNG"/>
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white" alt="Maven"/>
</p>

---

## 🌐 About the Project

A beginner-friendly automation testing project that tests the core functionalities of an online bookstore using Selenium WebDriver, Java, and TestNG.

**Application:** [Book Store](https://bookstore.itfreesource.workers.dev/books)

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution |
| Maven | Dependency management |
| Eclipse IDE | Development environment |

## 🧪 Test Coverage

| Module | Test Cases |
|---|---:|
| Website | 2 |
| Book Search | 3 |
| Book Details | 4 |
| Shopping Cart | 2 |
| **Total** | **11** |

### Features Tested

- ✅ Website title and URL verification
- 🔍 Search and clear search functionality
- 📖 Book title, author and ISBN verification
- 🛒 Add book to cart
- ➕ Quantity management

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
├── pom.xml
└── README.md
```

## ▶️ Run the Tests

**Using Eclipse**
1. Import the project as a Maven project.
2. Allow Maven to download dependencies.
3. Right-click the test class.
4. Select **Run As → TestNG Test**.

**Using Maven**
```bash
mvn test
```

## 🎯 Learning Outcomes

- Browser automation using Selenium
- Writing test cases with TestNG
- Locating web elements using XPath and CSS Selectors
- Using explicit waits
- Validating application behaviour with assertions

---

<p align="center">
  **Developed by Mustafa Jawadwala**
  <br/>
  BSc IT Student | Aspiring Software Tester
</p>
