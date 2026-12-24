package ru.kseniia.wiki.pages.mobile;

import ru.kseniia.wiki.config.Config;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class SearchScreen {

    private static final By SEARCH_FIELD = AppiumBy.xpath("//*[@text='Search Wikipedia']");

    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");

    private static final By CLOSE_WIDGET = AppiumBy.accessibilityId("Close");

    private static final By NO_RESULTS = AppiumBy.xpath("//*[@text='No results']");

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public SearchScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout("mobile.timeout"));
    }

    public SearchScreen search(String query) {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(SEARCH_FIELD),
                ExpectedConditions.visibilityOfElementLocated(CLOSE_WIDGET)));

        if (!driver.findElements(CLOSE_WIDGET).isEmpty()) {
            driver.findElement(CLOSE_WIDGET).click();
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_FIELD))
                .click();

        var input = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_INPUT));

        input.clear();
        input.sendKeys(query);

        return this;
    }

    private By resultByTitle(String title) {
        return AppiumBy.xpath(
                "//android.widget.TextView[@text='" + title + "']");
    }

    public boolean isResultDisplayed(String title) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        resultByTitle(title)))
                .isDisplayed();
    }

    public ArticleScreen openArticle(String title) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        resultByTitle(title)))
                .click();

        return new ArticleScreen(driver);
    }

    public boolean isNoResultsDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(NO_RESULTS)).isDisplayed();
    }
}