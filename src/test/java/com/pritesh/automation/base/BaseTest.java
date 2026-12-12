package com.pritesh.automation.base;

import com.pritesh.automation.config.ConfigReader;
import com.pritesh.automation.driver.DriverFactory;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (driver != null && !result.isSuccess()) {
                saveScreenshot(result.getName());
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private void saveScreenshot(String testName) {
        try {
            Path screenshotDirectory = Paths.get("target", "screenshots");
            Files.createDirectories(screenshotDirectory);
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destination = screenshotDirectory.resolve(testName + ".png");
            Files.copy(source.toPath(), destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Failure screenshot saved: " + destination.toAbsolutePath());
        } catch (IOException | org.openqa.selenium.WebDriverException e) {
            System.err.println("Could not save failure screenshot: " + e.getMessage());
        }
    }
}
