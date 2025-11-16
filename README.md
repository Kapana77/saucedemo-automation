# SauceDemo Login Automation (JUnit + Selenium)

## Used
- Selenium WebDriver
- JUnit 5
- XPath Locators
- Hamcrest Assertions
- SLF4J Logging
- Browsers: Firefox & Edge
- Parallel Execution
- Data Provider (Parameterized Tests)
  Patterns: Strategy Pattern (BrowserStrategy + BrowserFactory) for browser selection

---

# Test Cases

## UC-1: Empty Credentials
1. Enter any username/password
2. Clear inputs
3. Click Login
4. Assert: "Username is required"

## UC-2: Missing Password
1. Type username
2. Type password
3. Clear password
4. Click Login
5. Assert: "Password is required"

## UC-3: Valid Login
1. Username: `standard_user`
2. Password: `secret_sauce`
3. Assert dashboard title: "Swag Labs"



# Run Tests
▶ Run all tests
mvn clean test
or directly from intellij just run LoginTest Class


▶ Parallel execution
Parallel mode is enabled with junit-platform.properties.