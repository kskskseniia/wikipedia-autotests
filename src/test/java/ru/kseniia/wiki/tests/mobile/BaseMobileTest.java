package ru.kseniia.wiki.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.kseniia.wiki.config.Config;

import java.net.MalformedURLException;
import java.net.URI;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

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
                        Config.timeout("mobile.commandTimeout")
                );

        String udid = Config.get("mobile.udid");

        if (!udid.isBlank()) {
            options.setUdid(udid);
        }

        options.setCapability("appium:forceAppLaunch", true);

        driver = new AndroidDriver(
                URI.create(Config.get("appium.url")).toURL(),
                options
        );
    }

    @AfterMethod(alwaysRun = true)
    public void stopApplication() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}