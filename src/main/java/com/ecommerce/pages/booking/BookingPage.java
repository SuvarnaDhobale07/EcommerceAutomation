package com.ecommerce.pages.booking;

import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;

/** Common to all Booking.com pages. */
abstract class BookingPage extends BasePage {

    private static final By CLOSE_SIGN_IN =
            By.cssSelector("[role='dialog'] button[aria-label^='Dismiss sign']");

    @Override
    protected void closePopups() {
        driver.findElements(CLOSE_SIGN_IN).stream().filter(e -> e.isDisplayed()).findFirst().ifPresent(e -> e.click());
    }

    protected static By testId(String id) {
        return By.cssSelector("[data-testid='" + id + "']");
    }
}
