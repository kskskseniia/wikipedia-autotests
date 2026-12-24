package ru.kseniia.wiki.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.web.ArticlePage;
import ru.kseniia.wiki.pages.web.PortalPage;

public class ArticleTest extends BaseWebTest {

    @Test(description = "Проверка содержимого статьи о Selenium")
    public void shouldDisplayArticleContent() {
        ArticlePage article = new PortalPage(driver)
                .open()
                .search("Selenium (software)", "en");

        String content = article.getArticleContent();

        Assert.assertFalse(content.isBlank(),
                "Содержимое статьи отсутствует");

        Assert.assertTrue(content.contains("WebDriver"),
                "Статья не содержит информации о WebDriver");
    }

    @Test(description = "Переход по внутренней ссылке статьи")
    public void shouldOpenRelatedArticle() {
        ArticlePage article = new PortalPage(driver)
                .open()
                .search("Selenium (software)", "en");

        article.openTestAutomationArticle();

        Assert.assertEquals(
                article.getHeading(),
                "Test automation",
                "Открылась неправильная связанная статья");
    }
}