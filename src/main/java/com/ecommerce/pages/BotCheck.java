package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.SkipException;

import java.util.List;

/**
 * Live shopping sites sometimes show a CAPTCHA or block automated browsers.
 * That is not a product bug, so the scenario is skipped. The check is never bypassed.
 */
public final class BotCheck {

    private static final By CAPTCHA_FORM = By.cssSelector("form[action*='validateCaptcha'], #captcha-container");
    private static final List<String> BLOCKED_TITLES =
            List.of("captcha", "robot check", "access denied", "are you a human");

    private BotCheck() {
    }

    public static void skipIfShown(WebDriver driver) {
        String title = driver.getTitle().toLowerCase();
        if (BLOCKED_TITLES.stream().anyMatch(title::contains) || !driver.findElements(CAPTCHA_FORM).isEmpty()) {
            throw new SkipException("Site showed a bot check at " + driver.getCurrentUrl());
        }
    }
}
