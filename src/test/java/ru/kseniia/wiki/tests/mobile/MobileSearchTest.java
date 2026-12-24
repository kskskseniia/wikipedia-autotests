package ru.kseniia.wiki.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import ru.kseniia.wiki.pages.mobile.ArticleScreen;
import ru.kseniia.wiki.pages.mobile.HomeScreen;
import ru.kseniia.wiki.pages.mobile.SearchScreen;

public class MobileSearchTest extends BaseMobileTest {

    @Test(description = "Поиск статьи в приложении Wikipedia")
    public void shouldFindArticle() {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.dismissYearInReview();

        SearchScreen searchScreen = homeScreen
                .openSearch()
                .search("Selenium");

        Assert.assertTrue(
                searchScreen.isResultDisplayed("Selenium (software)"),
                "Нужная статья отсутствует в результатах поиска");
    }

    @Test(description = "Открытие статьи и проверка заголовка")
    public void shouldOpenCorrectArticle() {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.dismissYearInReview();

        ArticleScreen article = homeScreen
                .openSearch()
                .search("Selenium")
                .openArticle("Selenium (software)");

        Assert.assertEquals(
                article.getTitle(),
                "Selenium (software)",
                "Открылась неправильная статья");
    }

    @Test(description = "Поиск несуществующей статьи в Wikipedia")
    public void shouldShowNoResultsForUnknownArticle() {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.dismissYearInReview();

        SearchScreen searchScreen = homeScreen
                .openSearch()
                .search("QwertyZxv987654321WikiTest");

        Assert.assertTrue(
                searchScreen.isNoResultsDisplayed(),
                "Не отображается сообщение об отсутствии результатов");
    }
}