@flipkart
Feature: Flipkart shopping

  Background:
    Given I am on the Flipkart home page

  @smoke
  Scenario: Home page shows the search box and header
    Then the Flipkart home page is shown

  @smoke
  Scenario Outline: Search returns matching products - <product>
    When I search Flipkart for "<product>"
    Then most Flipkart results mention "<keyword>"

    Examples:
      | product        | keyword |
      | wireless mouse | mouse   |
      | laptop bag     | laptop  |

  Scenario: Sort results by lowest price
    When I search Flipkart for "wireless mouse"
    And I sort Flipkart results by "Price -- Low to High"
    Then the Flipkart sort order is "price_asc"

  Scenario: Product page shows a title and price
    When I search Flipkart for "wireless mouse"
    And I open the first Flipkart product
    Then the Flipkart product has a title and a price
