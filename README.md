# Wikipedia Autotests

Учебный проект по дисциплине «Тестирование сервисов и приложений». Автотесты проверяют сайт [Wikipedia](https://www.wikipedia.org/), Android-приложение Wikipedia и MediaWiki Action API. В проекте реализованы поиск статей на русском и английском языках, переходы между статьями, проверка содержимого, прокрутка до нужного раздела и обработка запросов без результатов.

## Стек

- Java 21
- Selenium WebDriver 4.49.0
- Appium Java Client 10.1.1
- Appium Server 4.1.0, UiAutomator2 10.12.0
- TestNG 7.11.0
- Java HttpClient, DOM API
- Maven Wrapper, Maven Surefire Plugin 3.5.4

## Архитектура

Для веб-тестов используется Page Object Model. В мобильной части каждому экрану приложения соответствует отдельный класс. Локаторы, ожидания и действия с элементами вынесены в классы страниц и экранов. Проверки ожидаемых результатов выполняются в тестах.

Основной пакет — [ru.kseniia.wiki](src/test/java/ru/kseniia/wiki).

| Пакет | Назначение |
|---|---|
| `config` | чтение настроек из `config.properties` и системных свойств Java |
| `pages.web` | главная страница Wikipedia, результаты поиска и страница статьи |
| `pages.mobile` | главный экран, поиск, экран статьи и обработка всплывающих окон |
| `tests.web` | настройка ChromeDriver и тесты сайта |
| `tests.mobile` | создание сессии Appium, подготовка приложения и мобильные тесты |
| `tests.api` | HTTP-запросы к MediaWiki Action API и проверка XML-ответов |

`BaseWebTest` и `BaseMobileTest` создают отдельную сессию для каждого теста через `@BeforeMethod`. После выполнения теста драйвер закрывается в `@AfterMethod(alwaysRun = true)`.

## Запуск в PowerShell

Для запуска нужны JDK 21 и доступ в интернет. Устанавливать Maven отдельно не требуется — в проект включён Maven Wrapper.

```powershell
git clone https://github.com/kskskseniia/wikipedia-autotests.git
Set-Location wikipedia-autotests
.\mvnw.cmd --version
```

Команды выполняются из корня проекта. В переменной `JAVA_HOME` должен быть указан путь к JDK.

### Веб-тесты

Для запуска нужен установленный Google Chrome. ChromeDriver подбирается автоматически через Selenium Manager.

```powershell
.\mvnw.cmd clean test -Pweb
```

Чтобы запустить Chrome без окна, передайте параметр `headless`.

```powershell
.\mvnw.cmd clean test -Pweb "-Dheadless=true"
```

### API-тесты

```powershell
.\mvnw.cmd clean test -Papi
```

Тесты отправляют GET-запросы к [MediaWiki Action API](https://en.wikipedia.org/w/api.php) с параметрами `action=query`, `prop=info` и `format=xml`. Для этого профиля достаточно JDK и доступа в интернет.

### Мобильные тесты

#### 1. Подготовка Android-эмулятора

1. Установите [Android Studio](https://developer.android.com/studio) и [Node.js](https://nodejs.org/) с npm.
2. В SDK Manager установите Android SDK Platform 34, Android SDK Platform-Tools и Android Emulator.
3. В Device Manager создайте виртуальное устройство Pixel 5 с образом Google APIs x86_64, Android 14 (API 34).
4. Запустите эмулятор и дождитесь загрузки Android. Для интерфейса устройства и поиска в Wikipedia используется английский язык.

В первом терминале задайте путь к Android SDK и проверьте подключение устройства. Если SDK установлен в другом каталоге, измените значение `ANDROID_HOME`.

```powershell
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:Path += ";$env:ANDROID_HOME\platform-tools;$env:ANDROID_HOME\emulator"
adb devices
```

В выводе `adb devices` запущенный эмулятор должен иметь статус `device`.

```text
List of devices attached
emulator-5554    device
```

#### 2. Установка Wikipedia

Скачайте [Wikipedia 50625 от 14.12.2026](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50625-r-2026-12-14.apk) из официального каталога Wikimedia. Команда установки рассчитана на APK в стандартной папке загрузок.

```powershell
adb install "$env:USERPROFILE\Downloads\wikipedia-50625-r-2026-12-14.apk"
```

После установки появится сообщение `Success`. Приложение открывается автоматически при создании сессии Appium. При первом запуске тесты проходят приветственные экраны и пропускают персонализацию ленты.

#### 3. Настройка Appium

В том же терминале установите Appium Server и драйвер UiAutomator2. Установка выполняется один раз.

```powershell
npm.cmd install -g appium@4.1.0
appium.cmd driver install uiautomator2@10.12.0
appium.cmd driver list --installed
appium.cmd driver doctor uiautomator2
```

При корректной настройке диагностика выводит `0 required fixes needed`. Дополнительные компоненты FFmpeg и GStreamer для этих тестов не требуются.

Запустите сервер и оставьте терминал открытым.

```powershell
appium.cmd --address 127.0.0.1 --port 4723
```

#### 4. Запуск тестов

Откройте второй терминал в корне проекта и запустите профиль `mobile`.

```powershell
.\mvnw.cmd clean test -Pmobile
```

При повторном запуске достаточно запустить эмулятор и Appium Server. Если переменные окружения задавались только для текущего сеанса PowerShell, повторите команды настройки `ANDROID_HOME` и `Path` в терминале сервера.

## Конфигурация

Настройки находятся в [src/test/resources/config.properties](src/test/resources/config.properties). Значения можно переопределить при запуске через `-D`. Тайм-ауты указаны в секундах.

| Параметр | Значение по умолчанию | Назначение |
|---|---|---|
| `web.url` | `https://www.wikipedia.org/` | стартовая страница |
| `web.timeout` | `15` | ожидание элементов сайта |
| `headless` | `false` | запуск Chrome без окна |
| `appium.url` | `http://127.0.0.1:4723` | адрес Appium Server |
| `mobile.deviceName` | `Android Emulator` | имя устройства |
| `mobile.udid` | пустая строка | идентификатор устройства из `adb devices` |
| `mobile.appPackage` | `org.wikipedia` | пакет приложения |
| `mobile.appActivity` | `org.wikipedia.main.MainActivity` | стартовая Activity |
| `mobile.timeout` | `20` | ожидание элементов приложения |
| `mobile.commandTimeout` | `120` | допустимый интервал между командами Appium |
| `api.url` | `https://en.wikipedia.org/w/api.php` | адрес MediaWiki Action API |
| `api.timeout` | `20` | тайм-аут подключения и HTTP-запроса |

В следующем примере тесты запускаются на `emulator-5554` с ожиданием элементов до 30 секунд.

```powershell
.\mvnw.cmd test -Pmobile "-Dmobile.udid=emulator-5554" "-Dmobile.timeout=30"
```

## Тесты

Полный набор содержит **18 тестов** с учётом параметризации. По умолчанию запускаются 16 UI-тестов сайта и Android-приложения. Для полного прогона с API используется профиль `all`.

```powershell
.\mvnw.cmd clean test -Pall
```

| Команда | Набор | Количество тестов |
|---|---|---:|
| `.\mvnw.cmd clean test -Pweb` | Web | 11 |
| `.\mvnw.cmd clean test -Pmobile` | Android | 5 |
| `.\mvnw.cmd clean test -Papi` | API | 2 |
| `.\mvnw.cmd clean test` | Web + Android | 16 |
| `.\mvnw.cmd clean test -Pall` | Web + Android + API | 18 |

Для запуска отдельного класса или метода используется параметр `-Dtest`.

```powershell
.\mvnw.cmd test "-Dtest=MobileArticleTest"
.\mvnw.cmd test "-Dtest=SearchTest#shouldShowNoResultsForUnknownArticle"
```

### Матрица тестирования

| Область | Тестовый класс | Основные проверки | Количество |
|---|---|---|---:|
| Web | `PortalTest` | загрузка портала, доступность поиска и выбора языка, переход на английскую версию | 2 |
| Web | `SearchTest` | поиск на двух языках, проверка заголовка и домена, отсутствие результатов | 7 |
| Web | `ArticleTest` | наличие текста о WebDriver, переход по внутренней ссылке на статью Test automation | 2 |
| Android | `HomeScreenTest` | отображение Home, Search и Community | 1 |
| Android | `MobileSearchTest` | поиск Selenium, выбор результата Selenium (software), проверка заголовка и пустой выдачи | 3 |
| Android | `MobileArticleTest` | прокрутка статьи до появления раздела Selenium WebDriver в видимой области экрана | 1 |
| API | `WikipediaApiTest` | HTTP-статус, заголовок и идентификатор существующей статьи, признак отсутствующей страницы | 2 |

Веб-поиск параметризован через TestNG `@DataProvider`. Один тестовый метод выполняется для шести наборов данных.

| Английская Википедия | Русская Википедия |
|---|---|
| Software testing | Тестирование программного обеспечения |
| Test automation | Автоматизированное тестирование |
| Selenium (software) | Selenium |

### Результаты тестирования

Проверенное окружение — Windows 11 x64, Temurin 21.0.13, Chrome 159.0.8154.113, Android 14 (API 34) на эмуляторе Pixel 5, Node.js 22.23.1 и npm 10.9.8.

После сброса данных Wikipedia отдельно проверен первый запуск приложения в `MobileArticleTest`. Затем выполнен полный прогон с профилем `all`.

Пример итоговой сводки Maven Surefire для полного прогона приведён ниже.

```text
Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Текстовые и XML-отчёты сохраняются в `target/surefire-reports`. Сводку последнего запуска можно посмотреть в PowerShell до следующего выполнения `clean`.

```powershell
Get-ChildItem .\target\surefire-reports\*.txt | Select-String 'Tests run:'
```

## Ключевые решения

- В мобильном поиске результат выбирается по полному названию статьи. По запросу `Selenium` первой в выдаче может оказаться статья о химическом элементе.
- Для прокрутки используются W3C Actions. Координаты свайпа рассчитываются относительно размера экрана. Тест проверяет положение заголовка раздела до и после прокрутки, поскольку WebView может содержать элементы за пределами видимой области.
- Appium сохраняет данные приложения между сессиями через `noReset`. Обработка приветственных экранов и всплывающих подсказок позволяет запускать тесты на уже настроенном устройстве и при первом открытии приложения.
- В API-тестах проверяется содержимое ответа. Для отсутствующей статьи MediaWiki также возвращает HTTP 200, но у элемента `page` есть атрибут `missing` и отсутствует `pageid`.
