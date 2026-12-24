package ru.kseniia.wiki.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlePage {

    private static final By HEADING = By.id("firstHeading");

    private final WebDriverWait wait;

    public ArticlePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(HEADING)
        ).getText();
    }
}