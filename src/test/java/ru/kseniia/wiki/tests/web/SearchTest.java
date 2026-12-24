package ru.kseniia.wiki.tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.web.ArticlePage;
import ru.kseniia.wiki.pages.web.PortalPage;
import ru.kseniia.wiki.pages.web.SearchResultsPage;

import java.net.URI;

public class SearchTest extends BaseWebTest {

    @DataProvider(name = "articles")
    public Object[][] articles() {
        return new Object[][] {
                { "en", "Software testing" },
                { "en", "Test automation" },
                { "en", "Selenium (software)" },
                { "ru", "Тестирование программного обеспечения" },
                { "ru", "Автоматизированное тестирование" },
                { "ru", "Selenium" }
        };
    }

    @Test(dataProvider = "articles", description = "Поиск статьи на выбранном языке")
    public void shouldFindArticle(String language, String query) {
        PortalPage portal = new PortalPage(driver).open();

        ArticlePage article = portal.search(query, language);

        Assert.assertEquals(
                article.getHeading(),
                query,
                "Неверный заголовок статьи");

        Assert.assertEquals(
                URI.create(driver.getCurrentUrl()).getHost(),
                language + ".wikipedia.org",
                "Неверная языковая версия Wikipedia");
    }

    @Test(description = "Поиск несуществующей статьи")
    public void shouldShowNoResultsForUnknownArticle() {
        PortalPage portal = new PortalPage(driver).open();

        SearchResultsPage results = portal.searchWithoutResults(
                "QwertyZxv987654321WikiTest",
                "en");

        Assert.assertFalse(
                results.getNoResultsMessage().isBlank(),
                "Отсутствует сообщение о том, что статья не найдена");
    }
}