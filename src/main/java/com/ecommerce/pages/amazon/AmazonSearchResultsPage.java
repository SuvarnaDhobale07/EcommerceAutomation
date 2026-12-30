package com.ecommerce.pages.amazon;

import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AmazonSearchResultsPage extends BasePage {

    private static final String CARD = "div[data-component-type='s-search-result']";
    private static final By TITLES = By.cssSelector(CARD + " h2");
    private static final By FIRST_PRODUCT = By.cssSelector(CARD + " a[href*='/dp/']");
    private static final By SORT = By.id("s-result-sort-select");

    public List<String> getTitles() {
        return waitFor(d -> {
            List<String> titles = d.findElements(TITLES).stream().map(e -> e.getText().trim()).toList();
            return titles.isEmpty() ? null : titles;
        });
    }

    /** The visible drop-down is a styled button over a real select, so the select is used directly. */
    public void sortBy(String option) {
        new Select(waitFor(d -> d.findElement(SORT))).selectByVisibleText(option);
    }

    public boolean isSortedBy(String urlValue) {
        return becomesTrue(d -> d.getCurrentUrl().contains("s=" + urlValue));
    }

    /** Opened by address so it works whether or not Amazon uses a new tab. */
    public void openFirstProduct() {
        openUrl(waitFor(d -> d.findElement(FIRST_PRODUCT)).getAttribute("href"));
    }
}
