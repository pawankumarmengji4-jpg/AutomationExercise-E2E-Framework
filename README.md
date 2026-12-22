# AutomationExercise E2E Framework

End-to-end test automation framework covering UI and REST API testing, built with Selenium WebDriver, Rest Assured and TestNG.

## Tech Stack
- Java
- Selenium WebDriver
- Rest Assured
- TestNG
- Maven
- Log4j2 for logging
- Extent Reports for reporting
- JSON for test data

## Framework Design
- Page Object Model - page classes in `src/test/java/pageObjects`
- UI test cases in `src/test/java/testCases/ui`
- End-to-end test cases in `src/test/java/testCases/e2e`
- AutomationExercise API test cases in `src/test/java/testCases/api`
- AutomationExercise API endpoints and payloads in `src/test/java/api`
- Petstore API test cases in `src/test/java/testCases/petstore`
- Utilities in `src/test/java/utilities`
- Test data in JSON files, no hard-coded data in tests

## Test Coverage

### UI and E2E
- TC01 - End-to-end flow: register, search, add to cart, place order
- TC02 - Invalid login validation
- TC03 - Product search
- TC04 - Add to cart
- TC05 - Place order

### API
- AutomationExercise API - 10 test cases
- Petstore API - 16 test cases covering user create, get, update and delete, with data-driven tests

## How to Run
1. Clone the repository
2. Run `mvn clean test` from the project root
   OR run `testng.xml` as a TestNG Suite from Eclipse
3. To run only the AutomationExercise API tests: `mvn test -DsuiteXmlFile=testng-api.xml`
4. To run only the Petstore API tests: `mvn test -DsuiteXmlFile=testng-petstore.xml`
5. Reports are generated in the `reports` folder
6. Logs are generated in the `logs` folder