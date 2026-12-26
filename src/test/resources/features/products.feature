Feature: Product search

  @sanity @regression
  Scenario Outline: Search returns matching products on UI and API
    Given the user is on the products page
    When the user searches for "<product>"
    Then searched products should be displayed
    And at least one product should be listed
    And the search API should return success for "<product>"

    Examples:
      | product |
      | Dress   |
      | Top     |
      | Jeans   |