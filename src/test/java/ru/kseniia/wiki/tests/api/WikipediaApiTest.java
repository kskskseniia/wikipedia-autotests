package ru.kseniia.wiki.tests.api;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.w3c.dom.Element;
import ru.kseniia.wiki.config.Config;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class WikipediaApiTest {

    private static final String USER_AGENT =
            "WikipediaAutotests/1.0 " +
            "(https://github.com/kskskseniia/wikipedia-autotests)";

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Config.timeout("api.timeout"))
            .build();

    private Element requestPage(String title) throws Exception {
        String url = Config.get("api.url")
                + "?action=query&format=xml&prop=info&titles="
                + URLEncoder.encode(title, StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", USER_AGENT)
                .timeout(Config.timeout("api.timeout"))
                .GET()
                .build();

        var response = client.send(
                request,
                HttpResponse.BodyHandlers.ofByteArray()
        );

        Assert.assertEquals(response.statusCode(), 200,
                "Неверный HTTP-статус");

        var factory = DocumentBuilderFactory.newInstance();

        factory.setFeature(
                "http://apache.org/xml/features/disallow-doctype-decl",
                true
        );

        var document = factory.newDocumentBuilder()
                .parse(new ByteArrayInputStream(response.body()));

        Assert.assertEquals(
                document.getElementsByTagName("error").getLength(),
                0,
                "API вернул ошибку"
        );

        var pages = document.getElementsByTagName("page");

        Assert.assertEquals(pages.getLength(), 1,
                "Ожидалась одна страница");

        Element page = (Element) pages.item(0);

        Assert.assertEquals(page.getAttribute("title"), title,
                "Название статьи не совпадает");

        return page;
    }

    @Test(description = "Получение информации о существующей статье")
    public void shouldReturnExistingArticle() throws Exception {
        Element page = requestPage("Selenium (software)");

        Assert.assertFalse(page.hasAttribute("missing"),
                "Статья не найдена");

        Assert.assertTrue(
                Long.parseLong(page.getAttribute("pageid")) > 0,
                "Некорректный идентификатор статьи"
        );
    }

    @Test(description = "Запрос несуществующей статьи")
    public void shouldReportMissingArticle() throws Exception {
        Element page = requestPage("QwertyZxv987654321WikiTest");

        Assert.assertTrue(page.hasAttribute("missing"),
                "Отсутствует признак несуществующей статьи");

        Assert.assertFalse(page.hasAttribute("pageid"),
                "Несуществующая статья содержит идентификатор");
    }
}