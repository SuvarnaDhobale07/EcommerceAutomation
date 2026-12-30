package com.ecommerce.pages.amazon;

import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;

public class AmazonProductPage extends BasePage {

    private static final By TITLE = By.id("productTitle");
    private static final By PRICE = By.cssSelector("#corePriceDisplay_desktop_feature_div .a-price-whole");

    public String getTitle() {
        return textOf(TITLE);
    }

    public int getPrice() {
        return toAmount(textOf(PRICE));
    }
}
