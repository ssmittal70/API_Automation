
# 📘 FavQs API Automation Framework

This is a REST API Test Automation framework built using **Java**, **Rest Assured**, **TestNG**, and **Extent Reports**. It is designed to test the [FavQs API](https://favqs.com/api/) and includes modular test design, logging, and reporting.

---

## 📁 Project Structure

```
favqsAPIAutomation/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── favqsAPI/             # Core API logic (ActivitiesAPI, QuotesAPI, UsersAPI)
│   │   │   ├── utils/                # Helpers (ConfigReader, SessionManager, etc.)
│   │   │   ├── pojos/                # POJO classes for response/request bodies
│   │   │   └── logparser/            # Custom logging utilities
│   │
│   └── resources/                    # (Optional) config or data files
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── favqsAPITests/        # Test classes (ActivityTests, UserTests, QuoteTests)
│       │   ├── extentListener/       # ExtentReport config
│       │   └── listener/             # TestNG Listeners (e.g., ExtentListener)
│
├── test-output/                      # Extent report output
├── logs/                             # Custom log output
├── target/                           # Maven build output
├── pom.xml                           # Maven dependencies
└── README.md                         # You are here
```

---

## 🛠️ Tech Stack

- **Java 8**
- **Rest Assured** - for HTTP requests and validations
- **TestNG** - for test structure and lifecycle
- **Extent Reports** - for rich HTML reporting
- **Jackson / GSON** - for JSON serialization
- **Maven** - for build and dependency management

---

## ⚙️ Prerequisites

- Java JDK 8+
- Maven 3.x
- Internet connection (to hit live FavQs API)
- IDE like IntelliJ or Eclipse

---

## 🚀 How to Run the Tests

1. **Run with Maven:**

```bash
mvn clean test
```

2. **View the Report:**

- Open the generated Extent Report at:

```
test-output/ExtentReport.html
```

---

## 🧪 Sample Test Classes

- `UserTests.java` — Validate user creation, update, and retrieval
- `QuoteTests.java` — Test quote addition, tagging, and interaction
- `ActivityTests.java` — Test user activity logs and follow/unfollow endpoints

---

## 📄 Reporting

- Integrated with **Extent Reports** for visual test results
- Reports are saved under `test-output/ExtentReport.html`
- Logs are stored under `/logs/`

---

## 🔐 Authentication

- **Auth Token**: Provided via config
- **User Token**: Dynamically handled via `SessionManager.java`

---

## 📑 config.properties Sample

```
base_uri=https://favqs.com
authorization_token=your-api-token-here
```

---