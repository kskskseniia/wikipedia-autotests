package ru.kseniia.wiki.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.web.PortalPage;

import java.net.URI;

public class PortalTest extends BaseWebTest {

    @Test(description = "На портале Wikipedia доступны поиск и выбор языка")
    public void searchFormIsReady() {
        PortalPage portal = new PortalPage(driver).open();

        Assert.assertEquals(portal.title(), "Wikipedia");
        Assert.assertTrue(portal.isLanguageSelectorEnabled(),
                "Выбор языка недоступен");
    }

    @Test(description = "Переход на английскую версию Wikipedia")
    public void shouldOpenEnglishWikipedia() {
        PortalPage portal = new PortalPage(driver).open();

        portal.openEnglishVersion();

        Assert.assertEquals(
                URI.create(driver.getCurrentUrl()).getHost(),
                "en.wikipedia.org",
                "Открылась неправильная языковая версия"
        );
    }
}