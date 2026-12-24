package ru.kseniia.wiki.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.URI;
import java.time.Duration;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeMethod
    public void startApplication() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Android Emulator")
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        options.setCapability("appium:forceAppLaunch", true);

        driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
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