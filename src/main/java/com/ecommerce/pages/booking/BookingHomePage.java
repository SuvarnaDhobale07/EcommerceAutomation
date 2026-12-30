package com.ecommerce.pages.booking;

import com.ecommerce.config.Config;
import org.openqa.selenium.By;
import org.testng.SkipException;

import java.time.LocalDate;

public class BookingHomePage extends BookingPage {

    private static final By DESTINATION = By.name("ss");
    private static final By DATES = testId("searchbox-dates-container");
    private static final By CALENDAR = testId("searchbox-datepicker-calendar");
    private static final By NEXT_MONTH = By.cssSelector("button[aria-label='Next month']");
    private static final By OCCUPANCY = testId("occupancy-config");
    private static final By SEARCH = By.xpath("//button[@type='submit' and normalize-space()='Search']");
    private static final By RESULTS = testId("property-card");
    private static final By CITY_PAGE = By.xpath("//h1[starts-with(normalize-space(),'Search hotels in')]");

    public void open() {
        openUrl(Config.get("booking.url"));
    }

    public boolean isOpen() {
        return isShown(DESTINATION) && isShown(DATES) && isShown(OCCUPANCY);
    }

    /** Picks the first suggestion, as a user would. */
    public void enterDestination(String destination) {
        type(DESTINATION, destination);
        click(By.xpath("(//*[@data-testid='autocomplete-result'][contains(.,'" + destination + "')])[1]"));
    }

    public void selectDates(LocalDate checkIn, LocalDate checkOut) {
        if (!isShownNow(CALENDAR)) {
            click(DATES);
        }
        visible(CALENDAR);
        pick(checkIn);
        pick(checkOut);
    }

    public String getOccupancy() {
        return textOf(OCCUPANCY);
    }

    /**
     * Booking.com redirects automated browsers from the results to a "Search hotels in <city>" page.
     * That is the site refusing automation, not a bug, so the scenario is skipped.
     */
    public void search() {
        click(SEARCH);
        waitFor(d -> isShownNow(RESULTS) || isShownNow(CITY_PAGE));
        if (!isShownNow(RESULTS)) {
            throw new SkipException("Booking.com redirected the search to " + driver.getCurrentUrl());
        }
    }

    private boolean isShownNow(By locator) {
        return driver.findElements(locator).stream().anyMatch(e -> e.isDisplayed());
    }

    /** The calendar shows two months; move forward until the date is there (a year at most). */
    private void pick(LocalDate date) {
        By day = By.cssSelector("[data-date='" + date + "']");
        for (int i = 0; i < 12 && driver.findElements(day).isEmpty(); i++) {
            click(NEXT_MONTH);
        }
        click(day);
    }
}
