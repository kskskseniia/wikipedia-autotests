package ru.kseniia.wiki.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ru.kseniia.wiki.config.Config;

public class HomeScreen {

    private static final By HOME = AppiumBy.xpath("//*[@text='Home']");

    private static final By SEARCH = AppiumBy.xpath("//*[@text='Search']");

    private static final By COMMUNITY = AppiumBy.xpath("//*[@text='Community']");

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

    public void dismissYearInReview() {
        By review = AppiumBy.xpath(
                "//*[contains(@text, 'Year in Review') " +
                        "or contains(@text, 'YEAR IN REVIEW')]");

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(HOME),
                ExpectedConditions.visibilityOfElementLocated(review)));

        if (!driver.findElements(review).isEmpty()) {
            driver.navigate().back();
        }
    }

    public SearchScreen openSearch() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH))
                .click();

        return new SearchScreen(driver);
    }
}