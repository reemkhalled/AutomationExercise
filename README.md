# 🧪 Selenium POM Project

An **Automation Testing Framework** built using **Selenium WebDriver**, **Java**, **TestNG**, and the **Page Object Model (POM)** design pattern.  
This project automates functional test cases for the website [AutomationExercise.com](https://automationexercise.com/).

Repository: [https://github.com/reemkhalled/AutomationExercise](https://github.com/reemkhalled/AutomationExercise)

---

## 📖 Project Overview

The purpose of this project is to validate key user functionalities on `automationexercise.com`, focusing mainly on:
- User **Sign Up** and **Account Creation**
- User **Login** (positive and negative scenarios)
- **Field validation** and UI element verification

The framework follows the **Page Object Model (POM)** structure for better reusability, readability, and maintenance.

---

## ⚙️ Tech Stack

| Technology | Purpose |
|-------------|----------|
| **Java** | Programming language |
| **Selenium WebDriver** | Browser automation |
| **TestNG** | Test execution and reporting |
| **Maven** | Build and dependency management |
| **Page Object Model (POM)** | Design pattern to separate logic and UI interaction |

---

## 🧩 Project Structure

📁 **Project Root Folder**  
├── `src/main/java/` → Contains all **Page Classes** (Page Object Model)  
├── `src/test/java/` → Contains all **Test Classes** (TestNG test cases)  
├── `pom.xml` → Maven configuration file  
├── `README.md` → Project documentation

**Example Pages:**
- `Home_Page.java` – Handles homepage interactions
- `SignUp_LoginPage.java` – Manages sign-up and login page logic
- `SignUpPage.java` – Automates account creation process
- `Login_Page.java` – Automates login validation
- `Test_Base.java` – Handles WebDriver setup and teardown

---

## 🚀 How to Run the Tests

1. **Clone the repository**

   ```bash
   git clone https://github.com/reemkhalled/AutomationExercise.git
2. **Open the project in IntelliJ IDEA (or any IDE that supports Maven)**
    - Make sure Maven dependencies are loaded automatically.
    - Wait until the IDE finishes indexing the project.

3. **Make sure you have Java and Maven installed**
   ```bash
   java -version
   mvn -version

4. **Run all tests using Maven**
      ```bash
   mvn clean test

This command will:
- Clean any previous builds
- Compile the code
- Run all TestNG test cases
- Display the test results in the console
--- 

## 🧾 Test Scenarios Automated

| Test Case | Description |
|-------------|----------|
| **User Registration** | Verifies that a new user can successfully create an account |
| **Login (Positive)** | Validates login with correct credentials |
| **Login (Negative - Wrong Email)** | Ensures login fails with an invalid email |
| **Login (Negative - Wrong Password)** | Ensures login fails with a wrong password |
---

## 🧠 Key Features

- Built using the Page Object Model (POM) for reusable and maintainable test code.
- Supports multiple test data inputs using the TestNG @DataProvider.
- Includes both positive and negative test scenarios.
- Easy integration with CI/CD tools like Jenkins or GitHub Actions.
---

## 👩‍💻 Author

**Reem Khaled**  
💼 *Junior QA Engineer*

📧 [reemkhaledt@gmail.com](mailto:reemkhaledt@gmail.com)  
🔗 [GitHub Profile](https://github.com/reemkhalled)  
🌐 [LinkedIn Profile](https://www.linkedin.com/in/reem-k-0a74b3184/)
