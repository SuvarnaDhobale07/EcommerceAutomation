package com.ecommerce.steps;

import com.ecommerce.pages.booking.BookingHomePage;
import com.ecommerce.pages.booking.BookingPropertyPage;
import com.ecommerce.pages.booking.BookingSearchResultsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** Dates are always relative to today, so the scenarios never go out of date. Nothing is booked. */
public class BookingSteps {

    private final BookingHomePage homePage = new BookingHomePage();
    private final BookingSearchResultsPage resultsPage = new BookingSearchResultsPage();
    private final BookingPropertyPage propertyPage = new BookingPropertyPage();
    private LocalDate checkIn;
    private LocalDate checkOut;
    private String propertyName;

    @Given("I am on the Booking home page")
    public void openHomePage() {
        homePage.open();
    }

    @When("I search Booking for {string} from {int} days ahead for {int} nights")
    public void search(String city, int daysAhead, int nights) {
        checkIn = LocalDate.now().plusDays(daysAhead);
        checkOut = checkIn.plusDays(nights);
        homePage.enterDestination(city);
        homePage.selectDates(checkIn, checkOut);
        homePage.search();
    }

    @When("I filter Booking results by review score {int} and above")
    public void filterByScore(int minimum) {
        resultsPage.filterByReviewScore(minimum);
    }

    @When("I open the first Booking property")
    public void openFirstProperty() {
        propertyName = resultsPage.getPropertyNames().get(0);
        resultsPage.openFirstProperty();
    }

    @Then("the Booking search form is shown")
    public void searchFormIsShown() {
        assertTrue(homePage.isOpen(), "Booking search form is not shown");
    }

    @Then("the default occupancy is {string}")
    public void occupancyIs(String expected) {
        assertEquals(homePage.getOccupancy(), expected);
    }

    @Then("the Booking results are for {string}")
    public void resultsAreFor(String city) {
        String heading = resultsPage.getHeading();
        assertTrue(heading.contains(city), "Unexpected results heading: " + heading);
    }

    @Then("the Booking results use my dates")
    public void resultsUseMyDates() {
        assertTrue(resultsPage.urlHasDates(checkIn.toString(), checkOut.toString()),
                "Results are not for " + checkIn + " to " + checkOut);
    }

    @Then("every Booking price is above zero")
    public void pricesAreAboveZero() {
        List<Integer> prices = resultsPage.getPrices();
        assertTrue(prices.stream().allMatch(price -> price > 0), "Unexpected prices: " + prices);
    }

    @Then("every Booking review score is at least {int}")
    public void scoresAreAtLeast(int minimum) {
        assertTrue(resultsPage.allScoresAreAtLeast(minimum), "A review score is below " + minimum);
    }

    @Then("that property page opens")
    public void propertyPageOpens() {
        assertTrue(propertyPage.isOpenFor(propertyName), "Page did not open for " + propertyName);
    }
}
