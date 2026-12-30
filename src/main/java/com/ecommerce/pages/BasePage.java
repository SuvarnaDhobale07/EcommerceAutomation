package com.ecommerce.pages;

import com.ecommerce.config.Config;
import com.ecommerce.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
import java.util.function.Function;

/** Common actions shared by every page. All waiting is explicit; there is no Thread.sleep. */
public abstract class BasePage {

    protected final WebDriver driver = DriverFactory.get();
    private final WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("timeout.seconds")));

    protected BasePage() {
        wait.pollingEvery(Duration.ofMillis(250)).ignoring(StaleElementReferenceException.class);
    }

    /** Closes login or offer popups. Sites that have them override this. */
    protected void closePopups() {
    }

    protected void openUrl(String url) {
        driver.get(url);
        BotCheck.skipIfShown(driver);
    }

    /** Waits for the condition. On timeout, a bot check skips the scenario; anything else fails it. */
    protected <T> T waitFor(Function<WebDriver, T> condition) {
        try {
            return wait.until(condition);
        } catch (TimeoutException e) {
            BotCheck.skipIfShown(driver);
            throw e;
        }
    }

    protected WebElement visible(By locator) {
        return waitFor(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Clicks when possible. A popup may cover the element, so popups are closed between attempts. */
    protected void click(By locator) {
        waitFor(d -> {
            try {
                WebElement element = ExpectedConditions.elementToBeClickable(locator).apply(d);
                if (element == null) {
                    return false;
                }
                element.click();
                return true;
            } catch (ElementClickInterceptedException e) {
                closePopups();
                return false;
            }
        });
    }

    protected void type(By locator, String text) {
        click(locator);
        WebElement field = visible(locator);
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        field.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    protected boolean isShown(By locator) {
        return becomesTrue(d -> d.findElement(locator).isDisplayed());
    }

    /** Polls until the condition is true; returns false (instead of throwing) if it never is. */
    protected boolean becomesTrue(Function<WebDriver, Boolean> condition) {
        try {
            return waitFor(condition);
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Runs an action that opens a new tab, then moves to that tab. */
    protected void switchToTabOpenedBy(Runnable action) {
        Set<String> before = driver.getWindowHandles();
        action.run();
        String opened = waitFor(d -> d.getWindowHandles().stream()
                .filter(handle -> !before.contains(handle))
                .findFirst()
                .orElse(null));
        driver.switchTo().window(opened);
    }

    /** "₹ 1,299" becomes 1299. */
    protected static int toAmount(String price) {
        return Integer.parseInt(price.replaceAll("\\.\\d+$", "").replaceAll("\\D", ""));
    }
}
