package com.ecommerce.pages.flipkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class FlipkartSearchResultsPage extends FlipkartPage {

    private static final By CARDS = By.cssSelector("div[data-id]");
    private static final By TITLE_LINK = By.cssSelector("a[title]");
    private static final By IMAGE = By.cssSelector("img[alt]");
    private static final By FIRST_PRODUCT = By.cssSelector("div[data-id] a[href*='/p/']");

    public List<String> getTitles() {
        return waitFor(d -> {
            List<String> titles = d.findElements(CARDS).stream()
                    .map(FlipkartSearchResultsPage::titleOf).filter(Objects::nonNull).toList();
            return titles.isEmpty() ? null : titles;
        });
    }

    public void sortBy(String option) {
        click(By.xpath("//div[not(*) and normalize-space()='" + option + "']"));
    }

    public boolean isSortedBy(String urlValue) {
        return becomesTrue(d -> d.getCurrentUrl().contains("sort=" + urlValue));
    }

    /** Flipkart opens products in a new tab. */
    public void openFirstProduct() {
        switchToTabOpenedBy(() -> click(FIRST_PRODUCT));
    }

    /** Card layout depends on the category: the title is on the link, on the image, or on both. */
    private static String titleOf(WebElement card) {
        return Stream.concat(
                        card.findElements(TITLE_LINK).stream().map(e -> e.getAttribute("title")),
                        card.findElements(IMAGE).stream().map(e -> e.getAttribute("alt")))
                .filter(text -> text != null && !text.isBlank())
                .findFirst()
                .orElse(null);
    }
}
