package ru.kseniia.wiki.tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.web.ArticlePage;
import ru.kseniia.wiki.pages.web.PortalPage;

public class SearchTest extends BaseWebTest {

    @DataProvider(name = "articles")
    public Object[][] articles() {
        return new Object[][] {
                { "Software testing", "Software testing" },
                { "Test automation", "Test automation" },
                { "Selenium (software)", "Selenium (software)" }
        };
    }

    @Test(dataProvider = "articles", description = "Поиск статьи и проверка её заголовка")
    public void shouldFindArticle(String query, String expectedTitle) {
        PortalPage portal = new PortalPage(driver).open();

        ArticlePage article = portal.search(query);

        Assert.assertEquals(
                article.getHeading(),
                expectedTitle,
                "Заголовок найденной статьи не соответствует запросу");
    }
}