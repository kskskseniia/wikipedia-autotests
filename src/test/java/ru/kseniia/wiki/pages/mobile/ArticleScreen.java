package ru.kseniia.wiki.pages.mobile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ArticleScreen {

    private static final By ARTICLE_TITLE = AppiumBy.xpath("//android.webkit.WebView[@text!='']");

    private static final By GOT_IT = AppiumBy.xpath("//*[@text='Got it']");

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public ArticleScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ARTICLE_TITLE)).getText();
    }
}