package com.ecommerce.pages.flipkart;

import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;

/** Common to all Flipkart pages. Class names there are generated, so locators avoid them. */
abstract class FlipkartPage extends BasePage {

    private static final By CLOSE_LOGIN = By.xpath("//span[@role='button' and normalize-space()='✕']");

    @Override
    protected void closePopups() {
        driver.findElements(CLOSE_LOGIN).stream().filter(e -> e.isDisplayed()).findFirst().ifPresent(e -> e.click());
    }
}
