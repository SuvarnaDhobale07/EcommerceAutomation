package com.ecommerce.pages.flipkart;

import org.openqa.selenium.By;

public class FlipkartProductPage extends FlipkartPage {

    private static final By TITLE = By.tagName("h1");
    /** First price after the title; earlier prices on the page belong to adverts. */
    private static final By PRICE =
            By.xpath("(//h1/following::*[not(*) and starts-with(normalize-space(),'₹')])[1]");

    public String getTitle() {
        return textOf(TITLE);
    }

    public int getPrice() {
        return toAmount(textOf(PRICE));
    }
}
