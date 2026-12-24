package ru.kseniia.wiki.tests.mobile;

import java.net.MalformedURLException;
import java.net.URI;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import ru.kseniia.wiki.config.Config;
import ru.kseniia.wiki.pages.mobile.HomeScreen;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    protected HomeScreen homeScreen;

    @BeforeMethod
    public void startApplication() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(Config.get("mobile.deviceName"))
                .setAppPackage(Config.get("mobile.appPackage"))
                .setAppActivity(Config.get("mobile.appActivity"))
                .setNoReset(true)
                .setNewCommandTimeout(
                        Config.timeout("mobile.commandTimeout"));

        String udid = Config.get("mobile.udid");

        if (!udid.isBlank()) {
            options.setUdid(udid);
        }

        options.setCapability("appium:forceAppLaunch", true);

        driver = new AndroidDriver(
                URI.create(Config.get("appium.url")).toURL(),
                options);

        homeScreen = new HomeScreen(driver);
        homeScreen.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void stopApplication() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}