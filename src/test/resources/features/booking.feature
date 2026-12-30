@booking
Feature: Booking.com hotel search

  Background:
    Given I am on the Booking home page

  @smoke
  Scenario: Home page shows the search form
    Then the Booking search form is shown
    And the default occupancy is "2 adults · 0 children · 1 room"

  @smoke
  Scenario Outline: Search hotels by city and dates - <city>
    When I search Booking for "<city>" from 30 days ahead for <nights> nights
    Then the Booking results are for "<city>"
    And the Booking results use my dates
    And every Booking price is above zero

    Examples:
      | city   | nights |
      | Goa    | 2      |
      | Mumbai | 3      |

  Scenario: Filter hotels by review score
    When I search Booking for "Goa" from 30 days ahead for 2 nights
    And I filter Booking results by review score 8 and above
    Then every Booking review score is at least 8

  Scenario: Open a hotel from the results
    When I search Booking for "Goa" from 30 days ahead for 2 nights
    And I open the first Booking property
    Then that property page opens
