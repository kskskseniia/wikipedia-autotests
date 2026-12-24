package ru.kseniia.wiki.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.kseniia.wiki.pages.web.PortalPage;

public class PortalTest extends BaseWebTest {
    @Test(description = "На портале Wikipedia доступны поиск и выбор языка")
    public void searchFormIsReady() {
        PortalPage portal = new PortalPage(driver).open();
        Assert.assertEquals(portal.title(), "Wikipedia", "Заголовок портала");
        Assert.assertTrue(portal.isLanguageSelectorEnabled(), "Выбор языка недоступен");
    }
}
