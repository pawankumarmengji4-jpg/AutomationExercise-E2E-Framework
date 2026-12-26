Feature: Login

  @smoke @regression
  Scenario: Invalid login is rejected on UI and API
    Given the user is on the login page
    When the user logs in with invalid credentials from test data
    Then the user should not be logged in
    And an error message should be displayed
    And the API should not return user exists for the same credentials