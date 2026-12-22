# AutomationExercise E2E Framework

End-to-end test automation framework covering UI and REST API testing, built with Selenium WebDriver, Rest Assured and TestNG.

## Tech Stack
- Java
- Selenium WebDriver
- Rest Assured
- TestNG
- Maven
- Apache POI for Excel test data
- Java Faker for generating test data
- Log4j2 for logging
- Extent Reports for reporting
- JSON schema validation for API responses
- JSON and Excel for test data

## Framework Features
- Page Object Model - page classes in `src/test/java/pageObjects`
- ThreadLocal WebDriver, so parallel tests do not interfere with each other
- ThreadLocal ExtentTest, so parallel results are reported correctly
- Parallel execution - UI suite runs with thread-count 2, API suite with thread-count 10
- Tests grouped as smoke, sanity, regression and partialRegression
- Retry analyser applied to all tests through an annotation transformer
- TestNG listener for reporting
- Separate config files for QA and PROD environments
- Test data kept outside the tests, in JSON and Excel files
- API response validation against JSON schemas

## Project Structure
- `src/test/java/pageObjects` - page classes
- `src/test/java/testCases/e2e` - UI and end-to-end test cases
- `src/test/java/testCases/api` - AutomationExercise API test cases
- `src/test/java/api/endpoints` - AutomationExercise API endpoints
- `src/test/java/api/payload` - AutomationExercise API payloads
- `src/test/java/testCases/petstore` - Petstore API test cases, endpoints, payload and utilities
- `src/test/java/utilities` - config reader, Excel reader, JSON utility, Faker utility, retry analyser, listener and report manager
- `src/test/resources` - config files, test data, Excel data and JSON schemas

## Test Coverage

### UI and E2E
- TC01 - End-to-end user journey
- TC02 - Invalid login validation
- TC03 - Product search
- TC04 - Add to cart
- TC05 - Place order

### AutomationExercise API - 10 test cases
- TC01 - Get all products list
- TC02 - Get all brands list
- TC03 - Search product
- TC06 - Verify login with valid details
- TC09 - Verify login with invalid details
- TC10 - Create account
- TC11 - Create account with existing email
- TC12 - Delete account
- TC13 - Get user account detail by email
- TC14 - Update user account

### Petstore API - 16 test cases
- User create, get, update and delete
- Data-driven tests reading user data from Excel

## How to Run
1. Clone the repository
2. Run `mvn clean test` from the project root
   OR run `testng.xml` as a TestNG Suite from Eclipse
3. To run only the AutomationExercise API tests: `mvn test -DsuiteXmlFile=testng-api.xml`
4. To run only the Petstore API tests: `mvn test -DsuiteXmlFile=testng-petstore.xml`
5. Reports are generated in the `reports` folder
6. Logs are generated in the `logs` folder