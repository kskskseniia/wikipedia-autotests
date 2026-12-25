package ru.kseniia.wiki.pages.mobile;

import ru.kseniia.wiki.config.Config;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.List;
import java.util.Map;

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
        return wait.until(d -> {
            PopupHandler.dismissYearReview(driver);

            if (!driver.findElements(GOT_IT).isEmpty()) {
                driver.findElement(GOT_IT).click();
                return null;
            }

            var titles = driver.findElements(ARTICLE_TITLE);

            if (!titles.isEmpty() && titles.get(0).isDisplayed()) {
                String title = titles.get(0).getText();

                if (!title.isBlank()) {
                    return title;
                }
            }

            return null;
        });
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
        for (int i = 0; i < 20; i++) {
            PopupHandler.dismissYearReview(driver);

            if (!driver.findElements(GOT_IT).isEmpty()) {
                driver.findElement(GOT_IT).click();
            }

            swipeUp();

            if (isWebDriverSectionVisible()) {
                return true;
            }
        }

        return false;
    }

    private void swipeUp() {
        var size = driver.manage().window().getSize();

        int x = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.75);
        int endY = (int) (size.getHeight() * 0.25);

        PointerInput finger = new PointerInput(
                PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 0);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x, startY));

        swipe.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                x, endY));

        swipe.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
}