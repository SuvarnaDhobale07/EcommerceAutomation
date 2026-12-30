package com.ecommerce.pages.amazon;

import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;

public class AmazonCartPage extends BasePage {

    private static final By EMPTY_MESSAGE =
            By.xpath("//*[self::h1 or self::h2 or self::h3][contains(normalize-space(),'Cart is empty')]");

    public boolean isEmpty() {
        return isShown(EMPTY_MESSAGE);
    }
}
