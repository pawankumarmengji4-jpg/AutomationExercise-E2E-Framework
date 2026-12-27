# AutomationExercise E2E Framework

[![CI](https://github.com/pawankumarmengji4-jpg/AutomationExercise-E2E-Framework/actions/workflows/ci.yml/badge.svg)](https://github.com/pawankumarmengji4-jpg/AutomationExercise-E2E-Framework/actions/workflows/ci.yml)

End-to-end test automation framework covering UI, REST API and BDD testing, built with Selenium WebDriver, Rest Assured, TestNG and Cucumber. 57 tests in total across four suites. UI tests run in parallel on a Selenium Grid with Chrome nodes running in Docker containers, and the same setup is used locally, in Jenkins and in GitHub Actions.

The framework tests four applications:

- **AutomationExercise** - UI end-to-end flows, its REST API, and BDD scenarios
- **Swagger Petstore** - REST API testing, including topics the AutomationExercise API does not support, such as token based authentication and cookies
- **DummyJSON** - JWT authentication, login token cached and sent as a Bearer header
- **Duende demo identity server** - OAuth2 client credentials grant, expiry-aware token caching

## Tech Stack

- Java 17, CI runs on Java 21
- Selenium WebDriver 4.18.1
- Selenium Grid 4, hub and Chrome nodes in Docker
- Docker and Docker Compose
- Rest Assured 5.4.0
- TestNG 7.8.0
- Cucumber 7.18.0 for BDD, Gherkin feature files with a TestNG runner
- Maven
- Apache POI for Excel test data
- Datafaker for generating test data
- Jackson and Gson for JSON handling
- Log4j2 for logging
- Extent Reports 5.1.1 for reporting
- JSON schema validation for API responses
- Jenkins and GitHub Actions for CI/CD

## Framework Features

- Page Object Model, page classes in `src/test/java/pageObjects`
- Explicit waits (WebDriverWait) inside page-object checks, so assertions wait for elements to be visible instead of checking isDisplayed() immediately; no Thread.sleep anywhere, which keeps slow page loads from causing flaky failures
- Layered API design, endpoints, payloads and request/response specifications kept separate from tests
- ThreadLocal WebDriver, so parallel tests do not interfere with each other
- ThreadLocal ExtentTest, so parallel results are reported correctly
- Parallel execution at class level, UI suite and API suite both run with thread-count 3, Petstore suite runs sequentially
- UI tests run on Selenium Grid through RemoteWebDriver, one Chrome node per parallel thread
- Retry analyser applied through an annotation transformer in the UI suite
- TestNG listener for logging, screenshots and reporting
- Screenshots captured on test failure and on test skip, with the failure reason logged in the report
- Separate config files for QA and PROD environments, selected with `-Denv`
- Test data kept outside the tests, in JSON and Excel files
- API response validation against JSON schemas
- JWT token handling through a dedicated TokenManager: cached login, Bearer header injection, negative 401 tests
- OAuth2 client credentials through a dedicated OAuthTokenManager: client_id/client_secret/scope from config, token cached and refreshed before its 75 second expiry, negative 401 tests
- BDD layer with Cucumber: feature files in `src/test/resources/features`, step definitions reuse the same page objects and API endpoints as the TestNG tests, so there is no duplicated locator or request code
- Scenario Outline with Examples for data-driven BDD, one search scenario runs for three search terms
- Cucumber hooks start and quit the Grid browser per scenario, with a screenshot attached to the report on failure
- Negative API tests verify 404 responses for non-existent pets, users and orders, using ids that cannot exist on the shared demo server

## Project Structure

- `src/test/java/pageObjects` - page classes for the UI tests
- `src/test/java/testCases/e2e` - UI and end-to-end test cases
- `src/test/java/testCases/api` - AutomationExercise API test cases
- `src/test/java/api/endpoints` - AutomationExercise API endpoints and routes
- `src/test/java/api/payload` - AutomationExercise API payloads
- `src/test/java/api/auth` - token management
- `src/test/java/api/specification` - reusable request and response specifications
- `src/test/java/testCases/petstore` - Petstore endpoints, payload, utilities and test cases
- `src/test/java/stepDefinitions` - Cucumber step definitions and hooks
- `src/test/java/runners` - Cucumber TestNG runner
- `src/test/resources/features` - Gherkin feature files
- `src/test/java/utilities` - config reader, Excel reader, JSON utility, Faker utility, retry analyser, listener and report manager
- `src/test/resources` - config files, test data, Excel data, JSON schemas and files used for upload tests
- `docker-compose.yml` - Selenium Grid hub and Chrome node definition
- `Jenkinsfile` - Jenkins pipeline definition
- `.github/workflows/ci.yml` - GitHub Actions workflow

## Test Coverage

### UI and E2E - 5 test cases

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

Note: this API accepts form data, not a JSON body, and it does not issue an auth token. Those topics are covered separately in the Petstore suite below.

### Petstore API - 9 test classes, 38 tests

- User CRUD flow: create, login, get, update, delete, with a follow-up check that a deleted user returns 404
- Data-driven tests reading user data from Excel, create, get and delete for each row
- JWT auth tests (DummyJSON): TokenManager logs in with config-driven credentials, caches the accessToken thread-safely via getOrFetchToken(), and sends it as a Bearer header; missing and invalid token cases assert 401
- OAuth2 client credentials tests (Duende demo): OAuthTokenManager fetches a token with client_id/client_secret and scope, caches it expiry-aware (75s token, refreshed before expiry), and asserts client_id/scope claims plus 401 for missing/invalid token
- Cookie test: cookie received from the server and sent back in the next request
- API key auth test: creates a pet, then deletes it sending the config-driven petstore_api_key value as the api_key header
- Payload handling: request body built as a JSON object in code, and request body sent directly from a JSON file
- Pet CRUD flow: create, get, update, delete, verified by a follow-up GET after update and after delete
- File upload test: image uploaded as multipart form data
- Negative tests: non-numeric pet id, deleting a non-existent pet, non-existent user and non-existent order all return 404

### Cucumber BDD - 4 scenarios

- Invalid login is rejected on UI and API
- Product search scenario outline, runs for Dress, Top and Jeans, verifies the UI result list and the search API response in the same scenario

## How to Run

Clone the repository, then run from the project root:

```bash
# UI and E2E tests, default suite
mvn clean test

# Only UI and E2E tests
mvn test -DsuiteXmlFile=testng.xml

# Only AutomationExercise API tests
mvn test -DsuiteXmlFile=testng-api.xml

# Only Petstore API tests
mvn test -DsuiteXmlFile=testng-petstore.xml

# Only Cucumber BDD scenarios, needs the Grid running
mvn test -DsuiteXmlFile=testng-cucumber.xml

# Run against a specific environment, headless
mvn test -DsuiteXmlFile=testng.xml -Denv=qa -Dheadless=true
```

The suite can also be run from Eclipse by running `testng.xml` as a TestNG Suite.

- Reports are generated in the `reports` folder, including `cucumber-report.html` and `cucumber.json`
- Screenshots are generated in the `screenshots` folder
- Logs are generated in the `logs` folder

## Selenium Grid with Docker

UI tests run on a Selenium Grid instead of a local browser. The Grid is defined in `docker-compose.yml` with a hub service and a Chrome node service. Each node allows one session at a time, so the number of nodes matches the UI suite thread-count of 3.

Start the Grid with 3 Chrome nodes:

```bash
docker compose up -d --scale chrome=3
```

Check that it is running:

```bash
docker compose ps
```

The Grid console is available at `http://localhost:4444`, where the registered nodes and active sessions can be seen. Tests connect to the Grid through `RemoteWebDriver` pointing at `http://localhost:4444`. Node screens can be viewed over VNC on ports 7900 to 7902.

Stop the Grid when done:

```bash
docker compose down
```

## Reporting

An Extent Report is generated after every run in the `reports` folder. The report is generated in offline mode (`setOfflineMode(true)`), so its CSS and JavaScript are bundled inside the HTML file instead of being loaded from a CDN. This means the report renders correctly when opened from Jenkins, where the default Content Security Policy blocks external resources, and it also works without an internet connection.

Screenshots are attached to the report for failed and skipped tests. Skipped tests also log the reason for the skip, which is useful when a test is marked as skipped after a failed attempt is retried.

Cucumber generates its own HTML report at `reports/cucumber-report.html` and a JSON report at `reports/cucumber.json`, which Jenkins can use to publish scenario results.

## CI/CD

### GitHub Actions

The workflow is defined in `.github/workflows/ci.yml` and runs on push and pull request to `main`. It has four jobs, UI, AutomationExercise API, Petstore API and Cucumber BDD. The UI and Cucumber jobs start the Selenium Grid with Docker Compose, wait for the Grid to report ready, then run the tests headless. Reports and screenshots are uploaded as build artifacts.

> Note: AutomationExercise jobs (UI and API) are non-blocking in CI because the site's bot check intermittently blocks GitHub-hosted runners and returns a verification page instead of the site or JSON. The Petstore API job is blocking and must pass. UI and API tests pass when run locally.

### Jenkins
A Jenkinsfile is included in the project root. The pipeline is parameterised, the suite and environment are selected at build time:

- `SUITE` - `testng-petstore.xml`, `testng-api.xml` or `testng.xml`
- `ENV` - `qa` or `prod`

When the UI suite is selected, the pipeline starts the Selenium Grid with 3 Chrome nodes and waits for it to report ready before running the tests. API suites skip the Grid stage. After execution the Extent Report is archived as a build artifact, TestNG results are published through the JUnit publisher, and the Grid is shut down. The report opens with full styling from the build page because it is generated in offline mode, so no change to Jenkins' Content Security Policy is needed.


