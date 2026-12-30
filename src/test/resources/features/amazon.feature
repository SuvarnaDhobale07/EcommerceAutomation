@amazon
Feature: Amazon shopping

  Background:
    Given I am on the Amazon home page

  @smoke
  Scenario: Home page shows the search box and header
    Then the Amazon home page is shown

  @smoke
  Scenario Outline: Search returns matching products - <product>
    When I search Amazon for "<product>"
    Then most Amazon results mention "<keyword>"

    Examples:
      | product        | keyword |
      | wireless mouse | mouse   |
      | laptop bag     | bag     |

  Scenario: Sort results by lowest price
    When I search Amazon for "wireless mouse"
    And I sort Amazon results by "Price: Low to High"
    Then the Amazon sort order is "price-asc-rank"

  Scenario: Product page shows a title and price
    When I search Amazon for "wireless mouse"
    And I open the first Amazon product
    Then the Amazon product has a title and a price

  Scenario: A new visitor has an empty cart
    When I open the Amazon cart
    Then the Amazon cart is empty
