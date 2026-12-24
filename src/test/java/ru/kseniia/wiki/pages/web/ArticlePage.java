package ru.kseniia.wiki.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ru.kseniia.wiki.config.Config;

public class ArticlePage {

    private static final By HEADING = By.id("firstHeading");

    private static final By ARTICLE_CONTENT = By.id("mw-content-text");

    private static final By TEST_AUTOMATION_LINK = By.cssSelector("#mw-content-text a[href$='/Test_automation']");

    private final WebDriverWait wait;

    public ArticlePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Config.timeout("web.timeout"));
    }

    public String getHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(HEADING)).getText();
    }

    public String getArticleContent() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ARTICLE_CONTENT)).getText();
    }

    public void openTestAutomationArticle() {
        wait.until(
                ExpectedConditions.elementToBeClickable(TEST_AUTOMATION_LINK)).click();

        wait.until(ExpectedConditions.urlContains("/wiki/Test_automation"));
    }
}