package com.homework.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    protected static AndroidDriver driver;
    protected static Logger log = LogManager.getLogger(BaseTest.class);
    protected Properties config;

    @BeforeClass
    public void setUp() throws Exception {
        log.info("===== Starting test setup =====");
        loadConfiguration();
        initializeDriver();
        log.info("===== Test setup completed successfully! =====");
    }

    private void loadConfiguration() throws IOException {
        config = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            config.load(fis);
        }
    }

    private void initializeDriver() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        // Device details from config
        options.setDeviceName(config.getProperty("deviceName"));
        options.setUdid(config.getProperty("udid"));
        options.setPlatformVersion(config.getProperty("platformVersion"));
        options.setAutomationName(config.getProperty("automationName", "UiAutomator2"));

        // App details
        options.setAppPackage(config.getProperty("appPackage"));
        options.setAppActivity(config.getProperty("appActivity"));

        // Extra settings
        options.setNoReset(Boolean.parseBoolean(config.getProperty("noReset", "false")));
        options.setAutoGrantPermissions(true);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        // Appium server URL (Appium 3.x → no `/wd/hub`)
        String appiumServerUrl = config.getProperty("appiumServerUrl", "http://127.0.0.1:4723");
        log.info("Connecting to Appium server: " + appiumServerUrl);

        driver = new AndroidDriver(new URL(appiumServerUrl), options);

        int implicitWait = Integer.parseInt(config.getProperty("implicitWait", "10"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        log.info("AndroidDriver initialized successfully");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            log.info("Closing driver...");
            driver.quit();
            log.info("Driver closed successfully");
        }
    }

    // Screenshot utility
    public String takeScreenshot(String testName) {
        try {
            String screenshotDir = "screenshots/";
            Files.createDirectories(Paths.get(screenshotDir));

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String destPath = screenshotDir + testName + "_" + System.currentTimeMillis() + ".png";
            Files.copy(srcFile.toPath(), Paths.get(destPath));

            log.info("Screenshot saved: " + destPath);
            return destPath;
        } catch (Exception e) {
            log.error("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }
}
