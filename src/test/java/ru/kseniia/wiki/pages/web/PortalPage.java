package ru.kseniia.wiki.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PortalPage {
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By LANGUAGE = By.id("searchLanguage");
    private final WebDriver driver;
    private final WebDriverWait wait;

    public PortalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public PortalPage open() {
        driver.get("https://www.wikipedia.org/");
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        return this;
    }

    public String title() {
        return driver.getTitle();
    }

    public boolean isLanguageSelectorEnabled() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(LANGUAGE)).isEnabled();
    }
}
