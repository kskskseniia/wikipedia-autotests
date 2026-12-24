package ru.kseniia.wiki.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ru.kseniia.wiki.config.Config;

public class SearchResultsPage {

    private static final By NO_RESULTS =
            By.cssSelector(".mw-search-nonefound");

    private final WebDriverWait wait;

    public SearchResultsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Config.timeout("web.timeout"));
    }

    public String getNoResultsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(NO_RESULTS)
        ).getText();
    }
}