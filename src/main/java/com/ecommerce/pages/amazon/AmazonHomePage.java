package com.ecommerce.pages.amazon;

import com.ecommerce.config.Config;
import com.ecommerce.pages.BasePage;
import org.openqa.selenium.By;

public class AmazonHomePage extends BasePage {

    private static final By SEARCH_BOX = By.id("twotabsearchtextbox");
    private static final By SEARCH_BUTTON = By.id("nav-search-submit-button");
    private static final By CART = By.id("nav-cart");

    public void open() {
        openUrl(Config.get("amazon.url"));
    }

    public boolean isOpen() {
        return isShown(SEARCH_BOX) && isShown(CART);
    }

    public void search(String product) {
        type(SEARCH_BOX, product);
        click(SEARCH_BUTTON);
    }

    public void openCart() {
        click(CART);
    }
}
