package ru.kseniia.wiki.pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import ru.kseniia.wiki.config.Config;

public class HomeScreen {

    private static final By HOME = AppiumBy.xpath("//*[@text='Home']");

    private static final By SEARCH = AppiumBy.xpath("//*[@text='Search']");

    private static final By COMMUNITY = AppiumBy.xpath("//*[@text='Community']");

    private static final By FORWARD = AppiumBy.xpath(
            "//*[@content-desc='Forward']/ancestor-or-self::*[@clickable='true'][1]");

    private static final By SKIP = AppiumBy.xpath(
            "//*[@text='Skip']/ancestor-or-self::*[@clickable='true'][1]");

    private static final By REVIEW = AppiumBy.xpath(
            "//*[contains(@text, 'Year in Review') " +
                    "or contains(@text, 'YEAR IN REVIEW')]");

    private final WebDriverWait wait;

    private final AndroidDriver driver;

    public HomeScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout("mobile.timeout"));
    }

    public boolean isHomeDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(HOME)).isDisplayed();
    }

    public boolean isSearchDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(SEARCH)).isDisplayed();
    }

    public boolean isCommunityDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(COMMUNITY)).isDisplayed();
    }

    public void prepare() {
        for (int step = 0; step < 7; step++) {
            By action = wait.until(d -> {
                for (By locator : new By[] { SKIP, FORWARD, REVIEW, HOME }) {
                    if (d.findElements(locator).stream()
                            .anyMatch(element -> element.isDisplayed())) {
                        return locator;
                    }
                }
                return null;
            });

            if (action == HOME) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH));
                return;
            }

            if (action == REVIEW) {
                driver.navigate().back();
                wait.until(ExpectedConditions.invisibilityOfElementLocated(REVIEW));
            } else {
                wait.until(ExpectedConditions.elementToBeClickable(action))
                        .click();
            }
        }

        throw new IllegalStateException(
                "Не удалось завершить первоначальную настройку Wikipedia");
    }

    public SearchScreen openSearch() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH))
                .click();

        return new SearchScreen(driver);
    }
}