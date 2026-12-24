package ru.kseniia.wiki.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.mobile.HomeScreen;

public class HomeScreenTest extends BaseMobileTest {

    @Test(description = "Проверка главного экрана приложения Wikipedia")
    public void shouldDisplayHomeScreen() {
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.dismissYearInReview();

        Assert.assertTrue(homeScreen.isHomeDisplayed(),
                "Вкладка Home не отображается");

        Assert.assertTrue(homeScreen.isSearchDisplayed(),
                "Вкладка Search не отображается");

        Assert.assertTrue(homeScreen.isCommunityDisplayed(),
                "Раздел Community не отображается");
    }
}