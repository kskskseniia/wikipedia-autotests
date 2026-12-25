package ru.kseniia.wiki.pages.mobile;

import ru.kseniia.wiki.config.Config;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Rectangle;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ArticleScreen {

    private static final By ARTICLE_TITLE = AppiumBy.xpath("//android.webkit.WebView[@text!='']");

    private static final By GOT_IT = AppiumBy.xpath("//*[@text='Got it']");

    private static final By WEBDRIVER_SECTION = AppiumBy.xpath("//*[@resource-id='Selenium_WebDriver']");

    private final AndroidDriver driver;

    private final WebDriverWait wait;

    public ArticleScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout("mobile.timeout"));
    }

    public String getTitle() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(GOT_IT),
                ExpectedConditions.visibilityOfElementLocated(ARTICLE_TITLE)));

        if (!driver.findElements(GOT_IT).isEmpty()) {
            driver.findElement(GOT_IT).click();

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(GOT_IT));
        }

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ARTICLE_TITLE)).getText();
    }

    public boolean isWebDriverSectionVisible() {
        int screenHeight = driver.manage().window().getSize().getHeight();

        return driver.findElements(WEBDRIVER_SECTION)
                .stream()
                .anyMatch(element -> {
                    Rectangle rect = element.getRect();

                    return element.isDisplayed()
                            && rect.getHeight() > 0
                            && rect.getY() > screenHeight * 0.15
                            && rect.getY() < screenHeight * 0.85;
                });
    }

    public boolean scrollToWebDriverSection() {
        var size = driver.manage().window().getSize();

        for (int i = 0; i < 15; i++) {
            driver.executeScript("mobile: scrollGesture", Map.of(
                    "left", (int) (size.getWidth() * 0.1),
                    "top", (int) (size.getHeight() * 0.2),
                    "width", (int) (size.getWidth() * 0.8),
                    "height", (int) (size.getHeight() * 0.6),
                    "direction", "down",
                    "percent", 0.75));

            if (isWebDriverSectionVisible()) {
                return true;
            }
        }

        return false;
    }
}