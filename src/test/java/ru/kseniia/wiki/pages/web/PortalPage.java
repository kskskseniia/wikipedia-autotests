package ru.kseniia.wiki.pages.web;

import ru.kseniia.wiki.config.Config;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PortalPage {

    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By LANGUAGE = By.id("searchLanguage");
    private static final By ENGLISH_LINK = By.id("js-link-box-en");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PortalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout("web.timeout"));
    }

    public PortalPage open() {
        driver.get(Config.get("web.url"));
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        return this;
    }

    public String title() {
        return driver.getTitle();
    }

    public boolean isLanguageSelectorEnabled() {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(LANGUAGE)).isEnabled();
    }

    public void openEnglishVersion() {
        wait.until(ExpectedConditions.elementToBeClickable(ENGLISH_LINK))
                .click();

        wait.until(ExpectedConditions.urlContains("en.wikipedia.org"));
    }

    private void submitSearch(String query, String language) {
        new Select(driver.findElement(LANGUAGE)).selectByValue(language);

        var input = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_INPUT));

        input.clear();
        input.sendKeys(query, Keys.ENTER);
    }

    public ArticlePage search(String query, String language) {
        submitSearch(query, language);
        return new ArticlePage(driver);
    }

    public SearchResultsPage searchWithoutResults(String query, String language) {
        submitSearch(query, language);
        return new SearchResultsPage(driver);
    }
}
