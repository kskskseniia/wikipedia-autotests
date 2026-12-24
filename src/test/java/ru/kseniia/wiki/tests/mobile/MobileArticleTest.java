package ru.kseniia.wiki.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.mobile.ArticleScreen;
import ru.kseniia.wiki.pages.mobile.HomeScreen;

public class MobileArticleTest extends BaseMobileTest {

    @Test(description = "Прокрутка статьи до раздела Selenium WebDriver")
    public void shouldScrollToWebDriverSection() {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.dismissYearInReview();

        ArticleScreen article = homeScreen
                .openSearch()
                .search("Selenium")
                .openArticle("Selenium (software)");

        Assert.assertEquals(
                article.getTitle(),
                "Selenium (software)"
        );

        Assert.assertFalse(
                article.isWebDriverSectionVisible(),
                "Раздел уже виден до прокрутки"
        );

        Assert.assertTrue(
                article.scrollToWebDriverSection(),
                "После прокрутки раздел Selenium WebDriver не найден"
        );
    }
}