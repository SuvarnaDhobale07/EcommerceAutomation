package com.ecommerce.pages.flipkart;

import com.ecommerce.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class FlipkartHomePage extends FlipkartPage {

    private static final By SEARCH_BOX = By.cssSelector("input[name='q']:not([readonly])");
    private static final By LOGIN = By.xpath("//a[contains(@href,'/login')]");

    public void open() {
        openUrl(Config.get("flipkart.url"));
    }

    public boolean isOpen() {
        return isShown(SEARCH_BOX) && isShown(LOGIN);
    }

    public void search(String product) {
        type(SEARCH_BOX, product);
        visible(SEARCH_BOX).sendKeys(Keys.ENTER);
        waitFor(d -> d.getCurrentUrl().contains("/search"));
    }
}
