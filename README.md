# AutomationExercise E2E Framework

[![CI](https://github.com/pawankumarmengji4-jpg/AutomationExercise-E2E-Framework/actions/workflows/ci.yml/badge.svg)](https://github.com/pawankumarmengji4-jpg/AutomationExercise-E2E-Framework/actions/workflows/ci.yml)

End-to-end test automation framework covering UI and REST API testing, built with Selenium WebDriver, Rest Assured and TestNG. UI tests can run locally, on a Selenium Grid running in Docker, in Jenkins, or in GitHub Actions.

The framework tests two applications:

- **AutomationExercise** - UI end-to-end flows and its REST API
- **Swagger Petstore** - REST API testing, including topics the AutomationExercise API does not support, such as token based authentication and cookies

## Tech Stack

- Java
- Selenium WebDriver
- Selenium Grid 4 for parallel execution on containerised Chrome nodes
- Docker and Docker Compose
- Rest Assured
- TestNG
- Maven
- Apache POI for Excel test data
- Java Faker for generating test data
- Jackson for building JSON payloads in code
- Log4j2 for logging
- Extent Reports for reporting
- JSON schema validation for API responses
- Jenkins and GitHub Actions for CI/CD

## Framework Features

- Page Object Model, page classes in `src/test/java/pageObjects`
- Layered API design, endpoints, payloads and request/response specifications kept separate from tests
- ThreadLocal WebDriver, so parallel tests do not interfere with each other
- ThreadLocal ExtentTest, so parallel results are reported correctly
- Parallel execution, UI suite runs with thread-count 2, API suite with thread-count 3
- Optional Selenium Grid execution through RemoteWebDriver, tests run on Chrome nodes running in Docker containers instead of a local browser
- Tests grouped as smoke, sanity, regression and partialRegression
- Retry analyser applied to tests through an annotation transformer
- TestNG listener for logging, screenshots and reporting
- Screenshots captured on test failure and on test skip, with the failure reason logged in the report
- Separate config files for QA and PROD environments
- Test data kept outside the tests, in JSON and Excel files
- API response validation against JSON schemas
- Token handling through a dedicated TokenManager

## Project Structure

- `src/test/java/pageObjects` - page classes for the UI tests
- `src/test/java/testCases/e2e` - UI and end-to-end test cases
- `src/test/java/testCases/api` - AutomationExercise API test cases
- `src/test/java/api/endpoints` - AutomationExercise API endpoints and routes
- `src/test/java/api/payload` - AutomationExercise API payloads
- `src/test/java/api/auth` - token management
- `src/test/java/api/specification` - reusable request and response specifications
- `src/test/java/testCases/petstore` - Petstore endpoints, payload, utilities and test cases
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

### Petstore API - 22 tests

- User CRUD flow: create, login, get, update, delete, with a follow-up check that a deleted user returns 404
- Data-driven tests reading user data from Excel, create, get and delete for each row
- Auth header test: token extracted from the login response and sent in the Authorization header
- Cookie test: cookie received from the server and sent back in the next request
- Payload handling: request body built as a JSON object in code, and request body sent directly from a JSON file
- File upload test: image uploaded as multipart form data

## How to Run

Clone the repository, then run from the project root:

```bash
# Full suite (UI + E2E)
mvn clean test

# Only UI and E2E tests
mvn test -DsuiteXmlFile=testng.xml

# Only AutomationExercise API tests
mvn test -DsuiteXmlFile=testng-api.xml

# Only Petstore API tests
mvn test -DsuiteXmlFile=testng-petstore.xml
```

The suite can also be run from Eclipse by running `testng.xml` as a TestNG Suite.

- Reports are generated in the `reports` folder
- Screenshots are generated in the `screenshots` folder
- Logs are generated in the `logs` folder

## Selenium Grid with Docker

UI tests can run on a Selenium Grid instead of a local browser. The Grid is defined in `docker-compose.yml` and runs Chrome nodes in Docker containers, so no local Chrome installation is needed and tests can run in parallel across nodes.

Start the Grid with 3 Chrome nodes:

```bash
docker compose up -d --scale chrome=3
```

Check that it is running:

```bash
docker compose ps
```

The Grid console is available at `http://localhost:4444`, where the registered nodes and active sessions can be seen. Tests connect to the Grid through `RemoteWebDriver` pointing at `http://localhost:4444`.

Stop the Grid when done:

```bash
docker compose down
```

## Reporting

An Extent Report is generated after every run in the `reports` folder. The report is generated in offline mode (`setOfflineMode(true)`), so its CSS and JavaScript are bundled inside the HTML file instead of being loaded from a CDN. This means the report renders correctly when opened from Jenkins, where the default Content Security Policy blocks external resources, and it also works without an internet connection.

Screenshots are attached to the report for failed and skipped tests. Skipped tests also log the reason for the skip, which is useful when a test is marked as skipped after a failed attempt is retried.

## CI/CD

### GitHub Actions
The workflow is defined in `.github/workflows/ci.yml`. It checks out the code, sets up Java, starts the Selenium Grid with Docker Compose and waits for it to report ready before running the UI tests, so the tests run automatically without a local machine. Build status, logs and the uploaded report are available in the Actions tab of this repository.

> Note: AutomationExercise jobs (UI and API) are non-blocking in CI because the site's bot check intermittently blocks GitHub-hosted runners and returns a verification page instead of the site or JSON. The Petstore API job is blocking and must pass. UI and API tests pass when run locally.

### Jenkins
A Jenkinsfile is included in the project root. The pipeline pulls the code from Git, runs the Maven suite and archives the reports after execution, so results can be reviewed from the Jenkins build page. The Extent Report is available under the build's archived artifacts and opens with full styling because it is generated in offline mode, so no change to Jenkins' Content Security Policy is needed.
