package ru.kseniia.wiki.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.kseniia.wiki.config.Config;

public final class PopupHandler {

    public static final By YEAR_REVIEW =
            AppiumBy.accessibilityId(
                    "Explore your Wikipedia Year in Review"
            );

    private static final By CLOSE =
            AppiumBy.xpath(
                    "//*[@content-desc='Close']" +
                    "/ancestor-or-self::*[@clickable='true'][1]"
            );

    private PopupHandler() {
    }

    public static void dismissYearReview(AndroidDriver driver) {
        if (driver.findElements(YEAR_REVIEW).isEmpty()) {
            return;
        }

        WebDriverWait wait = new WebDriverWait(
                driver, Config.timeout("mobile.timeout")
        );

        wait.until(ExpectedConditions.elementToBeClickable(CLOSE))
                .click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(YEAR_REVIEW)
        );
    }
}