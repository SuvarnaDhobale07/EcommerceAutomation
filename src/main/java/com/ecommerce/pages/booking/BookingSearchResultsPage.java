package com.ecommerce.pages.booking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BookingSearchResultsPage extends BookingPage {

    private static final By HEADING = By.tagName("h1");
    private static final By NAMES = By.cssSelector("[data-testid='property-card'] [data-testid='title']");
    private static final By PRICES =
            By.cssSelector("[data-testid='property-card'] [data-testid='price-and-discounted-price']");
    private static final By SCORES = By.cssSelector("[data-testid='property-card'] [data-testid='review-score']");
    private static final By FIRST_PROPERTY =
            By.cssSelector("[data-testid='property-card'] [data-testid='title-link']");
    private static final Pattern SCORE = Pattern.compile("\\d+(\\.\\d)?");

    public String getHeading() {
        waitFor(d -> d.findElement(HEADING).getText().contains("found"));
        return textOf(HEADING);
    }

    public List<String> getPropertyNames() {
        return texts(NAMES);
    }

    public List<Integer> getPrices() {
        return texts(PRICES).stream().map(BookingSearchResultsPage::toAmount).toList();
    }

    public boolean urlHasDates(String checkIn, String checkOut) {
        return becomesTrue(d -> d.getCurrentUrl().contains("checkin=" + checkIn)
                && d.getCurrentUrl().contains("checkout=" + checkOut));
    }

    public void filterByReviewScore(int minimum) {
        String filter = "review_score=" + minimum * 10;
        click(By.cssSelector("[data-filters-item='review_score:" + filter + "']"));
    }

    /** Results reload after filtering, so this polls until every score shown is high enough. */
    public boolean allScoresAreAtLeast(double minimum) {
        return becomesTrue(d -> {
            List<Double> scores = scores(d);
            return !scores.isEmpty() && scores.stream().allMatch(score -> score >= minimum);
        });
    }

    public void openFirstProperty() {
        switchToTabOpenedBy(() -> click(FIRST_PROPERTY));
    }

    private static List<Double> scores(WebDriver d) {
        return d.findElements(SCORES).stream()
                .map(e -> SCORE.matcher(e.getText()))
                .filter(Matcher::find)
                .map(m -> Double.parseDouble(m.group()))
                .toList();
    }

    private List<String> texts(By locator) {
        return waitFor(d -> {
            List<String> texts = d.findElements(locator).stream().map(e -> e.getText().trim()).toList();
            return texts.isEmpty() ? null : texts;
        });
    }
}
