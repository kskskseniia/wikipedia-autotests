package ru.kseniia.wiki.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeScreenTest extends BaseMobileTest {

    @Test(description = "Проверка главного экрана приложения Wikipedia")
    public void shouldDisplayHomeScreen() {
        Assert.assertTrue(homeScreen.isHomeDisplayed(),
                "Вкладка Home не отображается");

        Assert.assertTrue(homeScreen.isSearchDisplayed(),
                "Вкладка Search не отображается");

        Assert.assertTrue(homeScreen.isCommunityDisplayed(),
                "Раздел Community не отображается");
    }
}